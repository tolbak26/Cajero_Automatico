package co.edu.umanizales.cajero_automatico;

import co.edu.umanizales.cajero_automatico.model.*;
import co.edu.umanizales.cajero_automatico.model.person.BankEmployee;

/**
 * CLASE DEMO
 * Ejecuta todos los casos de uso del sistema de cajero automático
 * Demuestra: Funcionamiento completo del sistema con todos los principios POO
 */
public class Demo {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║    SISTEMA DE CAJERO AUTOMÁTICO - DEMO COMPLETO           ║");
        System.out.println("║    Demonstración de Programación Orientada a Objetos      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        // Inicializar sistema
        BankDatabase database = new BankDatabase();
        ATM atm = new ATM("ATM001", "Centro Comercial Principal", database);
        
        System.out.println(atm.getATMStatus());
        System.out.println();
        
        // ESCENARIO 1: Consulta de saldo exitosa
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 1: Consulta de saldo exitosa");
        System.out.println("=".repeat(60));
        
        atm.insertCard("4111111111111111");
        atm.authenticatePin("1234");
        atm.checkBalance();
        atm.ejectCard();
        
        // ESCENARIO 2: Intento de PIN erróneo (demostrar bloqueo)
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 2: Intentos de PIN erróneo - Bloqueo de tarjeta");
        System.out.println("=".repeat(60));
        
        atm.insertCard("4222222222222222");
        System.out.println("\nIntento 1 - PIN incorrecto:");
        atm.authenticatePin("0000");
        
        System.out.println("\nIntento 2 - PIN incorrecto:");
        atm.authenticatePin("1111");
        
        System.out.println("\nIntento 3 - PIN incorrecto (bloqueará tarjeta):");
        atm.authenticatePin("9999");
        
        // ESCENARIO 3: Retiro exitoso
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 3: Retiro de efectivo exitoso");
        System.out.println("=".repeat(60));
        
        atm.insertCard("4111111111111111");
        atm.authenticatePin("1234");
        System.out.println("\nRetirando $200,000...");
        atm.withdrawCash(200000);
        atm.ejectCard();
        
        // ESCENARIO 4: Intento de retiro con fondos insuficientes
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 4: Intento de retiro con fondos insuficientes");
        System.out.println("=".repeat(60));
        
        atm.insertCard("4111111111111111");
        atm.authenticatePin("1234");
        System.out.println("\nIntentando retirar $5,000,000 (excede saldo)...");
        atm.withdrawCash(5000000);
        atm.ejectCard();
        
        // ESCENARIO 5: Depósito exitoso
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 5: Depósito de efectivo exitoso");
        System.out.println("=".repeat(60));
        
        atm.insertCard("4111111111111111");
        atm.authenticatePin("1234");
        System.out.println("\nDepositando $500,000...");
        atm.depositCash(500000);
        atm.checkBalance();
        atm.ejectCard();
        
        // ESCENARIO 6: Transferencia entre cuentas
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 6: Transferencia entre cuentas");
        System.out.println("=".repeat(60));
        
        atm.insertCard("4111111111111111");
        atm.authenticatePin("1234");
        System.out.println("\nTransfiriendo $100,000 a cuenta 1002...");
        atm.transferMoney("1002", 100000);
        atm.checkBalance();
        atm.ejectCard();
        
        // Verificar saldo de cuenta destino
        System.out.println("\nVerificando cuenta destino (1002):");
        // Desbloquear tarjeta 2 para demostración (en producción se haría por admin)
        Card card2 = database.getCard("4222222222222222");
        card2.unblock();
        card2.setPin("5678");
        
        atm.insertCard("4222222222222222");
        atm.authenticatePin("5678");
        atm.checkBalance();
        atm.ejectCard();
        
        // ESCENARIO 7: Validación de montos inválidos
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 7: Validación de montos inválidos");
        System.out.println("=".repeat(60));
        
        atm.insertCard("4111111111111111");
        atm.authenticatePin("1234");
        
        System.out.println("\nIntentando retirar $5,500 (no es múltiplo de 10,000)...");
        atm.withdrawCash(5500);
        
        System.out.println("\nIntentando retirar $5,000 (menor al mínimo)...");
        atm.withdrawCash(5000);
        
        System.out.println("\nIntentando retirar $3,000,000 (excede máximo)...");
        atm.withdrawCash(3000000);
        
        atm.ejectCard();
        
        // ESCENARIO 8: Reposición de efectivo (operación administrativa)
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 8: Reposición de efectivo por personal");
        System.out.println("=".repeat(60));
        
        BankEmployee admin = database.getEmployee("EMP001");
        System.out.println("\nEmpleado: " + admin.getFullName());
        System.out.println("Cargo: " + admin.getPosition());
        System.out.println("\nReponiendo 100 billetes de $100,000...");
        atm.replenishCash(admin, 100000, 100);
        
        System.out.println("\nEstado actualizado del cajero:");
        System.out.println(atm.getATMStatus());
        
        // ESCENARIO 9: Demostración de diferencias entre tipos de cuenta
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 9: Comportamiento diferenciado por tipo de cuenta");
        System.out.println("=".repeat(60));
        
        System.out.println("\nCUENTA 1001 - Cuenta de Ahorros:");
        atm.insertCard("4111111111111111");
        atm.authenticatePin("1234");
        System.out.println("Tipo: " + database.getAccount("1001").getAccountType());
        System.out.println("Saldo: $" + database.getAccount("1001").getBalance());
        System.out.println("Límite de retiro: $" + database.getAccount("1001").getWithdrawalLimit());
        atm.ejectCard();
        
        System.out.println("\nCUENTA 1002 - Cuenta Corriente:");
        atm.insertCard("4222222222222222");
        atm.authenticatePin("5678");
        System.out.println("Tipo: " + database.getAccount("1002").getAccountType());
        System.out.println("Saldo: $" + database.getAccount("1002").getBalance());
        System.out.println("Límite de retiro: $" + database.getAccount("1002").getWithdrawalLimit());
        atm.ejectCard();
        
        // ESCENARIO 10: Historial de transacciones
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 10: Historial de transacciones");
        System.out.println("=".repeat(60));
        
        atm.insertCard("4111111111111111");
        atm.authenticatePin("1234");
        
        System.out.println("\nHistorial de transacciones de la cuenta 1001:");
        var account1 = database.getAccount("1001");
        var history = account1.getTransactionHistory();
        
        System.out.println("Total de transacciones: " + history.size());
        System.out.println("\nÚltimas 5 transacciones:");
        int count = 0;
        for (int i = history.size() - 1; i >= 0 && count < 5; i--, count++) {
            var tx = history.get(i);
            System.out.println(String.format("- %s | %s | $%.2f | Saldo: $%.2f",
                tx.getTimestamp().toString(),
                tx.getTransactionType(),
                tx.getAmount(),
                tx.getBalanceAfter()
            ));
        }
        
        atm.ejectCard();
        
        // RESUMEN FINAL
        System.out.println("\n" + "╔" + "=".repeat(58) + "╗");
        System.out.println("║" + " ".repeat(15) + "DEMO COMPLETADO EXITOSAMENTE" + " ".repeat(15) + "║");
        System.out.println("╚" + "=".repeat(58) + "╝");
        
        System.out.println("\n✓ Todos los principios POO demostrados:");
        System.out.println("  • Herencia: Account, Person, Transaction, Device");
        System.out.println("  • Polimorfismo: Métodos abstractos y sobreescritos");
        System.out.println("  • Encapsulamiento: Getters/Setters, atributos privados");
        System.out.println("  • Abstracción: Clases abstractas e interfaces");
        System.out.println("  • Composición: ATM tiene Devices");
        System.out.println("  • Asociación: Relaciones entre Customer, Account, Card");
        System.out.println("  • Constructores: Inicialización de objetos");
        System.out.println("  • Modularidad: Organización en paquetes");
        System.out.println("  • Sobreescritura: Override en todas las jerarquías");
        System.out.println("  • Validaciones: PinValidator, AmountValidator");
        System.out.println("  • Manejo de errores: Excepciones y validaciones");
        
        System.out.println("\n✓ Casos de uso implementados:");
        System.out.println("  1. Consulta de saldo");
        System.out.println("  2. Validación de PIN con bloqueo");
        System.out.println("  3. Retiro de efectivo");
        System.out.println("  4. Validación de fondos insuficientes");
        System.out.println("  5. Depósito de efectivo");
        System.out.println("  6. Transferencia entre cuentas");
        System.out.println("  7. Validación de montos");
        System.out.println("  8. Reposición de efectivo (admin)");
        System.out.println("  9. Tipos de cuenta diferenciados");
        System.out.println("  10. Historial de transacciones");
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Para ejecutar el servidor REST API, use:");
        System.out.println("  mvnw spring-boot:run");
        System.out.println("=".repeat(60));
    }
}
