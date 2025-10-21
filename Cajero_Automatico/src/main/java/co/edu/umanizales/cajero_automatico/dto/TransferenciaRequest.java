package co.edu.umanizales.cajero_automatico.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferenciaRequest {
    private String numeroCuentaOrigen;
    private String numeroCuentaDestino;
    private String pin;
    private double monto;
}
