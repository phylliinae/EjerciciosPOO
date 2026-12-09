package SimuladorEcosistemas;

import java.util.Scanner;

public class AplicacionEcosistema {
    private Scanner entrada;
    private Simulacion simulacion;

    public AplicacionEcosistema() {
        entrada = new Scanner(System.in);
    }

    public void ejecutar() {
        System.out.println("SIMULADOR DE ECOSISTEMAS");
        configurarSimulacion();
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción: ", 0, 7);
            switch (opcion) {
                case 1:
                    mostrarTablero();
                    break;
                case 2:
                    simulacion.avanzarTurno();
                    mostrarTablero();
                    break;
                case 3:
                    avanzarVariosTurnos();
                    break;
                case 4:
                    mostrarEstadisticas();
                    break;
                case 5:
                    consultarIndividuo();
                    break;
                case 6:
                    simulacion.reiniciar();
                    System.out.println("Se restauraron las poblaciones y posiciones iniciales.");
                    mostrarTablero();
                    break;
                case 7:
                    configurarSimulacion();
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
            }
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println("\n1. Visualizar tablero");
        System.out.println("2. Avanzar un turno");
        System.out.println("3. Avanzar varios turnos");
        System.out.println("4. Consultar estadísticas");
        System.out.println("5. Consultar individuo por posición");
        System.out.println("6. Reiniciar simulación");
        System.out.println("7. Configurar nueva simulación");
        System.out.println("0. Salir");
    }

    private void configurarSimulacion() {
        System.out.println("Dimensiones de 1 a 30 para facilitar la visualización.");
        int filas = leerEntero("Filas: ", 1, 30);
        int columnas = leerEntero("Columnas: ", 1, 30);
        int disponibles = filas * columnas;
        int plantas = leerEntero("Cantidad de plantas: ", 0, disponibles);
        disponibles -= plantas;
        int herbivoros = leerEntero("Cantidad de herbívoros: ", 0, disponibles);
        disponibles -= herbivoros;
        int carnivoros = leerEntero("Cantidad de carnívoros: ", 0, disponibles);
        Ecosistema ecosistema = new Ecosistema(filas, columnas);
        for (int numero = 0; numero < plantas; numero++) {
            ecosistema.agregarAleatoriamente(new Planta());
        }
        for (int numero = 0; numero < herbivoros; numero++) {
            ecosistema.agregarAleatoriamente(new Herbivoro(12));
        }
        for (int numero = 0; numero < carnivoros; numero++) {
            ecosistema.agregarAleatoriamente(new Carnivoro(12));
        }
        simulacion = new Simulacion(ecosistema);
        mostrarTablero();
    }

    private void mostrarTablero() {
        Ecosistema ecosistema = simulacion.getEcosistema();
        System.out.println("\nTurno: " + simulacion.getTurno());
        System.out.println("P = planta, H = herbívoro, C = carnívoro, . = vacía");
        System.out.print("    ");
        for (int columna = 1; columna <= ecosistema.getColumnas(); columna++) {
            System.out.printf("%3d", columna);
        }
        System.out.println();
        for (int fila = 0; fila < ecosistema.getFilas(); fila++) {
            System.out.printf("%3d ", fila + 1);
            for (int columna = 0; columna < ecosistema.getColumnas(); columna++) {
                Celda celda = ecosistema.obtenerCelda(fila, columna);
                char simbolo = '.';
                if (!celda.estaVacia()) {
                    simbolo = celda.getHabitante().getSimbolo();
                }
                System.out.printf("%3c", simbolo);
            }
            System.out.println();
        }
    }

    private void avanzarVariosTurnos() {
        int cantidad = leerEntero("Cantidad de turnos (1 a 1000): ", 1, 1000);
        for (int numero = 0; numero < cantidad; numero++) {
            simulacion.avanzarTurno();
            mostrarTablero();
        }
        mostrarEstadisticas();
    }

    private void mostrarEstadisticas() {
        Ecosistema ecosistema = simulacion.getEcosistema();
        System.out.println("Turno actual: " + simulacion.getTurno());
        System.out.println("Plantas: " + ecosistema.contarPorSimbolo('P'));
        System.out.println("Herbívoros: " + ecosistema.contarPorSimbolo('H'));
        System.out.println("Carnívoros: " + ecosistema.contarPorSimbolo('C'));
        System.out.println("Celdas vacías: " + ecosistema.contarVacias());
    }

    private void consultarIndividuo() {
        Ecosistema ecosistema = simulacion.getEcosistema();
        int fila = leerEntero("Fila: ", 1, ecosistema.getFilas());
        int columna = leerEntero("Columna: ", 1, ecosistema.getColumnas());
        Celda celda = ecosistema.obtenerCelda(fila - 1, columna - 1);
        if (celda.estaVacia()) {
            System.out.println("La celda está vacía.");
        } else {
            System.out.println(celda.getHabitante().obtenerInformacion());
        }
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
