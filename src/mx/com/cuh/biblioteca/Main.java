package mx.com.cuh.biblioteca;

import mx.com.cuh.biblioteca.cliente.GestorPrestamoBiblioteca;
import mx.com.cuh.biblioteca.fabrica.FabricaBibliotecaDigital;
import mx.com.cuh.biblioteca.fabrica.FabricaBibliotecaFisica;
import mx.com.cuh.biblioteca.fabrica.FabricaModalidadBiblioteca;

/**
 * Punto de entrada de la demostración:
 * Ejecuta el mismo cliente con dos familias completas (Física y Digital),
 * demostrando intercambiabilidad y compatibilidad garantizada entre productos.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" DEMOSTRACIÓN DE ABSTRACT FACTORY: MODALIDADES DE PRÉSTAMO EN BIBLIOTECA");
        System.out.println("=========================================================================\n");

        // Variante 1: Familia de Biblioteca Física
        FabricaModalidadBiblioteca fabricaFisica = new FabricaBibliotecaFisica();
        GestorPrestamoBiblioteca gestorFisico = new GestorPrestamoBiblioteca(fabricaFisica);

        gestorFisico.procesarPrestamo(
                "978-0307474728",
                "Cien años de soledad",
                "Pasillo B - Estante 4",
                "María Fernanda López",
                7
        );

        System.out.println("-------------------------------------------------------------------------\n");

        // Variante 2: Familia de Biblioteca Digital (mismo código cliente, distinta familia)
        FabricaModalidadBiblioteca fabricaDigital = new FabricaBibliotecaDigital();
        GestorPrestamoBiblioteca gestorDigital = new GestorPrestamoBiblioteca(fabricaDigital);

        gestorDigital.procesarPrestamo(
                "978-0134494166",
                "Arquitectura Limpia",
                "EPUB + PDF Cifrado",
                "Carlos Eduardo Mendoza",
                14
        );
    }
}
