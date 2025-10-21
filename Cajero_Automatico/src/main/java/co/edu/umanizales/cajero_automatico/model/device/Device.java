package co.edu.umanizales.cajero_automatico.model.device;

/**
 * INTERFAZ BASE: Device
 * Representa un dispositivo físico del cajero automático
 * Demuestra: Abstracción, Polimorfismo (mediante interfaz)
 */
public interface Device {
    /**
     * Inicializar el dispositivo
     */
    boolean initialize();
    
    /**
     * Obtener estado del dispositivo
     */
    String getStatus();
    
    /**
     * Verificar si el dispositivo está operativo
     */
    boolean isOperational();
    
    /**
     * Reiniciar el dispositivo
     */
    void reset();
    
    /**
     * Obtener nombre del dispositivo
     */
    String getDeviceName();
}
