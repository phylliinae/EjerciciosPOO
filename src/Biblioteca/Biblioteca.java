package Biblioteca;

import java.util.Scanner;

// Clase Biblioteca: administra los libros, usuarios y préstamos del sistema.
// Guarda los elementos en arreglos y contiene las operaciones principales.
public class Biblioteca {

    // Arreglos: guardan los elementos registrados en el sistema.
    private Libro[] libros = new Libro[50];
    private Usuario[] usuarios = new Usuario[50];
    private Prestamo[] prestamos = new Prestamo[100];

    // Contadores: cuántos elementos de cada tipo se han registrado.
    private int contadorLibros = 0;
    private int contadorUsuarios = 0;
    private int contadorPrestamos = 0;

    // Acumulador: suma los días de todos los préstamos realizados.
    private int totalDiasPrestamo = 0;

    // Scanner: se recibe desde Main y se usa para leer datos del teclado.
    private Scanner scanner;

    // Constructor con parámetro: recibe el Scanner compartido desde Main.
    public Biblioteca(Scanner scanner) {
        this.scanner = scanner;
    }

    // Getters (métodos con valor de retorno) que usa la clase Reporte.
    public int getContadorLibros() {
        return contadorLibros;
    }

    public int getContadorUsuarios() {
        return contadorUsuarios;
    }

    public int getContadorPrestamos() {
        return contadorPrestamos;
    }

    public int getTotalDiasPrestamo() {
        return totalDiasPrestamo;
    }

    public Libro[] getLibros() {
        return libros;
    }

    // Método que registra un nuevo libro.
    public void registrarLibro() {
        // if/else: valida que el arreglo de libros no esté lleno.
        if (contadorLibros >= libros.length) {
            System.out.println("No se pueden registrar más libros.");
            return;
        }

        int codigo = leerEntero("Ingrese código del libro: ");

        // if/else: valida que el código no esté repetido.
        if (buscarLibro(codigo) != null) {
            System.out.println("Ya existe un libro con ese código.");
            return;
        }

        String titulo = leerString("Ingrese título: ");
        String autor = leerString("Ingrese autor: ");
        int anio = leerEntero("Ingrese año de publicación: ");

        // if/else: valida que el año sea mayor que cero.
        if (anio <= 0) {
            System.out.println("El año debe ser mayor que cero.");
            return;
        }

        // Se crea un objeto Libro y se guarda en el arreglo.
        Libro nuevoLibro = new Libro(codigo, titulo, autor, anio);
        libros[contadorLibros] = nuevoLibro;

        // Contador: se incrementa al registrar un libro.
        contadorLibros++;

        System.out.println("Libro registrado correctamente.");
    }

    // Método que registra un nuevo usuario.
    public void registrarUsuario() {
        // if/else: valida que el arreglo de usuarios no esté lleno.
        if (contadorUsuarios >= usuarios.length) {
            System.out.println("No se pueden registrar más usuarios.");
            return;
        }

        int codigo = leerEntero("Ingrese código del usuario: ");

        // if/else: valida que el código no esté repetido.
        if (buscarUsuario(codigo) != null) {
            System.out.println("Ya existe un usuario con ese código.");
            return;
        }

        String nombre = leerString("Ingrese nombre: ");
        int edad = leerEntero("Ingrese edad: ");

        // if/else: valida que la edad sea mayor que cero.
        if (edad <= 0) {
            System.out.println("La edad debe ser mayor que cero.");
            return;
        }

        // Se crea un objeto Usuario y se guarda en el arreglo.
        Usuario nuevoUsuario = new Usuario(codigo, nombre, edad);
        usuarios[contadorUsuarios] = nuevoUsuario;

        // Contador: se incrementa al registrar un usuario.
        contadorUsuarios++;

        System.out.println("Usuario registrado correctamente.");
    }

    // Método que realiza un préstamo.
    public void realizarPrestamo() {
        // if/else: valida que exista al menos un usuario.
        if (contadorUsuarios == 0) {
            System.out.println("No hay usuarios registrados.");
            return;
        }

        // if/else: valida que exista al menos un libro.
        if (contadorLibros == 0) {
            System.out.println("No hay libros registrados.");
            return;
        }

        // if/else: valida que no se alcance el máximo de préstamos.
        if (contadorPrestamos >= prestamos.length) {
            System.out.println("Se alcanzó el máximo de préstamos.");
            return;
        }

        int codigoUsuario = leerEntero("Ingrese código del usuario: ");
        Usuario usuario = buscarUsuario(codigoUsuario);

        // if/else: valida que el usuario exista.
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        int codigoLibro = leerEntero("Ingrese código del libro: ");
        Libro libro = buscarLibro(codigoLibro);

        // if/else: valida que el libro exista.
        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }

        // if/else: valida que el libro esté disponible.
        if (!libro.isDisponible()) {
            System.out.println("El libro ya está prestado.");
            return;
        }

        int dias = leerEntero("Ingrese días del préstamo: ");

