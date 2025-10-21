package co.edu.umanizales.cajero_automatico.validator;

import lombok.Data;

/**
 * IMPLEMENTACIÓN: AmountValidator
 * Valida montos de transacciones
 * Demuestra: Implementación de interfaz
 */
@Data
public class AmountValidator implements Validator<Double> {
    private double minAmount;
    private double maxAmount;
    private double multipleOf;
    private String errorMessage;
    
    public AmountValidator(double minAmount, double maxAmount, double multipleOf) {
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.multipleOf = multipleOf;
        this.errorMessage = "";
    }
    
    /**
     * Implementa validación de monto
     * Demuestra: Implementación de interfaz
     */
    @Override
    public boolean validate(Double amount) {
        if (amount == null) {
            errorMessage = "Monto no puede ser nulo";
            return false;
        }
        
        if (amount <= 0) {
            errorMessage = "Monto debe ser mayor a cero";
            return false;
        }
        
        if (amount < minAmount) {
            errorMessage = String.format("Monto mínimo es $%.2f", minAmount);
            return false;
        }
        
        if (amount > maxAmount) {
            errorMessage = String.format("Monto máximo es $%.2f", maxAmount);
            return false;
        }
        
        if (multipleOf > 0 && amount % multipleOf != 0) {
            errorMessage = String.format("Monto debe ser múltiplo de $%.0f", multipleOf);
            return false;
        }
        
        errorMessage = "";
        return true;
    }
    
    @Override
    public String getErrorMessage() {
        return errorMessage;
    }
    
    @Override
    public void reset() {
        this.errorMessage = "";
    }
    
    /**
     * Validar que el monto no exceda el balance disponible
     */
    public boolean validateWithBalance(Double amount, double availableBalance) {
        if (!validate(amount)) {
            return false;
        }
        
        if (amount > availableBalance) {
            errorMessage = "Fondos insuficientes";
            return false;
        }
        
        return true;
    }
}
