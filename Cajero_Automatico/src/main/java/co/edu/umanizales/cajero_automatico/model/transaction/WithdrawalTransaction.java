package co.edu.umanizales.cajero_automatico.model.transaction;

import co.edu.umanizales.cajero_automatico.model.account.Account;
import lombok.Getter;
import lombok.Setter;

/**
 * SUBCLASE: WithdrawalTransaction (Transacción de retiro)
 * Extiende de Transaction
 * Demuestra: Herencia, Sobreescritura, Asociación (con Account)
 */
@Getter
@Setter
public class WithdrawalTransaction extends Transaction {
    private Account account;
    private boolean cashDispensed;
    
    public WithdrawalTransaction(String id, String accountNumber, double amount, Account account) {
        super(id, accountNumber, amount);
        this.account = account;
        this.cashDispensed = false;
        this.description = "Retiro en cajero automático";
    }
    
    /**
     * Sobreescribe el método abstracto
     * Demuestra: Polimorfismo y Sobreescritura
     */
    @Override
    public String getTransactionType() {
        return "RETIRO";
    }
    
    /**
     * Validar transacción de retiro
     * Demuestra: Sobreescritura
     */
    @Override
    public boolean validate() {
        if (account == null || !account.isActive()) {
            fail("Cuenta inválida o inactiva");
            return false;
        }
        
        if (amount <= 0) {
            fail("Monto inválido");
            return false;
        }
        
        if (amount % 10000 != 0) {
            fail("El monto debe ser múltiplo de $10,000");
            return false;
        }
        
        if (account.getBalance() < amount) {
            fail("Fondos insuficientes");
            return false;
        }
        
        return true;
    }
    
    /**
     * Ejecutar retiro
     * Demuestra: Sobreescritura y lógica específica
     */
    @Override
    public boolean execute() {
        if (!validate()) {
            return false;
        }
        
        try {
            this.balanceBefore = account.getBalance();
            account.withdraw(amount);
            this.balanceAfter = account.getBalance();
            this.cashDispensed = true;
            complete();
            account.addTransaction(this);
            return true;
        } catch (Exception e) {
            fail(e.getMessage());
            return false;
        }
    }
}
