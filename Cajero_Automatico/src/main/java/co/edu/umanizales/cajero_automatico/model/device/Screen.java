package co.edu.umanizales.cajero_automatico.model.device;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * IMPLEMENTACIÓN: Screen (Pantalla del cajero)
 * Implementa la interfaz Device
 * Demuestra: Implementación de interfaz, Polimorfismo
 */
@Data
public class Screen implements Device {
    private boolean operational;
    private String currentMessage;
    private List<String> messageHistory;
    private boolean touchEnabled;
    
    public Screen() {
        this.operational = false;
        this.currentMessage = "";
        this.messageHistory = new ArrayList<>();
        this.touchEnabled = true;
    }
    
    @Override
    public boolean initialize() {
        this.operational = true;
        displayMessage("Sistema iniciado. Bienvenido.");
        return true;
    }
    
    @Override
    public String getStatus() {
        return operational ? "OPERATIVO" : "FUERA DE SERVICIO";
    }
    
    @Override
    public boolean isOperational() {
        return operational;
    }
    
    @Override
    public void reset() {
        this.currentMessage = "";
        displayMessage("Sistema reiniciado.");
    }
    
    @Override
    public String getDeviceName() {
        return "Pantalla";
    }
    
    /**
     * Mostrar mensaje en pantalla
     */
    public void displayMessage(String message) {
        if (!operational) {
            throw new IllegalStateException("La pantalla no está operativa");
        }
        this.currentMessage = message;
        this.messageHistory.add(message);
        System.out.println("[PANTALLA] " + message);
    }
    
    /**
     * Mostrar menú
     */
    public void displayMenu(List<String> options) {
        if (!operational) {
            throw new IllegalStateException("La pantalla no está operativa");
        }
        
        StringBuilder menu = new StringBuilder("\n=== MENÚ PRINCIPAL ===\n");
        for (int i = 0; i < options.size(); i++) {
            menu.append((i + 1)).append(". ").append(options.get(i)).append("\n");
        }
        displayMessage(menu.toString());
    }
    
    /**
     * Mostrar error
     */
    public void displayError(String errorMessage) {
        displayMessage("ERROR: " + errorMessage);
    }
    
    /**
     * Limpiar pantalla
     */
    public void clear() {
        this.currentMessage = "";
        System.out.println("[PANTALLA] Pantalla limpiada");
    }
}
