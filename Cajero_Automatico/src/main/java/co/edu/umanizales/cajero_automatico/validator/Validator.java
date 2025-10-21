package co.edu.umanizales.cajero_automatico.validator;

/**
 * INTERFAZ BASE: Validator
 * Representa un validador genérico
 * Demuestra: Abstracción mediante interfaz, Polimorfismo
 */
public interface Validator<T> {
    /**
     * Validar un objeto
     * @param object Objeto a validar
     * @return true si es válido
     */
    boolean validate(T object);
    
    /**
     * Obtener mensaje de error de la última validación
     */
    String getErrorMessage();
    
    /**
     * Resetear el validador
     */
    void reset();
}
