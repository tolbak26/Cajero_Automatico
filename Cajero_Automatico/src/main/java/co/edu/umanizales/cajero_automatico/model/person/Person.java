package co.edu.umanizales.cajero_automatico.model.person;

import lombok.Data;

import java.time.LocalDate;

/**
 * CLASE BASE: Person
 * Representa una persona genérica en el sistema bancario
 * Demuestra: Encapsulamiento, Abstracción
 */
@Data
public abstract class Person {
    protected String id;
    protected String firstName;
    protected String lastName;
    protected String documentId; // Cédula o documento de identidad
    protected String email;
    protected String phone;
    protected LocalDate birthDate;
    protected String address;
    
    public Person(String id, String firstName, String lastName, String documentId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.documentId = documentId;
    }
    
    /**
     * Método abstracto - cada tipo de persona tiene un rol diferente
     * Demuestra: Polimorfismo y Abstracción
     */
    public abstract String getRole();
    
    /**
     * Obtener nombre completo
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    /**
     * Método abstracto para obtener información específica del tipo de persona
     */
    public abstract String getSpecificInfo();
    
    /**
     * Validar que la persona es mayor de edad
     */
    public boolean isAdult() {
        if (birthDate == null) {
            return true; // Si no hay fecha, asumimos que sí
        }
        return LocalDate.now().getYear() - birthDate.getYear() >= 18;
    }
}
