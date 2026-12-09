package Biblioteca;

import java.util.Scanner;

// Clase Main: punto de entrada y control general del programa.
// Se encarga de mostrar el menú, leer la opción y llamar a los métodos correctos.
public class Main {

    // Punto de entrada del programa.
    public static void main(String[] args) {
        // Se crea un solo Scanner y se comparte con la Biblioteca.
        Scanner scanner = new Scanner(System.in);

        // Se crean los objetos principales del sistema.
        Biblioteca biblioteca = new Biblioteca(scanner);
        Reporte reporte = new Reporte(biblioteca);

        int opcion;

        System.out.println("Bienvenido a la Biblioteca");

        // Bucle do-while: el menú se repite hasta que el usuario elija salir (8).
        do {
            mostrarMenu();
            opcion = leerEntero(scanner, "Seleccione una opción: ");

            // switch: ejecuta una acción distinta según la opción elegida.
            switch (opcion) {
                case 1:
                    biblioteca.registrarLibro();
                    break;
                case 2:
                    biblioteca.registrarUsuario();
                    break;
                case 3:
                    biblioteca.realizarPrestamo();
                    break;
                case 4:
                    biblioteca.devolverLibro();
                    break;
                case 5:
                    biblioteca.mostrarLibrosDisponibles();
                    break;
                case 6:
                    biblioteca.mostrarUsuarios();
                    break;
                case 7:
                    reporte.mostrarResumen();
                    break;
                case 8:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    // default: se ejecuta si la opción no coincide con ninguna (como un else).
                    System.out.println("Opción no válida. Intente de nuevo.");
                    break;
            }

            System.out.println(); // línea en blanco para separar una acción de otra

        } while (opcion != 8);

        scanner.close();
    }

    // Método que muestra el menú de opciones.
    private static void mostrarMenu() {
        System.out.println("===== BIBLIOTECA =====");
        System.out.println("1. Registrar libro");
        System.out.println("2. Registrar usuario");
        System.out.println("3. Realizar préstamo");
        System.out.println("4. Devolver libro");
        System.out.println("5. Mostrar libros disponibles");
        System.out.println("6. Mostrar usuarios registrados");
        System.out.println("7. Mostrar reporte");
        System.out.println("8. Salir");
    }

    // Método que lee un número entero con validación.
    // Recibe el Scanner y el mensaje como parámetros, y devuelve el número leído.
    private static int leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);

        // Bucle while: repite mientras el usuario no escriba un entero.
        while (!scanner.hasNextInt()) {
            System.out.print("Entrada no válida. " + mensaje);
            scanner.next(); // descarta la entrada incorrecta
        }

        int valor = scanner.nextInt();
        scanner.nextLine(); // consume el salto de línea que queda pendiente
        return valor; // valor de retorno
    }
}
