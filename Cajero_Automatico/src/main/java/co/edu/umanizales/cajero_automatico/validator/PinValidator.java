package co.edu.umanizales.cajero_automatico.validator;

import co.edu.umanizales.cajero_automatico.model.Card;
import lombok.Data;

/**
 * IMPLEMENTACIÓN: PinValidator
 * Valida PINs y maneja intentos fallidos
 * Demuestra: Implementación de interfaz, Lógica de bloqueo
 */
@Data
public class PinValidator implements Validator<String> {
    private String correctPin;
    private int failedAttempts;
    private int maxAttempts;
    private boolean locked;
    private String errorMessage;
    private Card card; // Para bloquear la tarjeta si es necesario
    
    public PinValidator(String correctPin, int maxAttempts) {
        this.correctPin = correctPin;
        this.maxAttempts = maxAttempts;
        this.failedAttempts = 0;
        this.locked = false;
        this.errorMessage = "";
    }
    
    public PinValidator(Card card, int maxAttempts) {
        this.card = card;
        this.correctPin = card.getPin();
        this.maxAttempts = maxAttempts;
        this.failedAttempts = 0;
        this.locked = false;
        this.errorMessage = "";
    }
    
    /**
     * Implementa validación de PIN
     * Demuestra: Implementación de interfaz y lógica de bloqueo
     */
    @Override
    public boolean validate(String inputPin) {
        if (locked) {
            errorMessage = "Validador bloqueado por exceso de intentos fallidos";
            return false;
        }
        
        if (inputPin == null || inputPin.trim().isEmpty()) {
            errorMessage = "PIN no puede estar vacío";
            failedAttempts++;
            checkLockStatus();
            return false;
        }
        
        if (!inputPin.equals(correctPin)) {
            failedAttempts++;
            errorMessage = String.format("PIN incorrecto. Intentos restantes: %d", 
                maxAttempts - failedAttempts);
            checkLockStatus();
            return false;
        }
        
        // PIN correcto - resetear intentos
        failedAttempts = 0;
        errorMessage = "";
        return true;
    }
    
    /**
     * Verificar si debe bloquear
     */
    private void checkLockStatus() {
        if (failedAttempts >= maxAttempts) {
            locked = true;
            errorMessage = "Tarjeta bloqueada por exceso de intentos fallidos";
            
            // Bloquear la tarjeta si existe referencia
            if (card != null) {
                card.block("Exceso de intentos de PIN");
            }
        }
    }
    
    @Override
    public String getErrorMessage() {
        return errorMessage;
    }
    
    @Override
    public void reset() {
        this.failedAttempts = 0;
        this.locked = false;
        this.errorMessage = "";
    }
    
    /**
     * Obtener intentos restantes
     */
    public int getRemainingAttempts() {
        return Math.max(0, maxAttempts - failedAttempts);
    }
    
    /**
     * Verificar si está bloqueado
     */
    public boolean isLocked() {
        return locked;
    }
}
