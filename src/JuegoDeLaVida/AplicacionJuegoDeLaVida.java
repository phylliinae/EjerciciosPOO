package JuegoDeLaVida;

import java.util.Scanner;

public class AplicacionJuegoDeLaVida {
    private Scanner entrada;
    private Simulacion simulacion;
    private ReglaEvolucion regla;

    public AplicacionJuegoDeLaVida() {
        entrada = new Scanner(System.in);
        regla = new ReglasConway();
    }

    public void ejecutar() {
        System.out.println("JUEGO DE LA VIDA DE CONWAY");
        crearSimulacion();
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción: ", 0, 7);
            switch (opcion) {
                case 1:
                    mostrarTablero();
                    break;
                case 2:
                    simulacion.avanzarGeneracion(regla);
                    mostrarTablero();
                    break;
                case 3:
                    simularGeneraciones();
                    break;
                case 4:
                    mostrarCantidadCelulas();
                    break;
                case 5:
                    System.out.println("Generación actual: " + simulacion.getGeneracion());
                    break;
                case 6:
                    simulacion.reiniciar();
                    System.out.println("Se recuperó la configuración inicial.");
                    mostrarTablero();
                    break;
                case 7:
                    crearSimulacion();
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
            }
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println("\n1. Visualizar tablero");
        System.out.println("2. Avanzar una generación");
        System.out.println("3. Simular varias generaciones");
        System.out.println("4. Consultar células vivas y muertas");
        System.out.println("5. Consultar generación actual");
        System.out.println("6. Reiniciar con la configuración inicial");
        System.out.println("7. Crear una nueva simulación");
        System.out.println("0. Salir");
    }

    private void crearSimulacion() {
        System.out.println("Dimensiones entre 1 y 30 para facilitar la visualización.");
        int filas = leerEntero("Filas: ", 1, 30);
        int columnas = leerEntero("Columnas: ", 1, 30);
        Tablero tablero = new Tablero(filas, columnas);
        System.out.println("1. Configuración manual\n2. Configuración aleatoria");
        int tipo = leerEntero("Configuración: ", 1, 2);
        ConfiguracionInicial configuracion;
        if (tipo == 1) {
            configuracion = leerConfiguracionManual(tablero);
        } else {
            int porcentaje = leerEntero("Probabilidad de que cada célula esté viva (0 a 100): ", 0, 100);
            configuracion = new ConfiguracionAleatoria(porcentaje);
        }
        // La misma llamada ejecuta la versión manual o aleatoria: polimorfismo.
        configuracion.aplicar(tablero);
        simulacion = new Simulacion(tablero);
        System.out.println("Configuración: " + configuracion.getNombre());
        mostrarTablero();
    }

    private ConfiguracionManual leerConfiguracionManual(Tablero tablero) {
        ConfiguracionManual configuracion = new ConfiguracionManual();
        System.out.println("Indica las posiciones vivas. Las demás quedarán muertas.");
        System.out.println("Las coordenadas comienzan en 1. Ingresa fila 0 para terminar.");
        int fila = leerEntero("Fila (0 para terminar): ", 0, tablero.getFilas());
        while (fila != 0) {
            int columna = leerEntero("Columna: ", 1, tablero.getColumnas());
            boolean agregada = configuracion.agregarPosicion(fila - 1, columna - 1, tablero);
            if (agregada) {
                System.out.println("Posición agregada.");
            } else {
                System.out.println("Esa posición ya estaba registrada.");
            }
            fila = leerEntero("Fila (0 para terminar): ", 0, tablero.getFilas());
        }
        return configuracion;
    }

    private void mostrarTablero() {
        Tablero tablero = simulacion.getTablero();
        System.out.println("\nGeneración: " + simulacion.getGeneracion());
        System.out.println("O = viva, . = muerta (filas de arriba abajo, columnas de izquierda a derecha)");
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                if (tablero.estaViva(fila, columna)) {
                    System.out.print("O ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }

    private void simularGeneraciones() {
        int cantidad = leerEntero("Cantidad de generaciones (1 a 1000): ", 1, 1000);
        for (int numero = 0; numero < cantidad; numero++) {
            simulacion.avanzarGeneracion(regla);
            mostrarTablero();
        }
    }

    private void mostrarCantidadCelulas() {
        Tablero tablero = simulacion.getTablero();
        System.out.println("Células vivas: " + tablero.contarVivas());
        System.out.println("Células muertas: " + tablero.contarMuertas());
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
                System.out.println("Ingresa un número entre " + minimo + " y " + maximo + ".");
            } else {
                entrada.nextLine();
                System.out.println("Ingresa un número entero válido.");
            }
        }
    }
}
