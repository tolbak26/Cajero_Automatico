package co.edu.umanizales.cajero_automatico.model;

import lombok.Data;

import java.time.LocalDate;

/**
 * CLASE: Card (Tarjeta bancaria)
 * Demuestra: Encapsulamiento, Asociación con Account
 */
@Data
public class Card {
    private String cardNumber;
    private String pin;
    private String accountNumber;
    private String customerId;
    private LocalDate expirationDate;
    private String cardType; // DEBIT, CREDIT
    private boolean blocked;
    private String blockReason;
    private int dailyWithdrawalLimit;
    private double dailyWithdrawalAmount;
    private LocalDate lastWithdrawalDate;
    
    public Card(String cardNumber, String pin, String accountNumber, String customerId) {
        this.cardNumber = cardNumber;
        this.pin = pin;
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.expirationDate = LocalDate.now().plusYears(3);
        this.cardType = "DEBIT";
        this.blocked = false;
        this.blockReason = "";
        this.dailyWithdrawalLimit = 2000000; // $2,000,000 diarios
        this.dailyWithdrawalAmount = 0.0;
        this.lastWithdrawalDate = LocalDate.now();
    }
    
    /**
     * Validar PIN
     */
    public boolean validatePin(String inputPin) {
        if (blocked) {
            return false;
        }
        return this.pin.equals(inputPin);
    }
    
    /**
     * Bloquear tarjeta
     */
    public void block(String reason) {
        this.blocked = true;
        this.blockReason = reason;
    }
    
    /**
     * Desbloquear tarjeta
     */
    public void unblock() {
        this.blocked = false;
        this.blockReason = "";
    }
    
    /**
     * Verificar si la tarjeta está vigente
     */
    public boolean isValid() {
        return !blocked && LocalDate.now().isBefore(expirationDate);
    }
    
    /**
     * Registrar retiro del día
     */
    public boolean registerWithdrawal(double amount) {
        // Resetear si es un nuevo día
        if (!lastWithdrawalDate.equals(LocalDate.now())) {
            dailyWithdrawalAmount = 0.0;
            lastWithdrawalDate = LocalDate.now();
        }
        
        if (dailyWithdrawalAmount + amount > dailyWithdrawalLimit) {
            return false;
        }
        
        dailyWithdrawalAmount += amount;
        return true;
    }
    
    /**
     * Obtener límite diario restante
     */
    public double getRemainingDailyLimit() {
        if (!lastWithdrawalDate.equals(LocalDate.now())) {
            return dailyWithdrawalLimit;
        }
        return dailyWithdrawalLimit - dailyWithdrawalAmount;
    }
}
