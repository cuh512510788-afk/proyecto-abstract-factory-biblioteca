package mx.com.cuh.biblioteca.productos.fisico;

import mx.com.cuh.biblioteca.productos.RecursoBibliografico;

/**
 * Producto Concreto A1 (Familia Física): ejemplar impreso en estantería.
 */
public class LibroFisico implements RecursoBibliografico {
    private final String isbn;
    private final String titulo;
    private final String ubicacionEstanteria;

    public LibroFisico(String isbn, String titulo, String ubicacionEstanteria) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.ubicacionEstanteria = ubicacionEstanteria;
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
        return "FISICA";
    }

    @Override
    public String prepararAcceso() {
        return "Ejemplar impreso localizado en [" + ubicacionEstanteria + "], sellado y listo para entrega en mostrador.";
    }
}
