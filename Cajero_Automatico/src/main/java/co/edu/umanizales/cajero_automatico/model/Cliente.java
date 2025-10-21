package co.edu.umanizales.cajero_automatico.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    private String id;
    private String nombre;
    private String apellido;
    private String documentoIdentidad;
    private String telefono;
    private String email;
}
