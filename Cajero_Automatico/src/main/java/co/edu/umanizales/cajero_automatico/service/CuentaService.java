package co.edu.umanizales.cajero_automatico.service;

import co.edu.umanizales.cajero_automatico.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class CuentaService {
    
    private final Map<String, Cuenta> cuentas = new HashMap<>();
    private final AtomicInteger transaccionIdCounter = new AtomicInteger(1);
    
    public CuentaService() {
        // Datos de prueba
        inicializarDatosPrueba();
    }
    
    private void inicializarDatosPrueba() {
        Cliente cliente1 = new Cliente("1", "Juan", "Pérez", "123456789", "3001234567", "juan@email.com");
        Cliente cliente2 = new Cliente("2", "María", "García", "987654321", "3009876543", "maria@email.com");
        
        Cuenta cuenta1 = new Cuenta("1001", TipoCuenta.AHORROS, "1234", cliente1);
        cuenta1.setSaldo(1000000);
        
        Cuenta cuenta2 = new Cuenta("1002", TipoCuenta.CORRIENTE, "5678", cliente2);
        cuenta2.setSaldo(500000);
        
        cuentas.put(cuenta1.getNumeroCuenta(), cuenta1);
        cuentas.put(cuenta2.getNumeroCuenta(), cuenta2);
    }
    
    public Cuenta obtenerCuenta(String numeroCuenta) {
        return cuentas.get(numeroCuenta);
    }
    
    public List<Cuenta> obtenerTodasLasCuentas() {
        return new ArrayList<>(cuentas.values());
    }
    
    public Cuenta crearCuenta(Cuenta cuenta) {
        if (cuentas.containsKey(cuenta.getNumeroCuenta())) {
            throw new IllegalArgumentException("Ya existe una cuenta con ese número");
        }
        cuentas.put(cuenta.getNumeroCuenta(), cuenta);
        return cuenta;
    }
    
    public double consultarSaldo(String numeroCuenta, String pin) {
        Cuenta cuenta = validarCuentaYPin(numeroCuenta, pin);
        
        // Registrar transacción de consulta
        Transaccion transaccion = new Transaccion(
            generarIdTransaccion(),
            TipoTransaccion.CONSULTA_SALDO,
            0,
            numeroCuenta,
            cuenta.getSaldo(),
            cuenta.getSaldo()
        );
        transaccion.setDescripcion("Consulta de saldo");
        cuenta.agregarTransaccion(transaccion);
        
        return cuenta.getSaldo();
    }
    
    public Transaccion realizarRetiro(String numeroCuenta, String pin, double monto) {
        validarMonto(monto);
        Cuenta cuenta = validarCuentaYPin(numeroCuenta, pin);
        
        if (cuenta.getSaldo() < monto) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        
        double saldoAnterior = cuenta.getSaldo();
        cuenta.setSaldo(cuenta.getSaldo() - monto);
        
        Transaccion transaccion = new Transaccion(
            generarIdTransaccion(),
            TipoTransaccion.RETIRO,
            monto,
            numeroCuenta,
            saldoAnterior,
            cuenta.getSaldo()
        );
        transaccion.setDescripcion("Retiro en cajero automático");
        cuenta.agregarTransaccion(transaccion);
        
        return transaccion;
    }
    
    public Transaccion realizarDeposito(String numeroCuenta, double monto) {
        validarMonto(monto);
        Cuenta cuenta = obtenerCuenta(numeroCuenta);
        
        if (cuenta == null) {
            throw new IllegalArgumentException("Cuenta no encontrada");
        }
        
        if (!cuenta.isActiva()) {
            throw new IllegalArgumentException("La cuenta está inactiva");
        }
        
        double saldoAnterior = cuenta.getSaldo();
        cuenta.setSaldo(cuenta.getSaldo() + monto);
        
        Transaccion transaccion = new Transaccion(
            generarIdTransaccion(),
            TipoTransaccion.DEPOSITO,
            monto,
            numeroCuenta,
            saldoAnterior,
            cuenta.getSaldo()
        );
        transaccion.setDescripcion("Depósito en cajero automático");
        cuenta.agregarTransaccion(transaccion);
        
        return transaccion;
    }
    
    public Transaccion realizarTransferencia(String numeroCuentaOrigen, String numeroCuentaDestino, String pin, double monto) {
        validarMonto(monto);
        
        if (numeroCuentaOrigen.equals(numeroCuentaDestino)) {
            throw new IllegalArgumentException("No se puede transferir a la misma cuenta");
        }
        
        Cuenta cuentaOrigen = validarCuentaYPin(numeroCuentaOrigen, pin);
        Cuenta cuentaDestino = obtenerCuenta(numeroCuentaDestino);
        
        if (cuentaDestino == null) {
            throw new IllegalArgumentException("Cuenta destino no encontrada");
        }
        
        if (!cuentaDestino.isActiva()) {
            throw new IllegalArgumentException("La cuenta destino está inactiva");
        }
        
        if (cuentaOrigen.getSaldo() < monto) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        
        // Realizar transferencia
        double saldoAnteriorOrigen = cuentaOrigen.getSaldo();
        cuentaOrigen.setSaldo(cuentaOrigen.getSaldo() - monto);
        
        double saldoAnteriorDestino = cuentaDestino.getSaldo();
        cuentaDestino.setSaldo(cuentaDestino.getSaldo() + monto);
        
        String idTransaccion = generarIdTransaccion();
        
        // Transacción en cuenta origen
        Transaccion transaccionOrigen = new Transaccion(
            idTransaccion,
            TipoTransaccion.TRANSFERENCIA,
            monto,
            numeroCuentaOrigen,
            saldoAnteriorOrigen,
            cuentaOrigen.getSaldo()
        );
        transaccionOrigen.setCuentaDestino(numeroCuentaDestino);
        transaccionOrigen.setDescripcion("Transferencia a cuenta " + numeroCuentaDestino);
        cuentaOrigen.agregarTransaccion(transaccionOrigen);
        
        // Transacción en cuenta destino
        Transaccion transaccionDestino = new Transaccion(
            generarIdTransaccion(),
            TipoTransaccion.TRANSFERENCIA,
            monto,
            numeroCuentaDestino,
            saldoAnteriorDestino,
            cuentaDestino.getSaldo()
        );
        transaccionDestino.setCuentaDestino(numeroCuentaOrigen);
        transaccionDestino.setDescripcion("Transferencia desde cuenta " + numeroCuentaOrigen);
        cuentaDestino.agregarTransaccion(transaccionDestino);
        
        return transaccionOrigen;
    }
    
    public List<Transaccion> obtenerHistorialTransacciones(String numeroCuenta, String pin) {
        Cuenta cuenta = validarCuentaYPin(numeroCuenta, pin);
        return new ArrayList<>(cuenta.getTransacciones());
    }
    
    private Cuenta validarCuentaYPin(String numeroCuenta, String pin) {
        Cuenta cuenta = obtenerCuenta(numeroCuenta);
        
        if (cuenta == null) {
            throw new IllegalArgumentException("Cuenta no encontrada");
        }
        
        if (!cuenta.isActiva()) {
            throw new IllegalArgumentException("La cuenta está inactiva");
        }
        
        if (!cuenta.validarPin(pin)) {
            throw new IllegalArgumentException("PIN incorrecto");
        }
        
        return cuenta;
    }
    
    private void validarMonto(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }
    }
    
    private String generarIdTransaccion() {
        return "TRX" + String.format("%08d", transaccionIdCounter.getAndIncrement());
    }
}
