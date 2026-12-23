package ConcursoDardos;

import java.util.Random;
import java.util.Scanner;

public class Principal {
    private Scanner entrada = new Scanner(System.in);
    private Random azar = new Random();
    private Competidor[] competidores = new Competidor[20];
    private int[] puntajes = new int[20];
    private int[] montos = {5000000, 2500000, 1000000, 600000, 300000};

    public static void main(String[] args) {
        Principal concurso = new Principal();
        concurso.ejecutar();
    }

    public void ejecutar() {
        System.out.println("CONCURSO DE DARDOS | 20 competidores");
        System.out.println("1. Simular los lanzamientos al azar");
        System.out.println("2. Ingresar los 600 lanzamientos manualmente");
        int opcion;
        do {
            opcion = leerEntero("Elige 1 o 2: ");
        } while (opcion != 1 && opcion != 2);

        registrarConcurso(opcion == 1);
        mostrarResultados();
        ganador();
        premios();
    }

    private void registrarConcurso(boolean automatico) {
        for (int i = 0; i < competidores.length; i++) {
            Competidor jugador = new Competidor(i + 1);
            competidores[i] = jugador;
            for (int ronda = 0; ronda < 3; ronda++) {
                for (int tiro = 0; tiro < 10; tiro++) {
                    if (automatico) {
                        // Los cinco resultados posibles son 0, 5, 10, 15 y 20.
                        int puntos = azar.nextInt(5) * 5;
                        jugador.registrarLanzamiento(ronda, tiro, puntos);
                    } else {
                        ingresarTiro(jugador, ronda, tiro);
                    }
                }
            }
            puntajes[i] = jugador.ptjeJugador();
        }
    }

    private void ingresarTiro(Competidor jugador, int ronda, int tiro) {
        boolean aceptado;
        do {
            int puntos = leerEntero("Competidor " + jugador.getNumero()
                    + " | Ronda " + (ronda + 1) + " | Tiro " + (tiro + 1)
                    + " (0, 5, 10, 15 o 20): ");
            aceptado = jugador.registrarLanzamiento(ronda, tiro, puntos);
            if (!aceptado) {
                System.out.println("Puntaje inválido. Repite el lanzamiento.");
            }
        } while (!aceptado);
    }

    private void mostrarResultados() {
        System.out.println("\nCompetidor    Ronda 1    Ronda 2    Ronda 3    Final");
        for (int i = 0; i < competidores.length; i++) {
            Competidor jugador = competidores[i];
            System.out.printf("%10d", jugador.getNumero());
            for (int ronda = 0; ronda < 3; ronda++) {
                System.out.printf("%11d", jugador.totalPts(ronda));
            }
            System.out.printf("%9d%n", puntajes[i]);
        }
    }

    private void ganador() {
        int mejor = 0;
        for (int i = 1; i < puntajes.length; i++) {
            if (puntajes[i] > puntajes[mejor]) {
                mejor = i;
            }
        }
        System.out.println("En caso de empate se respeta el orden de inscripción.");
        System.out.println("Ganador: competidor " + competidores[mejor].getNumero()
                + " con " + puntajes[mejor] + " puntos.");
    }

    private void premios() {
        boolean[] premiados = new boolean[competidores.length];
        for (int lugar = 0; lugar < montos.length; lugar++) {
            // Comenzar en -1 permite premiar incluso si todos obtuvieron cero.
            int mayor = -1;
            int elegido = -1;
            for (int i = 0; i < puntajes.length; i++) {
                if (!premiados[i] && puntajes[i] > mayor) {
                    mayor = puntajes[i];
                    elegido = i;
                }
            }
            premiados[elegido] = true;
            System.out.println((lugar + 1) + "° lugar | Competidor "
                    + competidores[elegido].getNumero() + " | " + mayor
                    + " puntos | $" + montos[lugar]);
        }
    }

    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!entrada.hasNextInt()) {
            entrada.nextLine();
            System.out.print("Ingresa un número entero: ");
        }
        int numero = entrada.nextInt();
        entrada.nextLine();
        return numero;
    }
}
