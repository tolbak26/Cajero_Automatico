package co.edu.umanizales.cajero_automatico.model;

import co.edu.umanizales.cajero_automatico.model.account.Account;
import co.edu.umanizales.cajero_automatico.model.device.*;
import co.edu.umanizales.cajero_automatico.model.transaction.*;
import co.edu.umanizales.cajero_automatico.validator.AmountValidator;
import co.edu.umanizales.cajero_automatico.validator.PinValidator;
import lombok.Data;

/**
 * CLASE PRINCIPAL: ATM (Cajero Automático)
 * Coordina todos los componentes del sistema
 * Demuestra: Composición (tiene múltiples Device), Asociación con BankDatabase
 */
@Data
public class ATM {
    // Identificación del ATM
    private String atmId;
    private String location;
    
    // Dispositivos del cajero - COMPOSICIÓN
    private CardReader cardReader;
    private CashDispenser cashDispenser;
    private Screen screen;
    private Printer printer;
    
    // Base de datos del banco - ASOCIACIÓN
    private BankDatabase bankDatabase;
    
    // Estado de la sesión actual
    private Card currentCard;
    private Account currentAccount;
    private PinValidator pinValidator;
    private boolean sessionActive;
    
    // Validadores
    private static final int MAX_PIN_ATTEMPTS = 3;
    private static final double MIN_WITHDRAWAL = 10000.0;
    private static final double MAX_WITHDRAWAL = 2000000.0;
    private static final double BILL_MULTIPLE = 10000.0;
    
    /**
     * Constructor - Inicializa todos los dispositivos
     * Demuestra: Composición - ATM "tiene" dispositivos
     */
    public ATM(String atmId, String location, BankDatabase bankDatabase) {
        this.atmId = atmId;
        this.location = location;
        this.bankDatabase = bankDatabase;
        
        // Crear dispositivos (Composición)
        this.cardReader = new CardReader();
        this.cashDispenser = new CashDispenser();
        this.screen = new Screen();
        this.printer = new Printer();
        
        this.sessionActive = false;
        
        // Inicializar el cajero
        initialize();
    }
    
    /**
     * Inicializar el cajero y sus dispositivos
     */
    public boolean initialize() {
        screen.displayMessage("Iniciando cajero automático...");
        
        boolean allDevicesOk = true;
        allDevicesOk &= cardReader.initialize();
        allDevicesOk &= cashDispenser.initialize();
        allDevicesOk &= screen.initialize();
        allDevicesOk &= printer.initialize();
        
        if (allDevicesOk) {
            screen.displayMessage("Cajero listo. Inserte su tarjeta.");
            return true;
        } else {
            screen.displayError("Error al inicializar dispositivos");
            return false;
        }
    }
    
    /**
     * Insertar tarjeta - Inicio de sesión
     * Demuestra: Interacción entre componentes
     */
    public boolean insertCard(String cardNumber) {
        if (sessionActive) {
            screen.displayError("Ya hay una sesión activa");
            return false;
        }
        
        Card card = bankDatabase.getCard(cardNumber);
        Card readCard = cardReader.readCard(card);
        
        if (readCard == null) {
            screen.displayError("Error al leer la tarjeta");
            return false;
        }
        
        if (readCard.isBlocked()) {
            screen.displayError("Tarjeta bloqueada: " + readCard.getBlockReason());
            cardReader.retainCard();
            return false;
        }
        
        if (!readCard.isValid()) {
            screen.displayError("Tarjeta expirada o inválida");
            cardReader.ejectCard();
            return false;
        }
        
        this.currentCard = readCard;
        screen.displayMessage("Tarjeta leída. Por favor ingrese su PIN.");
        return true;
    }
    
