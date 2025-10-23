package co.edu.umanizales.cajero_automatico.poo.personas.model;

// 1. Encapsulamiento, Clases, Objetos, Constructores
public class Persona {
    private String nombre;
    private int edad;

    // Constructor
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters y Setters (encapsulamiento)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    // 4. Sobrecarga de métodos
    public void saludar() {
        System.out.println("Hola!");
    }

    public void saludar(String mensaje) {
        System.out.println("Hola, " + mensaje);
    }

    // 5. Sobrescritura (ver subclase)
    public String presentarse() {
        return "Soy una persona llamada " + nombre;
    }
}
