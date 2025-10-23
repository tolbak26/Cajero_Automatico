package co.edu.umanizales.cajero_automatico.poo.personas.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// 11. Colecciones, Streams, Excepciones
public class Empresa {
    private final List<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado(Empleado e) {
        empleados.add(e);
    }

    public List<String> listarNombres() {
        return empleados.stream()
                .map(Empleado::getNombre)
                .collect(Collectors.toList());
    }

    public void mostrarEmpleados() {
        try {
            if (empleados.isEmpty()) {
                throw new Exception("No hay empleados registrados");
            }
            empleados.forEach(e -> System.out.println(e.presentarse()));
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
