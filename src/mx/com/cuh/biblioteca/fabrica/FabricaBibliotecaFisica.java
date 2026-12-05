package mx.com.cuh.biblioteca.fabrica;

import mx.com.cuh.biblioteca.productos.ComprobantePrestamo;
import mx.com.cuh.biblioteca.productos.RecursoBibliografico;
import mx.com.cuh.biblioteca.productos.fisico.ComprobanteImpresoTicket;
import mx.com.cuh.biblioteca.productos.fisico.LibroFisico;

/**
 * Fábrica Concreta 1 (Familia Física):
 * Garantiza que el recurso y el comprobante creados pertenezcan a la modalidad presencial.
 */
public class FabricaBibliotecaFisica implements FabricaModalidadBiblioteca {
    @Override
    public String obtenerNombreModalidad() {
        return "Biblioteca Física (Préstamo Presencial)";
    }

    @Override
    public RecursoBibliografico crearRecurso(String isbn, String titulo, String ubicacionEstanteria) {
        return new LibroFisico(isbn, titulo, ubicacionEstanteria);
    }

    @Override
    public ComprobantePrestamo crearComprobante(String nombreLector, int diasPrestamo) {
        return new ComprobanteImpresoTicket(nombreLector, diasPrestamo);
    }
}
