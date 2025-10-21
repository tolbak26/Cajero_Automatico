package co.edu.umanizales.cajero_automatico.model.account;

import co.edu.umanizales.cajero_automatico.model.transaction.Transaction;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * CLASE BASE: Account
 * Representa una cuenta bancaria genérica.
 * Demuestra: Encapsulamiento, Abstracción, Composición (con Transaction)
 */
@Data
public abstract class Account {
    protected String accountNumber;
    protected double balance;
    protected String customerId;
    protected LocalDateTime creationDate;
    protected boolean active;
    protected List<Transaction> transactionHistory;
    protected double withdrawalLimit; // Límite de retiro por transacción
    
    public Account(String accountNumber, String customerId) {
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.balance = 0.0;
        this.creationDate = LocalDateTime.now();
        this.active = true;
        this.transactionHistory = new ArrayList<>();
        this.withdrawalLimit = 1000000.0; // Límite por defecto
    }
    
    /**
     * Método abstracto - debe ser implementado por subclases
     * Demuestra: Polimorfismo y Abstracción
     */
    public abstract String getAccountType();
    
    /**
     * Método abstracto para calcular intereses/comisiones
     * Cada tipo de cuenta tiene sus propias reglas
     */
    public abstract double calculateFees();
    
    /**
     * Depositar dinero en la cuenta
     * @param amount Monto a depositar
     * @return true si fue exitoso
     */
    public boolean deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo");
        }
        if (!active) {
            throw new IllegalStateException("La cuenta está inactiva");
        }
        this.balance += amount;
        return true;
    }
    
    /**
     * Retirar dinero de la cuenta
     * @param amount Monto a retirar
     * @return true si fue exitoso
     */
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo");
        }
        if (!active) {
            throw new IllegalStateException("La cuenta está inactiva");
        }
        if (amount > withdrawalLimit) {
            throw new IllegalArgumentException("Excede el límite de retiro de $" + withdrawalLimit);
        }
        if (balance < amount) {
            throw new IllegalArgumentException("Fondos insuficientes");
        }
        this.balance -= amount;
        return true;
    }
    
    /**
     * Agregar transacción al historial
     * Demuestra: Composición (Account tiene Transactions)
     */
    public void addTransaction(Transaction transaction) {
        this.transactionHistory.add(transaction);
    }
    
    /**
     * Obtener historial de transacciones
     */
    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }
    
    /**
     * Obtener saldo disponible
     */
    public double getAvailableBalance() {
        return balance;
    }
}
