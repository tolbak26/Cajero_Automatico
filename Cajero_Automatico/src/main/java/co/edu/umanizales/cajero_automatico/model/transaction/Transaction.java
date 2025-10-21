package co.edu.umanizales.cajero_automatico.model.transaction;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * CLASE BASE: Transaction
 * Representa una transacción bancaria genérica
 * Demuestra: Encapsulamiento, Abstracción, Polimorfismo
 */
@Data
public abstract class Transaction {
    protected String id;
    protected String accountNumber;
    protected double amount;
    protected LocalDateTime timestamp;
    protected String status; // PENDING, COMPLETED, FAILED
    protected String description;
    protected double balanceBefore;
    protected double balanceAfter;
    
    public Transaction(String id, String accountNumber, double amount) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.status = "PENDING";
    }
    
    /**
     * Método abstracto - cada tipo de transacción se ejecuta diferente
     * Demuestra: Polimorfismo y Abstracción
     */
    public abstract boolean execute();
    
    /**
     * Método abstracto - tipo de transacción
     */
    public abstract String getTransactionType();
    
    /**
     * Método abstracto - validar la transacción
     */
    public abstract boolean validate();
    
    /**
     * Marcar transacción como completada
     */
    public void complete() {
        this.status = "COMPLETED";
    }
    
    /**
     * Marcar transacción como fallida
     */
    public void fail(String reason) {
        this.status = "FAILED";
        this.description = reason;
    }
    
    /**
     * Obtener descripción de la transacción
     */
    public String getTransactionDescription() {
        return String.format("%s - $%.2f en cuenta %s", 
            getTransactionType(), amount, accountNumber);
    }
}
