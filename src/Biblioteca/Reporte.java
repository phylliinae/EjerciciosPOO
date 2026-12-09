package Biblioteca;

// Clase Reporte: muestra un resumen de la información del sistema.
// Se encarga únicamente de mostrar datos, separando esa responsabilidad del resto.
public class Reporte {

    // La biblioteca de la que se obtienen los datos.
    private Biblioteca biblioteca;

    // Constructor con parámetro.
    public Reporte(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    // Método que muestra el resumen de la biblioteca.
    public void mostrarResumen() {
        // Contadores locales: se calculan recorriendo los libros.
        int disponibles = 0;
        int prestados = 0;

        // Bucle for: recorre los libros registrados.
        for (int i = 0; i < biblioteca.getContadorLibros(); i++) {
            // if/else: clasifica cada libro según su estado.
            if (biblioteca.getLibros()[i].isDisponible()) {
                disponibles++; // contador
            } else {
                prestados++;   // contador
            }
        }

        System.out.println("----- REPORTE DE LA BIBLIOTECA -----");
        System.out.println("Cantidad de libros registrados: " + biblioteca.getContadorLibros());
        System.out.println("Cantidad de usuarios registrados: " + biblioteca.getContadorUsuarios());
        System.out.println("Cantidad de préstamos realizados: " + biblioteca.getContadorPrestamos());
        System.out.println("Cantidad de libros disponibles: " + disponibles);
        System.out.println("Cantidad de libros prestados: " + prestados);

        // Acumulador: total de días de todos los préstamos.
        System.out.println("Total de días de préstamo: " + biblioteca.getTotalDiasPrestamo());

        // Operación matemática: promedio de días por préstamo (división de enteros).
        if (biblioteca.getContadorPrestamos() > 0) {
            int promedioDias = biblioteca.getTotalDiasPrestamo() / biblioteca.getContadorPrestamos();
            System.out.println("Promedio de días por préstamo: " + promedioDias);
        }
    }
}
