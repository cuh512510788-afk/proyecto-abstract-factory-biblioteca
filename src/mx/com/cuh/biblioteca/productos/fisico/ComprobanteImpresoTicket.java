package mx.com.cuh.biblioteca.productos.fisico;

import java.time.LocalDate;
import java.util.UUID;
import mx.com.cuh.biblioteca.productos.ComprobantePrestamo;
import mx.com.cuh.biblioteca.productos.RecursoBibliografico;

/**
 * Producto Concreto B1 (Familia Física): ticket físico impreso compatible con LibroFisico.
 */
public class ComprobanteImpresoTicket implements ComprobantePrestamo {
    private final String folio;
    private final String nombreLector;
    private final int diasPrestamo;

    public ComprobanteImpresoTicket(String nombreLector, int diasPrestamo) {
        this.folio = "TKT-FIS-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        this.nombreLector = nombreLector;
        this.diasPrestamo = diasPrestamo;
    }

    @Override
    public String obtenerFolio() {
        return folio;
    }

    @Override
    public String obtenerModalidad() {
        return "FISICA";
    }

    @Override
    public void emitirPara(RecursoBibliografico recurso) {
        if (!obtenerModalidad().equals(recurso.obtenerModalidad())) {
            throw new IllegalStateException("Incompatibilidad de familia: un ticket físico no puede emitirse para un recurso "
                    + recurso.obtenerModalidad());
        }
        LocalDate fechaDevolucion = LocalDate.now().plusDays(diasPrestamo);
        System.out.println("   [Ticket Impreso - " + folio + "]");
        System.out.println("   * Lector: " + nombreLector + " | Libro: \"" + recurso.obtenerTitulo() + "\" (ISBN: " + recurso.obtenerIsbn() + ")");
        System.out.println("   * Modalidad compatible: " + obtenerModalidad() + " | Devolución en mostrador: " + fechaDevolucion);
    }
}
