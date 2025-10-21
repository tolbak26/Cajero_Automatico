package co.edu.umanizales.cajero_automatico.model.account;

import lombok.Getter;
import lombok.Setter;

/**
 * SUBCLASE: SavingsAccount (Cuenta de Ahorros)
 * Extiende de Account
 * Demuestra: Herencia, Sobreescritura (Override)
 */
@Getter
@Setter
public class SavingsAccount extends Account {
    private double interestRate; // Tasa de interés anual
    private int maxWithdrawalsPerMonth; // Máximo de retiros mensuales
    private int withdrawalCount; // Contador de retiros del mes
    private double minimumBalance; // Saldo mínimo requerido
    
    public SavingsAccount(String accountNumber, String customerId) {
        super(accountNumber, customerId);
        this.interestRate = 0.05; // 5% anual
        this.maxWithdrawalsPerMonth = 3; // Máximo 3 retiros al mes
        this.withdrawalCount = 0;
        this.minimumBalance = 50000.0; // Saldo mínimo $50,000
        this.withdrawalLimit = 1000000.0; // Límite de retiro
    }
    
    /**
     * Sobreescribe el método abstracto de Account
     * Demuestra: Polimorfismo y Sobreescritura
     */
    @Override
    public String getAccountType() {
        return "CUENTA DE AHORROS";
    }
    
    /**
     * Calcula los intereses generados (no cobra comisiones)
     * Demuestra: Sobreescritura de método abstracto
     * @return Intereses generados (valor negativo = ganancia para el cliente)
     */
    @Override
    public double calculateFees() {
        // En cuentas de ahorro, esto retorna intereses ganados (negativo = ganancia)
        double monthlyInterest = balance * (interestRate / 12);
        return -monthlyInterest; // Negativo porque es ganancia
    }
    
    /**
     * Sobrescribe withdraw para validar límite de retiros mensuales
     * Demuestra: Sobreescritura (Override) y reglas de negocio específicas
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
        
        // Verificar límite de retiros mensuales
        if (withdrawalCount >= maxWithdrawalsPerMonth) {
            throw new IllegalArgumentException(
                "Ha alcanzado el límite de " + maxWithdrawalsPerMonth + " retiros mensuales"
            );
        }
        
        // Verificar que no baje del saldo mínimo
        if ((balance - amount) < minimumBalance) {
            throw new IllegalArgumentException(
                "El retiro dejaría la cuenta por debajo del saldo mínimo de $" + minimumBalance
            );
        }
        
        this.balance -= amount;
        this.withdrawalCount++;
        return true;
    }
    
    /**
     * Aplicar intereses mensuales
     */
    public void applyMonthlyInterest() {
        double interest = balance * (interestRate / 12);
        this.balance += interest;
    }
    
    /**
     * Resetear contador de retiros (mensual)
     */
    public void resetMonthlyWithdrawalCount() {
        this.withdrawalCount = 0;
    }
    
    /**
     * Obtener interés mensual estimado
     */
    public double getEstimatedMonthlyInterest() {
        return balance * (interestRate / 12);
    }
}
