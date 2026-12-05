package mx.com.cuh.biblioteca.productos;

/**
 * Producto Abstracto B: representa el comprobante o justificante de préstamo
 * que debe ser compatible con la modalidad del RecursoBibliografico.
 */
public interface ComprobantePrestamo {
    String obtenerFolio();

    String obtenerModalidad();

    void emitirPara(RecursoBibliografico recurso);
}
