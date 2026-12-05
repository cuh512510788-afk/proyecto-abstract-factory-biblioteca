package mx.com.cuh.biblioteca.productos.digital;

import java.time.LocalDate;
import java.util.UUID;
import mx.com.cuh.biblioteca.productos.ComprobantePrestamo;
import mx.com.cuh.biblioteca.productos.RecursoBibliografico;

/**
 * Producto Concreto B2 (Familia Digital): comprobante electrónico compatible con LibroDigital.
 */
public class ComprobanteElectronicoCorreo implements ComprobantePrestamo {
    private final String folio;
    private final String nombreLector;
    private final int diasPrestamo;

    public ComprobanteElectronicoCorreo(String nombreLector, int diasPrestamo) {
        this.folio = "DIG-WEB-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        this.nombreLector = nombreLector;
        this.diasPrestamo = diasPrestamo;
    }

    @Override
    public String obtenerFolio() {
        return folio;
    }

    @Override
    public String obtenerModalidad() {
        return "DIGITAL";
    }

    @Override
    public void emitirPara(RecursoBibliografico recurso) {
        if (!obtenerModalidad().equals(recurso.obtenerModalidad())) {
            throw new IllegalStateException("Incompatibilidad de familia: un comprobante digital no puede emitirse para un recurso "
                    + recurso.obtenerModalidad());
        }
        LocalDate fechaExpiracion = LocalDate.now().plusDays(diasPrestamo);
        System.out.println("   [Comprobante Electrónico - " + folio + "]");
        System.out.println("   * Lector: " + nombreLector + " | Recurso: \"" + recurso.obtenerTitulo() + "\" (ISBN: " + recurso.obtenerIsbn() + ")");
        System.out.println("   * Modalidad compatible: " + obtenerModalidad() + " | Revocación automática de licencia: " + fechaExpiracion);
    }
}
