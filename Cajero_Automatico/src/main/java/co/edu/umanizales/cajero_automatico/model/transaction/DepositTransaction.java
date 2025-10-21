package co.edu.umanizales.cajero_automatico.model.transaction;

import co.edu.umanizales.cajero_automatico.model.account.Account;
import lombok.Getter;
import lombok.Setter;

/**
 * SUBCLASE: DepositTransaction (Transacción de depósito)
 * Extiende de Transaction
 * Demuestra: Herencia, Sobreescritura
 */
@Getter
@Setter
public class DepositTransaction extends Transaction {
    private Account account;
    private String depositMethod; // CASH, CHECK, TRANSFER
    
    public DepositTransaction(String id, String accountNumber, double amount, Account account) {
        super(id, accountNumber, amount);
        this.account = account;
        this.depositMethod = "CASH";
        this.description = "Depósito en cajero automático";
    }
    
    /**
     * Sobreescribe el método abstracto
     * Demuestra: Polimorfismo y Sobreescritura
     */
    @Override
    public String getTransactionType() {
        return "DEPOSITO";
    }
    
    /**
     * Validar transacción de depósito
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
        
        return true;
    }
    
    /**
     * Ejecutar depósito
     * Demuestra: Sobreescritura y lógica específica
     */
    @Override
    public boolean execute() {
        if (!validate()) {
            return false;
        }
        
        try {
            this.balanceBefore = account.getBalance();
            account.deposit(amount);
            this.balanceAfter = account.getBalance();
            complete();
            account.addTransaction(this);
            return true;
        } catch (Exception e) {
            fail(e.getMessage());
            return false;
        }
    }
}
