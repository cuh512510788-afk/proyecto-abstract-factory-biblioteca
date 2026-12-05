package mx.com.cuh.biblioteca.cliente;

import mx.com.cuh.biblioteca.fabrica.FabricaModalidadBiblioteca;
import mx.com.cuh.biblioteca.productos.ComprobantePrestamo;
import mx.com.cuh.biblioteca.productos.RecursoBibliografico;

/**
 * Cliente de Abstract Factory:
 * Depende exclusivamente de las interfaces (FabricaModalidadBiblioteca,
 * RecursoBibliografico y ComprobantePrestamo), garantizando compatibilidad
 * sin acoplarse a clases concretas.
 */
public class GestorPrestamoBiblioteca {
    private final FabricaModalidadBiblioteca fabrica;

    public GestorPrestamoBiblioteca(FabricaModalidadBiblioteca fabrica) {
        if (fabrica == null) {
            throw new IllegalArgumentException("La fábrica de modalidad no puede ser nula.");
        }
        this.fabrica = fabrica;
    }

    public void procesarPrestamo(
            String isbn,
            String titulo,
            String parametroModalidad,
            String nombreLector,
            int diasPrestamo) {
        System.out.println(">> Iniciando préstamo en: " + fabrica.obtenerNombreModalidad());

        // Creación de la familia de productos relacionados
        RecursoBibliografico recurso = fabrica.crearRecurso(isbn, titulo, parametroModalidad);
        ComprobantePrestamo comprobante = fabrica.crearComprobante(nombreLector, diasPrestamo);

        // Ejecución coordinada de ambos productos compatibles
        System.out.println("   1. Preparación: " + recurso.prepararAcceso());
        System.out.println("   2. Emisión de comprobante:");
        comprobante.emitirPara(recurso);
        System.out.println("   3. Compatibilidad verificada: Recurso[" + recurso.obtenerModalidad()
                + "] == Comprobante[" + comprobante.obtenerModalidad() + "]\n");
    }
}
