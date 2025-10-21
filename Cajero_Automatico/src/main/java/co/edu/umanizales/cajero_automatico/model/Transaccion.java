package co.edu.umanizales.cajero_automatico.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaccion {
    private String id;
    private TipoTransaccion tipo;
    private double monto;
    private LocalDateTime fecha;
    private String numeroCuenta;
    private String cuentaDestino; // Para transferencias
    private double saldoAnterior;
    private double saldoNuevo;
    private String descripcion;
    
    public Transaccion(String id, TipoTransaccion tipo, double monto, String numeroCuenta, double saldoAnterior, double saldoNuevo) {
        this.id = id;
        this.tipo = tipo;
        this.monto = monto;
        this.numeroCuenta = numeroCuenta;
        this.fecha = LocalDateTime.now();
        this.saldoAnterior = saldoAnterior;
        this.saldoNuevo = saldoNuevo;
    }
}
