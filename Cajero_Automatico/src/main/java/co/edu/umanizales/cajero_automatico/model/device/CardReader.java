package co.edu.umanizales.cajero_automatico.model.device;

import co.edu.umanizales.cajero_automatico.model.Card;
import lombok.Data;

/**
 * IMPLEMENTACIÓN: CardReader (Lector de tarjetas)
 * Implementa la interfaz Device
 * Demuestra: Implementación de interfaz, Polimorfismo
 */
@Data
public class CardReader implements Device {
    private boolean operational;
    private Card currentCard;
    private int failedReadAttempts;
    private static final int MAX_READ_ATTEMPTS = 3;
    
    public CardReader() {
        this.operational = false;
        this.failedReadAttempts = 0;
    }
    
    /**
     * Implementa el método de Device
     * Demuestra: Implementación de interfaz
     */
    @Override
    public boolean initialize() {
        this.operational = true;
        this.failedReadAttempts = 0;
        return true;
    }
    
    @Override
    public String getStatus() {
        if (!operational) {
            return "FUERA DE SERVICIO";
        }
        if (currentCard != null) {
            return "TARJETA INSERTADA";
        }
        return "ESPERANDO TARJETA";
    }
    
    @Override
    public boolean isOperational() {
        return operational && failedReadAttempts < MAX_READ_ATTEMPTS;
    }
    
    @Override
    public void reset() {
        this.currentCard = null;
        this.failedReadAttempts = 0;
    }
    
    @Override
    public String getDeviceName() {
        return "Lector de Tarjetas";
    }
    
    /**
     * Método específico: Leer tarjeta
     * Demuestra: Funcionalidad específica del dispositivo
     */
    public Card readCard(Card card) {
        if (!operational) {
            throw new IllegalStateException("El lector de tarjetas no está operativo");
        }
        
        if (card == null || card.isBlocked()) {
            failedReadAttempts++;
            if (failedReadAttempts >= MAX_READ_ATTEMPTS) {
                operational = false;
            }
            return null;
        }
        
        this.currentCard = card;
        this.failedReadAttempts = 0;
        return card;
    }
    
    /**
     * Expulsar tarjeta
     */
    public Card ejectCard() {
        Card card = this.currentCard;
        this.currentCard = null;
        return card;
    }
    
    /**
     * Retener tarjeta (cuando está bloqueada)
     */
    public void retainCard() {
        this.currentCard = null;
    }
}
