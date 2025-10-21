package co.edu.umanizales.cajero_automatico.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultaSaldoRequest {
    private String numeroCuenta;
    private String pin;
}
