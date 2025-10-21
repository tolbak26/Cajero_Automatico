package co.edu.umanizales.cajero_automatico.model.transaction;

import co.edu.umanizales.cajero_automatico.model.account.Account;
import lombok.Getter;
import lombok.Setter;

/**
 * SUBCLASE: TransferTransaction (Transacción de transferencia)
 * Extiende de Transaction
 * Demuestra: Herencia, Sobreescritura, Asociación (con dos Accounts)
 */
@Getter
@Setter
public class TransferTransaction extends Transaction {
    private Account sourceAccount;
    private Account destinationAccount;
    private String destinationAccountNumber;
    
    public TransferTransaction(String id, String sourceAccountNumber, String destinationAccountNumber,
                              double amount, Account sourceAccount, Account destinationAccount) {
        super(id, sourceAccountNumber, amount);
        this.sourceAccount = sourceAccount;
        this.destinationAccount = destinationAccount;
        this.destinationAccountNumber = destinationAccountNumber;
        this.description = "Transferencia a cuenta " + destinationAccountNumber;
    }
    
    /**
     * Sobreescribe el método abstracto
     * Demuestra: Polimorfismo y Sobreescritura
     */
    @Override
    public String getTransactionType() {
        return "TRANSFERENCIA";
    }
    
    /**
     * Validar transacción de transferencia
     * Demuestra: Sobreescritura con validaciones complejas
     */
    @Override
    public boolean validate() {
        if (sourceAccount == null || !sourceAccount.isActive()) {
            fail("Cuenta origen inválida o inactiva");
            return false;
        }
        
        if (destinationAccount == null || !destinationAccount.isActive()) {
            fail("Cuenta destino inválida o inactiva");
            return false;
        }
        
        if (accountNumber.equals(destinationAccountNumber)) {
            fail("No se puede transferir a la misma cuenta");
            return false;
        }
        
        if (amount <= 0) {
            fail("Monto inválido");
            return false;
        }
        
        if (sourceAccount.getBalance() < amount) {
            fail("Fondos insuficientes");
            return false;
        }
        
        return true;
    }
    
    /**
     * Ejecutar transferencia
     * Demuestra: Sobreescritura con operación compuesta
     */
    @Override
    public boolean execute() {
        if (!validate()) {
            return false;
        }
        
        try {
            // Registrar saldo inicial
            this.balanceBefore = sourceAccount.getBalance();
            
            // Retirar de cuenta origen
            sourceAccount.withdraw(amount);
            
            // Depositar en cuenta destino
            destinationAccount.deposit(amount);
            
            // Registrar saldo final
            this.balanceAfter = sourceAccount.getBalance();
            
            complete();
            
            // Agregar transacción a ambas cuentas
            sourceAccount.addTransaction(this);
            
            // Crear transacción espejo para cuenta destino
            DepositTransaction depositTx = new DepositTransaction(
                id + "-DEST", destinationAccountNumber, amount, destinationAccount
            );
            depositTx.setDescription("Transferencia desde cuenta " + accountNumber);
            depositTx.execute();
            
            return true;
        } catch (Exception e) {
            fail(e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtener descripción detallada de transferencia
     * Demuestra: Sobreescritura
     */
    @Override
    public String getTransactionDescription() {
        return String.format("Transferencia de $%.2f desde %s hacia %s", 
            amount, accountNumber, destinationAccountNumber);
    }
}
