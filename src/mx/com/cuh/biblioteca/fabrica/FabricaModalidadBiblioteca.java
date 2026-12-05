package mx.com.cuh.biblioteca.fabrica;

import mx.com.cuh.biblioteca.productos.ComprobantePrestamo;
import mx.com.cuh.biblioteca.productos.RecursoBibliografico;

/**
 * Fábrica Abstracta (Abstract Factory):
 * Declara los métodos para crear una familia completa de productos
 * bibliográficos compatibles entre sí.
 */
public interface FabricaModalidadBiblioteca {
    String obtenerNombreModalidad();

    RecursoBibliografico crearRecurso(String isbn, String titulo, String parametroModalidad);

    ComprobantePrestamo crearComprobante(String nombreLector, int diasPrestamo);
}
