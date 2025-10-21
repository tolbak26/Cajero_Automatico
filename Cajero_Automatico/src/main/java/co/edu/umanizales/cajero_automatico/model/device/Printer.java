package co.edu.umanizales.cajero_automatico.model.device;

import co.edu.umanizales.cajero_automatico.model.transaction.Transaction;
import lombok.Data;

import java.time.format.DateTimeFormatter;

/**
 * IMPLEMENTACIÓN: Printer (Impresora de comprobantes)
 * Implementa la interfaz Device
 * Demuestra: Implementación de interfaz, Composición (con Transaction)
 */
@Data
public class Printer implements Device {
    private boolean operational;
    private int paperLevel; // Porcentaje de papel disponible
    private int receiptsAsPrinted;
    private static final int LOW_PAPER_THRESHOLD = 20;
    
    public Printer() {
        this.operational = false;
        this.paperLevel = 100;
        this.receiptsAsPrinted = 0;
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
        if (paperLevel < LOW_PAPER_THRESHOLD) {
            return "PAPEL BAJO (" + paperLevel + "%)";
        }
        return "OPERATIVO (" + paperLevel + "% papel)";
    }
    
    @Override
    public boolean isOperational() {
        return operational && paperLevel > 0;
    }
    
    @Override
    public void reset() {
        // Reset no recarga el papel
        this.operational = true;
    }
    
    @Override
    public String getDeviceName() {
        return "Impresora de Comprobantes";
    }
    
    /**
     * Imprimir comprobante de transacción
     * Demuestra: Composición con Transaction
     */
    public String printReceipt(Transaction transaction) {
        if (!operational) {
            throw new IllegalStateException("La impresora no está operativa");
        }
        
        if (paperLevel <= 0) {
            throw new IllegalStateException("No hay papel en la impresora");
        }
        
        String receipt = generateReceipt(transaction);
        
        // Simular uso de papel
        paperLevel = Math.max(0, paperLevel - 1);
        receiptsAsPrinted++;
        
        System.out.println("\n" + receipt);
        
        return receipt;
    }
    
    /**
     * Generar formato de comprobante
     */
    private String generateReceipt(Transaction transaction) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        StringBuilder receipt = new StringBuilder();
        receipt.append("╔════════════════════════════════════╗\n");
        receipt.append("║      COMPROBANTE DE TRANSACCIÓN    ║\n");
        receipt.append("╠════════════════════════════════════╣\n");
        receipt.append(String.format("║ Tipo: %-28s ║\n", transaction.getTransactionType()));
        receipt.append(String.format("║ ID: %-30s ║\n", transaction.getId()));
        receipt.append(String.format("║ Fecha: %-27s ║\n", transaction.getTimestamp().format(formatter)));
        receipt.append("╠════════════════════════════════════╣\n");
        receipt.append(String.format("║ Cuenta: %-26s ║\n", transaction.getAccountNumber()));
        receipt.append(String.format("║ Monto: $%-25.2f ║\n", transaction.getAmount()));
        receipt.append("╠════════════════════════════════════╣\n");
        receipt.append(String.format("║ Estado: %-26s ║\n", transaction.getStatus()));
        receipt.append("╚════════════════════════════════════╝\n");
        
        return receipt.toString();
    }
    
    /**
     * Reponer papel
     */
    public void refillPaper() {
        this.paperLevel = 100;
    }
    
    /**
     * Verificar si necesita reposición de papel
     */
    public boolean needsPaperRefill() {
        return paperLevel < LOW_PAPER_THRESHOLD;
    }
}
