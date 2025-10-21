package co.edu.umanizales.cajero_automatico.service;

import co.edu.umanizales.cajero_automatico.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaServiceTest {

    private CuentaService cuentaService;

    @BeforeEach
    void setUp() {
        cuentaService = new CuentaService();
    }

    @Test
    void testConsultarSaldoExitoso() {
        double saldo = cuentaService.consultarSaldo("1001", "1234");
        assertEquals(1000000, saldo);
    }

    @Test
    void testConsultarSaldoPinIncorrecto() {
        assertThrows(IllegalArgumentException.class, () -> {
            cuentaService.consultarSaldo("1001", "0000");
        });
    }

    @Test
    void testRetiroExitoso() {
        Transaccion transaccion = cuentaService.realizarRetiro("1001", "1234", 50000);
        
        assertNotNull(transaccion);
        assertEquals(TipoTransaccion.RETIRO, transaccion.getTipo());
        assertEquals(50000, transaccion.getMonto());
        
        // Verificar que el saldo se actualizó
        double nuevoSaldo = cuentaService.consultarSaldo("1001", "1234");
        assertEquals(950000, nuevoSaldo);
    }

    @Test
    void testRetiroSaldoInsuficiente() {
        assertThrows(IllegalArgumentException.class, () -> {
            cuentaService.realizarRetiro("1001", "1234", 2000000);
        });
    }

    @Test
    void testDepositoExitoso() {
        Transaccion transaccion = cuentaService.realizarDeposito("1001", 100000);
        
        assertNotNull(transaccion);
        assertEquals(TipoTransaccion.DEPOSITO, transaccion.getTipo());
        assertEquals(100000, transaccion.getMonto());
        
        // Verificar que el saldo se actualizó
        double nuevoSaldo = cuentaService.consultarSaldo("1001", "1234");
        assertEquals(1100000, nuevoSaldo);
    }

    @Test
    void testTransferenciaExitosa() {
        Transaccion transaccion = cuentaService.realizarTransferencia("1001", "1002", "1234", 75000);
        
        assertNotNull(transaccion);
        assertEquals(TipoTransaccion.TRANSFERENCIA, transaccion.getTipo());
        assertEquals(75000, transaccion.getMonto());
        
        // Verificar saldos
        double saldoOrigen = cuentaService.consultarSaldo("1001", "1234");
        double saldoDestino = cuentaService.consultarSaldo("1002", "5678");
        
        assertEquals(925000, saldoOrigen);
        assertEquals(575000, saldoDestino);
    }

    @Test
    void testTransferenciaMismaCuenta() {
        assertThrows(IllegalArgumentException.class, () -> {
            cuentaService.realizarTransferencia("1001", "1001", "1234", 50000);
        });
    }

    @Test
    void testCrearCuentaNueva() {
        Cliente nuevoCliente = new Cliente("3", "Carlos", "López", "456789123", "3005556677", "carlos@email.com");
        Cuenta nuevaCuenta = new Cuenta("1003", TipoCuenta.AHORROS, "9999", nuevoCliente);
        
        Cuenta cuentaCreada = cuentaService.crearCuenta(nuevaCuenta);
        
        assertNotNull(cuentaCreada);
        assertEquals("1003", cuentaCreada.getNumeroCuenta());
        
        // Verificar que se puede consultar
        Cuenta cuentaObtenida = cuentaService.obtenerCuenta("1003");
        assertNotNull(cuentaObtenida);
    }

    @Test
    void testCrearCuentaDuplicada() {
        Cliente cliente = new Cliente("4", "Ana", "Martínez", "789456123", "3007778899", "ana@email.com");
        Cuenta cuenta = new Cuenta("1001", TipoCuenta.CORRIENTE, "8888", cliente);
        
        assertThrows(IllegalArgumentException.class, () -> {
            cuentaService.crearCuenta(cuenta);
        });
    }
}
