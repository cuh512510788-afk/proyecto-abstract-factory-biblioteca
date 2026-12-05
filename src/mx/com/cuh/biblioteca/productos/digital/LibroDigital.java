package mx.com.cuh.biblioteca.productos.digital;

import java.util.UUID;
import mx.com.cuh.biblioteca.productos.RecursoBibliografico;

/**
 * Producto Concreto A2 (Familia Digital): libro electrónico con licencia DRM temporal.
 */
public class LibroDigital implements RecursoBibliografico {
    private final String isbn;
    private final String titulo;
    private final String formatoArchivo;
    private final String tokenDrm;

    public LibroDigital(String isbn, String titulo, String formatoArchivo) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.formatoArchivo = formatoArchivo;
        this.tokenDrm = "DRM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    @Override
    public String obtenerIsbn() {
        return isbn;
    }

    @Override
    public String obtenerTitulo() {
        return titulo;
    }

    @Override
    public String obtenerModalidad() {
        return "DIGITAL";
    }

    @Override
    public String prepararAcceso() {
        return "Licencia electrónica (" + formatoArchivo + ") habilitada con token [" + tokenDrm + "] en portal web.";
    }
}
