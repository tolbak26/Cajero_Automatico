package co.edu.umanizales.cajero_automatico.model.device;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * IMPLEMENTACIÓN: CashDispenser (Dispensador de efectivo)
 * Implementa la interfaz Device
 * Demuestra: Implementación de interfaz, Composición (billetes)
 */
@Data
public class CashDispenser implements Device {
    private boolean operational;
    private Map<Integer, Integer> billInventory; // Denominación -> Cantidad
    private double totalCash;
    private static final double LOW_CASH_THRESHOLD = 500000.0;
    
    public CashDispenser() {
        this.operational = false;
        this.billInventory = new HashMap<>();
        initializeInventory();
    }
    
    private void initializeInventory() {
        // Inicializar con billetes colombianos comunes
        billInventory.put(100000, 50);  // 50 billetes de $100,000
        billInventory.put(50000, 100);  // 100 billetes de $50,000
        billInventory.put(20000, 150);  // 150 billetes de $20,000
        billInventory.put(10000, 200);  // 200 billetes de $10,000
        calculateTotalCash();
    }
    
    @Override
    public boolean initialize() {
        this.operational = true;
        return true;
    }
    
    @Override
    public String getStatus() {
        if (!operational) {
            return "FUERA DE SERVICIO";
        }
        if (totalCash < LOW_CASH_THRESHOLD) {
            return "EFECTIVO BAJO";
        }
        return "OPERATIVO - $" + String.format("%.0f", totalCash);
    }
    
    @Override
    public boolean isOperational() {
        return operational && totalCash > 0;
    }
    
    @Override
    public void reset() {
        // No resetea el inventario, solo el estado operacional
        this.operational = true;
    }
    
    @Override
    public String getDeviceName() {
        return "Dispensador de Efectivo";
    }
    
    /**
     * Dispensar efectivo
     * Demuestra: Lógica de negocio específica del dispositivo
     */
    public boolean dispenseCash(double amount) {
        if (!operational) {
            throw new IllegalStateException("El dispensador no está operativo");
        }
        
        if (amount > totalCash) {
            throw new IllegalArgumentException("No hay suficiente efectivo en el cajero");
        }
        
        if (amount % 10000 != 0) {
            throw new IllegalArgumentException("El monto debe ser múltiplo de $10,000");
        }
        
        // Algoritmo simple de dispensación (de mayor a menor denominación)
        Map<Integer, Integer> billsToDispense = calculateBillsToDispense(amount);
        
        if (billsToDispense == null) {
            throw new IllegalArgumentException("No se puede dispensar el monto exacto con los billetes disponibles");
        }
        
        // Actualizar inventario
        for (Map.Entry<Integer, Integer> entry : billsToDispense.entrySet()) {
            int denomination = entry.getKey();
            int count = entry.getValue();
            billInventory.put(denomination, billInventory.get(denomination) - count);
        }
        
        calculateTotalCash();
        return true;
    }
    
    /**
     * Calcular billetes a dispensar
     */
    private Map<Integer, Integer> calculateBillsToDispense(double amount) {
        Map<Integer, Integer> result = new HashMap<>();
        double remaining = amount;
        
        // Ordenar denominaciones de mayor a menor
        int[] denominations = {100000, 50000, 20000, 10000};
        
        for (int denomination : denominations) {
            if (remaining >= denomination && billInventory.get(denomination) > 0) {
                int billsNeeded = (int) (remaining / denomination);
                int billsAvailable = billInventory.get(denomination);
                int billsToUse = Math.min(billsNeeded, billsAvailable);
                
                if (billsToUse > 0) {
                    result.put(denomination, billsToUse);
                    remaining -= billsToUse * denomination;
                }
            }
        }
        
        // Verificar si se dispensó el monto completo
        return remaining == 0 ? result : null;
    }
    
    /**
     * Reponer efectivo (operación administrativa)
     */
    public void replenish(int denomination, int quantity) {
        if (!billInventory.containsKey(denomination)) {
            throw new IllegalArgumentException("Denominación no válida: $" + denomination);
        }
        
        billInventory.put(denomination, billInventory.get(denomination) + quantity);
        calculateTotalCash();
    }
    
    /**
     * Calcular total de efectivo disponible
     */
    private void calculateTotalCash() {
        totalCash = billInventory.entrySet().stream()
            .mapToDouble(e -> e.getKey() * e.getValue())
            .sum();
    }
    
    /**
     * Verificar si necesita reposición
     */
    public boolean needsReplenishment() {
        return totalCash < LOW_CASH_THRESHOLD;
    }
}
