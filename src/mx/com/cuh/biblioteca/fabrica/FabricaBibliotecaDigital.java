package mx.com.cuh.biblioteca.fabrica;

import mx.com.cuh.biblioteca.productos.ComprobantePrestamo;
import mx.com.cuh.biblioteca.productos.RecursoBibliografico;
import mx.com.cuh.biblioteca.productos.digital.ComprobanteElectronicoCorreo;
import mx.com.cuh.biblioteca.productos.digital.LibroDigital;

/**
 * Fábrica Concreta 2 (Familia Digital):
 * Garantiza que el recurso y el comprobante creados pertenezcan a la modalidad electrónica.
 */
public class FabricaBibliotecaDigital implements FabricaModalidadBiblioteca {
    @Override
    public String obtenerNombreModalidad() {
        return "Biblioteca Digital (Préstamo en Línea)";
    }

    @Override
    public RecursoBibliografico crearRecurso(String isbn, String titulo, String formatoArchivo) {
        return new LibroDigital(isbn, titulo, formatoArchivo);
    }

    @Override
    public ComprobantePrestamo crearComprobante(String nombreLector, int diasPrestamo) {
        return new ComprobanteElectronicoCorreo(nombreLector, diasPrestamo);
    }
}
