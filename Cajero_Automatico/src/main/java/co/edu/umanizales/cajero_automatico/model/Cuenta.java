package co.edu.umanizales.cajero_automatico.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cuenta {
    private String numeroCuenta;
    private TipoCuenta tipoCuenta;
    private double saldo;
    private String pin;
    private Cliente cliente;
    private LocalDateTime fechaCreacion;
    private boolean activa;
    private List<Transaccion> transacciones = new ArrayList<>();
    
    public Cuenta(String numeroCuenta, TipoCuenta tipoCuenta, String pin, Cliente cliente) {
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.saldo = 0.0;
        this.pin = pin;
        this.cliente = cliente;
        this.fechaCreacion = LocalDateTime.now();
        this.activa = true;
        this.transacciones = new ArrayList<>();
    }
    
    public boolean validarPin(String pinIngresado) {
        return this.pin.equals(pinIngresado);
    }
    
    public void agregarTransaccion(Transaccion transaccion) {
        this.transacciones.add(transaccion);
    }
}
