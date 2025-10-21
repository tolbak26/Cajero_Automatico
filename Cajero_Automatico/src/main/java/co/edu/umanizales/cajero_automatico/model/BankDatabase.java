package co.edu.umanizales.cajero_automatico.model;

import co.edu.umanizales.cajero_automatico.model.account.Account;
import co.edu.umanizales.cajero_automatico.model.account.CheckingAccount;
import co.edu.umanizales.cajero_automatico.model.account.SavingsAccount;
import co.edu.umanizales.cajero_automatico.model.person.BankEmployee;
import co.edu.umanizales.cajero_automatico.model.person.Customer;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * CLASE: BankDatabase
 * Base de datos del banco - almacena clientes, cuentas, tarjetas
 * Demuestra: Composición, Asociaciones múltiples
 */
@Data
public class BankDatabase {
    private Map<String, Customer> customers;
    private Map<String, Account> accounts;
    private Map<String, Card> cards;
    private Map<String, BankEmployee> employees;
    private AtomicInteger transactionCounter;
    
    public BankDatabase() {
        this.customers = new HashMap<>();
        this.accounts = new HashMap<>();
        this.cards = new HashMap<>();
        this.employees = new HashMap<>();
        this.transactionCounter = new AtomicInteger(1);
        
        // Inicializar con datos de prueba
        initializeTestData();
    }
    
    /**
     * Inicializar datos de prueba
     */
    private void initializeTestData() {
        // Cliente 1
        Customer customer1 = new Customer("C001", "Juan", "Pérez", "123456789", "CUST001");
        customer1.setEmail("juan.perez@email.com");
        customer1.setPhone("3001234567");
        customers.put(customer1.getCustomerNumber(), customer1);
        
        // Cuenta de ahorros para cliente 1
        SavingsAccount savings1 = new SavingsAccount("1001", customer1.getCustomerId());
        savings1.deposit(1000000);
        accounts.put(savings1.getAccountNumber(), savings1);
        customer1.addAccount(savings1);
        
        // Tarjeta para cuenta 1001
        Card card1 = new Card("4111111111111111", "1234", "1001", customer1.getCustomerId());
        cards.put(card1.getCardNumber(), card1);
        
        // Cliente 2
        Customer customer2 = new Customer("C002", "María", "García", "987654321", "CUST002");
        customer2.setEmail("maria.garcia@email.com");
        customer2.setPhone("3009876543");
        customers.put(customer2.getCustomerNumber(), customer2);
        
        // Cuenta corriente para cliente 2
        CheckingAccount checking2 = new CheckingAccount("1002", customer2.getCustomerId());
        checking2.deposit(500000);
        accounts.put(checking2.getAccountNumber(), checking2);
        customer2.addAccount(checking2);
        
        // Tarjeta para cuenta 1002
        Card card2 = new Card("4222222222222222", "5678", "1002", customer2.getCustomerId());
        cards.put(card2.getCardNumber(), card2);
        
        // Empleado administrativo
        BankEmployee employee1 = new BankEmployee("E001", "Carlos", "López", "456789123", "EMP001");
        employee1.setPosition("Supervisor de Cajeros");
        employee1.setDepartment("Operaciones");
        employee1.grantATMAdminPermissions();
        employees.put(employee1.getEmployeeId(), employee1);
    }
    
    /**
     * Obtener cuenta por número
     */
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
    
    /**
     * Obtener tarjeta por número
     */
    public Card getCard(String cardNumber) {
        return cards.get(cardNumber);
    }
    
    /**
     * Obtener cliente por número
     */
    public Customer getCustomer(String customerNumber) {
        return customers.get(customerNumber);
    }
    
    /**
     * Obtener empleado por ID
     */
    public BankEmployee getEmployee(String employeeId) {
        return employees.get(employeeId);
    }
    
    /**
     * Autenticar tarjeta con PIN
     */
    public boolean authenticateCard(String cardNumber, String pin) {
        Card card = cards.get(cardNumber);
        if (card == null || card.isBlocked()) {
            return false;
        }
        return card.validatePin(pin);
    }
    
    /**
     * Obtener cuenta asociada a una tarjeta
     */
    public Account getAccountByCard(String cardNumber) {
        Card card = cards.get(cardNumber);
        if (card == null) {
            return null;
        }
        return accounts.get(card.getAccountNumber());
    }
    
    /**
     * Generar ID único de transacción
     */
    public String generateTransactionId() {
        return String.format("TRX%08d", transactionCounter.getAndIncrement());
    }
    
    /**
     * Agregar nueva cuenta
     */
    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }
    
    /**
     * Agregar nueva tarjeta
     */
    public void addCard(Card card) {
        cards.put(card.getCardNumber(), card);
    }
    
    /**
     * Agregar nuevo cliente
     */
    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerNumber(), customer);
    }
}
