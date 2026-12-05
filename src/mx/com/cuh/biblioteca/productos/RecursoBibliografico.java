package mx.com.cuh.biblioteca.productos;

/**
 * Producto Abstracto A: representa cualquier recurso bibliográfico
 * susceptible de préstamo dentro de una modalidad específica.
 */
public interface RecursoBibliografico {
    String obtenerIsbn();

    String obtenerTitulo();

    String obtenerModalidad();

    String prepararAcceso();
}
