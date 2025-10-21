package co.edu.umanizales.cajero_automatico.model.person;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * SUBCLASE: BankEmployee (Empleado del banco)
 * Extiende de Person
 * Demuestra: Herencia, Sobreescritura
 */
@Getter
@Setter
public class BankEmployee extends Person {
    private String employeeId;
    private String position; // Cargo
    private String department;
    private LocalDateTime hireDate;
    private double salary;
    private boolean canReplenishATM; // Permiso para reponer efectivo en cajeros
    private boolean canUnblockCards; // Permiso para desbloquear tarjetas
    
    public BankEmployee(String id, String firstName, String lastName, String documentId, String employeeId) {
        super(id, firstName, lastName, documentId);
        this.employeeId = employeeId;
        this.hireDate = LocalDateTime.now();
        this.canReplenishATM = false;
        this.canUnblockCards = false;
    }
    
    /**
     * Sobreescribe el método abstracto de Person
     * Demuestra: Polimorfismo y Sobreescritura
     */
    @Override
    public String getRole() {
        return "EMPLEADO_BANCO";
    }
    
    /**
     * Información específica del empleado
     * Demuestra: Sobreescritura
     */
    @Override
    public String getSpecificInfo() {
        return String.format("Empleado #%s, Cargo: %s, Departamento: %s", 
            employeeId, position, department);
    }
    
    /**
     * Otorgar permisos de administración de cajeros
     */
    public void grantATMAdminPermissions() {
        this.canReplenishATM = true;
        this.canUnblockCards = true;
    }
    
    /**
     * Verificar si puede realizar operaciones administrativas
     */
    public boolean hasAdminPermissions() {
        return canReplenishATM || canUnblockCards;
    }
    
    /**
     * Obtener años de servicio
     */
    public int getYearsOfService() {
        return LocalDateTime.now().getYear() - hireDate.getYear();
    }
}