        // if/else: valida que los días sean mayores que cero.
        if (dias <= 0) {
            System.out.println("Los días deben ser mayores que cero.");
            return;
        }

        // Se crea un objeto Prestamo y se guarda en el arreglo.
        Prestamo nuevoPrestamo = new Prestamo(libro, usuario, dias);
        prestamos[contadorPrestamos] = nuevoPrestamo;

        // Contador: se incrementa al registrar un préstamo.
        contadorPrestamos++;

        // Se actualiza el estado del libro y del usuario.
        libro.marcarPrestado();
        usuario.incrementarPrestamos(); // contador dentro de Usuario

        // Acumulador: se suman los días de este préstamo al total.
        totalDiasPrestamo = totalDiasPrestamo + nuevoPrestamo.getDias();

        System.out.println("Préstamo realizado correctamente.");
    }

    // Método que devuelve un libro (finaliza un préstamo).
    public void devolverLibro() {
        // if/else: valida que exista al menos un préstamo.
        if (contadorPrestamos == 0) {
            System.out.println("No hay préstamos registrados.");
            return;
        }

        int codigoLibro = leerEntero("Ingrese código del libro a devolver: ");
        Libro libro = buscarLibro(codigoLibro);

        // if/else: valida que el libro exista.
        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }

        Prestamo prestamo = buscarPrestamoActivo(codigoLibro);

        // if/else: valida que el libro esté prestado actualmente.
        if (prestamo == null) {
            System.out.println("Ese libro no está prestado actualmente.");
            return;
        }

        // Se finaliza el préstamo y el libro vuelve a estar disponible.
        prestamo.finalizar();
        libro.marcarDisponible();

        // Contador: el usuario devuelve un libro, así que su cantidad disminuye.
        Usuario usuario = prestamo.getUsuario();
        usuario.decrementarPrestamos();

        System.out.println("Libro devuelto correctamente.");
    }

    // Método que muestra los libros que están disponibles.
    public void mostrarLibrosDisponibles() {
        // if/else: valida que exista al menos un libro.
        if (contadorLibros == 0) {
            System.out.println("No hay libros registrados.");
            return;
        }

        System.out.println("----- Libros disponibles -----");

        // Bucle for: recorre el arreglo de libros.
        for (int i = 0; i < contadorLibros; i++) {
            // if: solo muestra los libros que están disponibles.
            if (libros[i].isDisponible()) {
                libros[i].mostrarInformacion();
            }
        }
    }

    // Método que muestra todos los usuarios registrados.
    public void mostrarUsuarios() {
        // if/else: valida que exista al menos un usuario.
        if (contadorUsuarios == 0) {
            System.out.println("No hay usuarios registrados.");
            return;
        }

        System.out.println("----- Usuarios registrados -----");

        // Bucle for: recorre el arreglo de usuarios.
        for (int i = 0; i < contadorUsuarios; i++) {
            usuarios[i].mostrarInformacion();
        }
    }

    // Método que busca un libro por su código.
    // Devuelve el libro si lo encuentra, o null si no existe.
    public Libro buscarLibro(int codigo) {
        // Bucle for: recorre el arreglo buscando el código.
        for (int i = 0; i < contadorLibros; i++) {
            if (libros[i].getCodigo() == codigo) {
                return libros[i]; // valor de retorno: libro encontrado
            }
        }
        return null; // valor de retorno: no se encontró
    }

    // Método que busca un usuario por su código.
    public Usuario buscarUsuario(int codigo) {
        // Bucle for: recorre el arreglo buscando el código.
        for (int i = 0; i < contadorUsuarios; i++) {
            if (usuarios[i].getCodigo() == codigo) {
                return usuarios[i]; // valor de retorno: usuario encontrado
            }
        }
        return null; // valor de retorno: no se encontró
    }

    // Método que busca el préstamo activo de un libro.
    public Prestamo buscarPrestamoActivo(int codigoLibro) {
        // Bucle for: recorre el arreglo de préstamos.
        for (int i = 0; i < contadorPrestamos; i++) {
            // if: el préstamo debe estar activo y corresponder al libro buscado.
            if (prestamos[i].isActivo() && prestamos[i].getLibro().getCodigo() == codigoLibro) {
                return prestamos[i]; // valor de retorno: préstamo encontrado
            }
        }
        return null; // valor de retorno: no se encontró
    }

    // Método que lee un número entero con validación.
    // Recibe un mensaje como parámetro y devuelve el número leído.
    private int leerEntero(String mensaje) {
        System.out.print(mensaje);

        // Bucle while: repite mientras el usuario no escriba un entero.
        while (!scanner.hasNextInt()) {
            System.out.print("Entrada no válida. " + mensaje);
            scanner.next(); // descarta la entrada incorrecta
        }

        int valor = scanner.nextInt();
        scanner.nextLine(); // consume el salto de línea
        return valor; // valor de retorno
    }

    // Método que lee una línea de texto.
    private String leerString(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine(); // valor de retorno
    }
}
