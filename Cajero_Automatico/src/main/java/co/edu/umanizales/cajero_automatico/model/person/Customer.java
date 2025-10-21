package co.edu.umanizales.cajero_automatico.model.person;

import co.edu.umanizales.cajero_automatico.model.account.Account;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * SUBCLASE: Customer (Cliente del banco)
 * Extiende de Person
 * Demuestra: Herencia, Sobreescritura, Asociación (con Account)
 */
@Getter
@Setter
public class Customer extends Person {
    private String customerNumber; // Número único de cliente
    private LocalDateTime registrationDate;
    private List<Account> accounts; // Asociación con Account
    private String customerType; // VIP, Regular, etc.
    private boolean active;
    
    public Customer(String id, String firstName, String lastName, String documentId, String customerNumber) {
        super(id, firstName, lastName, documentId);
        this.customerNumber = customerNumber;
        this.registrationDate = LocalDateTime.now();
        this.accounts = new ArrayList<>();
        this.customerType = "REGULAR";
        this.active = true;
    }
    
    /**
     * Sobreescribe el método abstracto de Person
     * Demuestra: Polimorfismo y Sobreescritura
     */
    @Override
    public String getRole() {
        return "CLIENTE";
    }
    
    /**
     * Información específica del cliente
     * Demuestra: Sobreescritura
     */
    @Override
    public String getSpecificInfo() {
        return String.format("Cliente #%s, Tipo: %s, Cuentas: %d", 
            customerNumber, customerType, accounts.size());
    }
    
    /**
     * Agregar una cuenta al cliente
     * Demuestra: Asociación (Customer tiene Accounts)
     */
    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("La cuenta no puede ser null");
        }
        this.accounts.add(account);
    }
    
    /**
     * Obtener cuenta por número
     */
    public Account getAccountByNumber(String accountNumber) {
        return accounts.stream()
            .filter(acc -> acc.getAccountNumber().equals(accountNumber))
            .findFirst()
            .orElse(null);
    }
    
    /**
     * Obtener todas las cuentas
     */
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts);
    }
    
    /**
     * Calcular saldo total de todas las cuentas
     */
    public double getTotalBalance() {
        return accounts.stream()
            .mapToDouble(Account::getBalance)
            .sum();
    }
    
    /**
     * Verificar si el cliente tiene cuentas activas
     */
    public boolean hasActiveAccounts() {
        return accounts.stream().anyMatch(Account::isActive);
    }
    
    /**
     * Promover a cliente VIP (si cumple requisitos)
     */
    public void promoteToVIP() {
        if (getTotalBalance() >= 10000000) { // $10 millones
            this.customerType = "VIP";
        }
    }
}