    /**
     * Validar PIN e iniciar sesión
     * Demuestra: Uso de Validator
     */
    public boolean authenticatePin(String pin) {
        if (currentCard == null) {
            screen.displayError("No hay tarjeta insertada");
            return false;
        }
        
        // Crear validador de PIN
        pinValidator = new PinValidator(currentCard, MAX_PIN_ATTEMPTS);
        
        if (!pinValidator.validate(pin)) {
            screen.displayError(pinValidator.getErrorMessage());
            
            if (pinValidator.isLocked()) {
                screen.displayMessage("Tarjeta bloqueada. Será retenida.");
                cardReader.retainCard();
                endSession();
            }
            return false;
        }
        
        // PIN correcto - obtener cuenta
        currentAccount = bankDatabase.getAccountByCard(currentCard.getCardNumber());
        
        if (currentAccount == null || !currentAccount.isActive()) {
            screen.displayError("Cuenta no encontrada o inactiva");
            ejectCard();
            return false;
        }
        
        sessionActive = true;
        screen.displayMessage("Autenticación exitosa. Bienvenido.");
        return true;
    }
    
    /**
     * Consultar saldo
     * Demuestra: Polimorfismo - usa Transaction
     */
    public double checkBalance() {
        if (!validateSession()) {
            return -1;
        }
        
        String txId = bankDatabase.generateTransactionId();
        BalanceInquiryTransaction transaction = new BalanceInquiryTransaction(
            txId, currentAccount.getAccountNumber(), currentAccount
        );
        
        if (transaction.execute()) {
            double balance = currentAccount.getBalance();
            screen.displayMessage(String.format("Su saldo actual es: $%.2f", balance));
            screen.displayMessage(String.format("Tipo de cuenta: %s", currentAccount.getAccountType()));
            return balance;
        }
        
        screen.displayError("Error al consultar saldo");
        return -1;
    }
    
    /**
     * Retirar efectivo
     * Demuestra: Polimorfismo, uso de Validators, coordinación de dispositivos
     */
    public boolean withdrawCash(double amount) {
        if (!validateSession()) {
            return false;
        }
        
        // Validar monto
        AmountValidator amountValidator = new AmountValidator(
            MIN_WITHDRAWAL, MAX_WITHDRAWAL, BILL_MULTIPLE
        );
        
        if (!amountValidator.validateWithBalance(amount, currentAccount.getAvailableBalance())) {
            screen.displayError(amountValidator.getErrorMessage());
            return false;
        }
        
        // Verificar límite diario de la tarjeta
        if (!currentCard.registerWithdrawal(amount)) {
            screen.displayError(String.format(
                "Excede límite diario. Disponible: $%.2f",
                currentCard.getRemainingDailyLimit()
            ));
            return false;
        }
        
        // Verificar efectivo en el cajero
        if (cashDispenser.getTotalCash() < amount) {
            screen.displayError("Cajero sin efectivo suficiente");
            return false;
        }
        
        // Crear y ejecutar transacción
        String txId = bankDatabase.generateTransactionId();
        WithdrawalTransaction transaction = new WithdrawalTransaction(
            txId, currentAccount.getAccountNumber(), amount, currentAccount
        );
        
        if (!transaction.execute()) {
            screen.displayError("Error: " + transaction.getDescription());
            return false;
        }
        
        // Dispensar efectivo
        try {
            cashDispenser.dispenseCash(amount);
            screen.displayMessage(String.format("Retiro exitoso: $%.2f", amount));
            screen.displayMessage(String.format("Nuevo saldo: $%.2f", currentAccount.getBalance()));
            
            // Imprimir comprobante
            if (printer.isOperational()) {
                printer.printReceipt(transaction);
            }
            
            return true;
        } catch (Exception e) {
            screen.displayError("Error al dispensar efectivo: " + e.getMessage());
            // Revertir transacción
            currentAccount.deposit(amount);
            return false;
        }
    }
    
