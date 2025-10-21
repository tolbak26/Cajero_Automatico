package co.edu.umanizales.cajero_automatico.model.account;

import lombok.Getter;
import lombok.Setter;

/**
 * SUBCLASE: CheckingAccount (Cuenta Corriente)
 * Extiende de Account
 * Demuestra: Herencia, Sobreescritura (Override)
 */
@Getter
@Setter
public class CheckingAccount extends Account {
    private double overdraftLimit; // Sobregiro permitido
    private double monthlyFee; // Cuota de manejo mensual
    private int freeTransactions; // Transacciones gratis al mes
    private int transactionCount; // Contador de transacciones del mes
    
    public CheckingAccount(String accountNumber, String customerId) {
        super(accountNumber, customerId);
        this.overdraftLimit = 500000.0; // $500,000 de sobregiro
        this.monthlyFee = 15000.0; // $15,000 mensuales
        this.freeTransactions = 5; // 5 transacciones gratis
        this.transactionCount = 0;
        this.withdrawalLimit = 2000000.0; // Límite mayor para cuenta corriente
    }
    
    /**
     * Sobreescribe el método abstracto de Account
     * Demuestra: Polimorfismo y Sobreescritura
     */
    @Override
    public String getAccountType() {
        return "CUENTA CORRIENTE";
    }
    
    /**
     * Calcula las comisiones de la cuenta corriente
     * Demuestra: Sobreescritura de método abstracto
     */
    @Override
    public double calculateFees() {
        double fees = monthlyFee;
        // Cobrar por transacciones adicionales
        if (transactionCount > freeTransactions) {
            int extraTransactions = transactionCount - freeTransactions;
            fees += extraTransactions * 2000.0; // $2,000 por transacción extra
        }
        return fees;
    }
    
    /**
     * Sobrescribe el método withdraw para permitir sobregiro
     * Demuestra: Sobreescritura (Override) y extensión de funcionalidad
     */
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo");
        }
        if (!isActive()) {
            throw new IllegalStateException("La cuenta está inactiva");
        }
        if (amount > getWithdrawalLimit()) {
            throw new IllegalArgumentException("Excede el límite de retiro de $" + getWithdrawalLimit());
        }
        
        // Verificar sobregiro
        double availableWithOverdraft = balance + overdraftLimit;
        if (amount > availableWithOverdraft) {
            throw new IllegalArgumentException("Fondos insuficientes (incluyendo sobregiro)");
        }
        
        this.balance -= amount;
        this.transactionCount++;
        return true;
    }
    
    /**
     * Sobrescribe deposit para contar transacciones
     */
    @Override
    public boolean deposit(double amount) {
        boolean result = super.deposit(amount);
        this.transactionCount++;
        return result;
    }
    
    /**
     * Obtener saldo disponible incluyendo sobregiro
     * Demuestra: Sobreescritura
     */
    @Override
    public double getAvailableBalance() {
        return balance + overdraftLimit;
    }
    
    /**
     * Resetear contador de transacciones (mensual)
     */
    public void resetMonthlyTransactionCount() {
        this.transactionCount = 0;
    }
}
