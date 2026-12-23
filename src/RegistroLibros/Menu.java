package RegistroLibros;

import java.util.Scanner;

public class Menu {
    private Scanner entrada = new Scanner(System.in);
    private Catalogo catalogo = new Catalogo();

    public void ejecutar() {
        String opcion;
        do {
            System.out.println("\n1. Registrar libro");
            System.out.println("2. Buscar por código");
            System.out.println("3. Listar libros");
            System.out.println("0. Salir");
            opcion = leerTexto("Opción: ");

            switch (opcion) {
                case "1":
                    registrarLibro();
                    break;
                case "2":
                    buscarLibro();
                    break;
                case "3":
                    listarLibros();
                    break;
                case "0":
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opción inválida. Elige entre 0 y 3.");
            }
        } while (!opcion.equals("0"));
    }

    private void registrarLibro() {
        if (catalogo.estaLleno()) {
            System.out.println("El catálogo está lleno.");
            return;
        }

        String codigo = leerTexto("Código: ");
        String titulo = leerTexto("Título: ");
        Libro libro = new Libro(codigo, titulo);
        if (catalogo.registrar(libro)) {
            System.out.println("Libro registrado.");
        } else {
            System.out.println("Ese código ya está registrado.");
        }
    }

    private void buscarLibro() {
        String codigo = leerTexto("Código a buscar: ");
        Libro libro = catalogo.buscar(codigo);
        if (libro == null) {
            System.out.println("No se encontró el libro.");
        } else {
            mostrarLibro(libro);
        }
    }

    private void listarLibros() {
        if (catalogo.getCantidad() == 0) {
            System.out.println("El catálogo está vacío.");
        }
        for (int i = 0; i < catalogo.getCantidad(); i++) {
            mostrarLibro(catalogo.obtenerLibro(i));
        }
    }

    private void mostrarLibro(Libro libro) {
        System.out.println(libro.getCodigo() + " - " + libro.getTitulo());
    }

    private String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = entrada.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("El campo no puede estar vacío.");
            }
        } while (texto.isEmpty());
        return texto;
    }
}