    /**
     * Depositar efectivo
     * Demuestra: Polimorfismo con Transaction
     */
    public boolean depositCash(double amount) {
        if (!validateSession()) {
            return false;
        }
        
        AmountValidator amountValidator = new AmountValidator(10000.0, 10000000.0, 10000.0);
        
        if (!amountValidator.validate(amount)) {
            screen.displayError(amountValidator.getErrorMessage());
            return false;
        }
        
        String txId = bankDatabase.generateTransactionId();
        DepositTransaction transaction = new DepositTransaction(
            txId, currentAccount.getAccountNumber(), amount, currentAccount
        );
        
        if (transaction.execute()) {
            screen.displayMessage(String.format("Depósito exitoso: $%.2f", amount));
            screen.displayMessage(String.format("Nuevo saldo: $%.2f", currentAccount.getBalance()));
            
            if (printer.isOperational()) {
                printer.printReceipt(transaction);
            }
            return true;
        }
        
        screen.displayError("Error al depositar");
        return false;
    }
    
    /**
     * Transferir a otra cuenta
     * Demuestra: Polimorfismo, transacción compleja
     */
    public boolean transferMoney(String destinationAccountNumber, double amount) {
        if (!validateSession()) {
            return false;
        }
        
        Account destinationAccount = bankDatabase.getAccount(destinationAccountNumber);
        
        if (destinationAccount == null) {
            screen.displayError("Cuenta destino no encontrada");
            return false;
        }
        
        AmountValidator amountValidator = new AmountValidator(10000.0, 10000000.0, 1.0);
        
        if (!amountValidator.validateWithBalance(amount, currentAccount.getAvailableBalance())) {
            screen.displayError(amountValidator.getErrorMessage());
            return false;
        }
        
        String txId = bankDatabase.generateTransactionId();
        TransferTransaction transaction = new TransferTransaction(
            txId, currentAccount.getAccountNumber(), destinationAccountNumber,
            amount, currentAccount, destinationAccount
        );
        
        if (transaction.execute()) {
            screen.displayMessage(String.format(
                "Transferencia exitosa: $%.2f a cuenta %s", 
                amount, destinationAccountNumber
            ));
            screen.displayMessage(String.format("Nuevo saldo: $%.2f", currentAccount.getBalance()));
            
            if (printer.isOperational()) {
                printer.printReceipt(transaction);
            }
            return true;
        }
        
        screen.displayError("Error en transferencia: " + transaction.getDescription());
        return false;
    }
    
    /**
     * Validar sesión activa
     */
    private boolean validateSession() {
        if (!sessionActive || currentCard == null || currentAccount == null) {
            screen.displayError("No hay sesión activa");
            return false;
        }
        return true;
    }
    
    /**
     * Expulsar tarjeta y finalizar sesión
     */
    public void ejectCard() {
        if (currentCard != null) {
            cardReader.ejectCard();
            screen.displayMessage("Retire su tarjeta. Gracias por usar nuestros servicios.");
        }
        endSession();
    }
    
    /**
     * Finalizar sesión
     */
    private void endSession() {
        this.currentCard = null;
        this.currentAccount = null;
        this.pinValidator = null;
        this.sessionActive = false;
        screen.displayMessage("Inserte su tarjeta.");
    }
    
    /**
     * Operación administrativa: Reponer efectivo
     * Demuestra: Operación de mantenimiento
     */
    public boolean replenishCash(BankEmployee employee, int denomination, int quantity) {
        if (employee == null || !employee.isCanReplenishATM()) {
            screen.displayError("No tiene permisos para esta operación");
            return false;
        }
        
        try {
            cashDispenser.replenish(denomination, quantity);
            screen.displayMessage(String.format(
                "Reposición exitosa: %d billetes de $%d", quantity, denomination
            ));
            return true;
        } catch (Exception e) {
            screen.displayError("Error en reposición: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener estado del cajero
     */
    public String getATMStatus() {
        StringBuilder status = new StringBuilder();
        status.append("=== ESTADO DEL CAJERO ===\n");
        status.append("ATM ID: ").append(atmId).append("\n");
        status.append("Ubicación: ").append(location).append("\n");
        status.append("Lector de tarjetas: ").append(cardReader.getStatus()).append("\n");
        status.append("Dispensador: ").append(cashDispenser.getStatus()).append("\n");
        status.append("Pantalla: ").append(screen.getStatus()).append("\n");
        status.append("Impresora: ").append(printer.getStatus()).append("\n");
        return status.toString();
    }
}
