package co.edu.umanizales.cajero_automatico.model.transaction;

import co.edu.umanizales.cajero_automatico.model.account.Account;
import lombok.Getter;
import lombok.Setter;

/**
 * SUBCLASE: BalanceInquiryTransaction (Consulta de saldo)
 * Extiende de Transaction
 * Demuestra: Herencia, Sobreescritura
 */
@Getter
@Setter
public class BalanceInquiryTransaction extends Transaction {
    private Account account;
    
    public BalanceInquiryTransaction(String id, String accountNumber, Account account) {
        super(id, accountNumber, 0.0); // Consulta no tiene monto
        this.account = account;
        this.description = "Consulta de saldo";
    }
    
    @Override
    public String getTransactionType() {
        return "CONSULTA_SALDO";
    }
    
    @Override
    public boolean validate() {
        if (account == null || !account.isActive()) {
            fail("Cuenta inválida o inactiva");
            return false;
        }
        return true;
    }
    
    @Override
    public boolean execute() {
        if (!validate()) {
            return false;
        }
        
        try {
            this.balanceBefore = account.getBalance();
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
