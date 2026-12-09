package RecomendacionAudiovisual;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private Scanner entrada = new Scanner(System.in);
    private Plataforma plataforma = new Plataforma(DatosIniciales.crearCatalogo());
    private Recomendador recomendador = new Recomendador();

    public static void main(String[] args) {
        Main programa = new Main();
        programa.ejecutar();
        programa.entrada.close();
    }
    private void ejecutar() {
        String opcion;
        do {
            System.out.println("\n=== Recomendación audiovisual ===");
            System.out.println("1. Mostrar catálogo de contenidos");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Configurar preferencias");
            System.out.println("4. Generar recomendaciones");
            System.out.println("5. Marcar contenido como visto");
            System.out.println("6. Mostrar historial de visualización");
            System.out.println("7. Mostrar estadísticas del usuario");
            System.out.println("0. Salir");
            opcion = leerTexto("Opción: ");
            switch (opcion) {
                case "1": mostrarCatalogo(); break;
                case "2": registrarUsuario(); break;
                case "3": configurarPreferencias(); break;
                case "4": generarRecomendaciones(); break;
                case "5": marcarComoVisto(); break;
                case "6": mostrarHistorial(); break;
                case "7": mostrarEstadisticas(); break;
                case "0": System.out.println("Fin del programa."); break;
                default: System.out.println("Opción inválida.");
            }
        } while (!opcion.equals("0"));
    }
    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }
    private int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            if (entrada.hasNextInt()) {
                int numero = entrada.nextInt();
                entrada.nextLine();
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.println("Ingresa un entero entre " + minimo + " y " + maximo + ".");
            } else {
                entrada.nextLine();
                System.out.println("Debes ingresar un número entero.");
            }
        }
    }
    private double leerValoracion() {
        while (true) {
            System.out.print("Valoración mínima (1 a 5, usa el separador decimal de tu sistema): ");
            if (entrada.hasNextDouble()) {
                double valoracion = entrada.nextDouble();
                entrada.nextLine();
                if (valoracion >= 1 && valoracion <= 5) {
                    return valoracion;
                }
                System.out.println("La valoración debe estar entre 1 y 5.");
            } else {
                entrada.nextLine();
                System.out.println("Debes ingresar un número válido.");
            }
        }
    }
    private Usuario seleccionarUsuario() {
        Usuario usuario = plataforma.buscarUsuario(leerTexto("Identificador del usuario: "));
        if (usuario == null) {
            System.out.println("Usuario inexistente.");
        }
        return usuario;
    }
    private void mostrarCatalogo() {
        ArrayList<ContenidoAudiovisual> contenidos = plataforma.getCatalogo().listarContenidos();
        if (contenidos.isEmpty()) {
            System.out.println("El catálogo está vacío.");
        }
        for (ContenidoAudiovisual contenido : contenidos) {
            System.out.println(contenido.obtenerInformacion());
        }
    }
    private void registrarUsuario() {
        String identificador = leerTexto("Identificador: ");
        String nombre = leerTexto("Nombre: ");
        int edad = leerEntero("Edad (0 a 120): ", 0, 120);
        if (plataforma.registrarUsuario(identificador, nombre, edad)) {
            System.out.println("Usuario registrado.");
        } else {
            System.out.println("Revisa los datos: no deben estar vacíos ni repetir el identificador.");
        }
    }
    private String seleccionarOpcion(ArrayList<String> opciones, String mensaje) {
        for (int i = 0; i < opciones.size(); i++) {
            System.out.println((i + 1) + ". " + opciones.get(i));
        }
        int opcion = leerEntero(mensaje, 1, opciones.size());
        return opciones.get(opcion - 1);
    }
    private void configurarPreferencias() {
        Usuario usuario = seleccionarUsuario();
        if (usuario == null) {
            return;
        }
        ArrayList<String> generos = plataforma.getCatalogo().listarGeneros();
        if (generos.isEmpty()) {
            System.out.println("El catálogo está vacío; no hay géneros disponibles.");
            return;
        }
        String genero = seleccionarOpcion(generos, "Género favorito: ");
        String tipo = seleccionarOpcion(plataforma.getCatalogo().listarTipos(), "Tipo favorito: ");
        int tiempo = leerEntero("Tiempo disponible en minutos: ", 1, Integer.MAX_VALUE);
        double valoracion = leerValoracion();
        if (plataforma.configurarPreferencias(usuario.getIdentificador(), genero, tipo, tiempo, valoracion)) {
            System.out.println("Preferencias guardadas.");
        } else {
            System.out.println("No se pudieron guardar las preferencias.");
        }
    }
    private void generarRecomendaciones() {
        Usuario usuario = seleccionarUsuario();
        if (usuario == null) {
            return;
        }
        if (!usuario.tienePreferencias()) {
            System.out.println("Primero configura las preferencias del usuario.");
            return;
        }
        System.out.println("1. Estrategia personalizada");
        System.out.println("2. Estrategia basada en el tiempo");
        int opcion = leerEntero("Estrategia: ", 1, 2);
        EstrategiaRecomendacion estrategia;
        if (opcion == 1) {
            estrategia = new EstrategiaPersonalizada();
        } else {
            estrategia = new EstrategiaTiempo();
        }
        ArrayList<Recomendacion> recomendaciones = recomendador.generarRecomendaciones(
                usuario, plataforma.getCatalogo(), estrategia);
        if (recomendaciones.isEmpty()) {
            System.out.println("No hay recomendaciones disponibles.");
        }
        for (Recomendacion recomendacion : recomendaciones) {
            ContenidoAudiovisual contenido = recomendacion.getContenido();
            System.out.println(contenido.getTitulo() + " | " + contenido.getTipo() + " | "
                    + contenido.getGenero() + " | " + contenido.getDuracion() + " min | Valoración: "
                    + contenido.getValoracion() + " | Compatibilidad: " + recomendacion.getPuntaje());
        }
    }
    private void marcarComoVisto() {
        Usuario usuario = seleccionarUsuario();
        if (usuario == null) {
            return;
        }
        ContenidoAudiovisual contenido = plataforma.getCatalogo().buscarContenido(leerTexto("Identificador del contenido: "));
        if (contenido == null) {
            System.out.println("Contenido inexistente.");
            return;
        }
        if (usuario.getEdad() < contenido.getEdadMinima()) {
            System.out.println("El contenido no está permitido para tu edad.");
            return;
        }
        if (usuario.marcarComoVisto(contenido)) {
            System.out.println("Visualización registrada.");
        } else {
            System.out.println("El contenido ya estaba registrado como visto.");
        }
    }
    private void mostrarHistorial() {
        Usuario usuario = seleccionarUsuario();
        if (usuario == null) {
            return;
        }
        if (usuario.listarHistorial().isEmpty()) {
            System.out.println("El historial está vacío.");
        }
        for (RegistroVisualizacion registro : usuario.listarHistorial()) {
            ContenidoAudiovisual contenido = registro.getContenido();
            System.out.println(contenido.getTitulo() + " | " + contenido.getTipo() + " | "
                    + contenido.getGenero() + " | " + contenido.getDuracion() + " min | Valoración: "
                    + contenido.getValoracion());
        }
    }
    private void mostrarEstadisticas() {
        Usuario usuario = seleccionarUsuario();
        if (usuario == null) {
            return;
        }
        System.out.println("Contenidos vistos: " + usuario.contarVistos());
        System.out.println("Películas: " + usuario.contarPorTipo("Película"));
        System.out.println("Series: " + usuario.contarPorTipo("Serie"));
        System.out.println("Documentales: " + usuario.contarPorTipo("Documental"));
        System.out.println("Minutos totales: " + usuario.calcularMinutosTotales());
        System.out.println("Promedio de valoración: " + usuario.calcularPromedioValoracion());
        ArrayList<String> generos = usuario.obtenerGenerosMasVistos();
        if (generos.isEmpty()) {
            System.out.println("Todavía no existe un género más visto.");
        } else {
            System.out.println("Géneros más vistos:");
            for (String genero : generos) {
                System.out.println(genero);
            }
        }
    }
}
