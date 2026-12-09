package CompetenciaAtletismo;

import java.util.Random;
import java.util.Scanner;

public class Competencia {

    private int aprobados;
    private Random random;

    public Competencia() {
        aprobados = 0;
        random = new Random();
    }

    public void ejecutar(
            Scanner scanner,
            GeneradorResultados generador,
            Evaluador evaluador,
            Prueba[] pruebas) {

        int cantidad = pedirCantidadDeportistas(scanner);

        for (int i = 1; i <= cantidad; i++) {

            System.out.println("\nDeportista " + i);

            Deportista deportista = new Deportista();

            realizarPruebas(
                    deportista,
                    generador,
                    evaluador,
                    pruebas
            );

            mostrarResultado(
                    deportista,
                    evaluador
            );
        }

        System.out.println(
                "\nLos deportistas que aprobaron fueron: "
                        + aprobados
        );
    }

    private int pedirCantidadDeportistas(Scanner scanner) {

        int cantidad;

        do {
            System.out.print("Ingrese cantidad de deportistas: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Debe ingresar un número entero.");
                scanner.next();
                System.out.print("Ingrese cantidad de deportistas: ");
            }

            cantidad = scanner.nextInt();

            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que 0.");
            }

        } while (cantidad <= 0);

        return cantidad;
    }

    private void realizarPruebas(
            Deportista deportista,
            GeneradorResultados generador,
            Evaluador evaluador,
            Prueba[] pruebas) {

        boolean[] pruebasUsadas = new boolean[pruebas.length];

        for (int i = 0; i < 3; i++) {

            int numeroPrueba = seleccionarPrueba(pruebasUsadas);

            pruebasUsadas[numeroPrueba] = true;

            Prueba prueba = pruebas[numeroPrueba];

            realizarPrueba(
                    deportista,
                    generador,
                    evaluador,
                    prueba
            );
        }
    }

    private int seleccionarPrueba(boolean[] pruebasUsadas) {

        int numeroPrueba;

        do {
            numeroPrueba = random.nextInt(pruebasUsadas.length);
        } while (pruebasUsadas[numeroPrueba]);

        return numeroPrueba;
    }

    private void realizarPrueba(
            Deportista deportista,
            GeneradorResultados generador,
            Evaluador evaluador,
            Prueba prueba) {

        System.out.println("\nPrueba: " + prueba.getNombre());

        for (int intento = 1; intento <= 3; intento++) {

            int resultado = generador.generarResultado(prueba);

            System.out.println(
                    "Intento " + intento + ": "
                            + resultado / 100.0
            );

            boolean cumple = prueba.cumple(resultado);

            int puntos = evaluador.calcularPuntos(
                    cumple,
                    intento
            );

            deportista.sumarPuntos(puntos);

            if (puntos > 0) {

                System.out.println(
                        "Puntos obtenidos: " + puntos
                );

                break;
            }

            if (intento == 3) {
                System.out.println("No has conseguido ningún puntaje");
            }
        }
    }

    private void mostrarResultado(
            Deportista deportista,
            Evaluador evaluador) {

        int puntaje = deportista.getPuntaje();

        double nota = evaluador.calcularNota(puntaje);

        System.out.println("\nPuntaje: " + puntaje);
        System.out.println("Nota: " + nota);

        if (evaluador.aprobo(nota)) {

            System.out.println("El deportista aprobó");

            registrarAprobado();

        } else {

            System.out.println("El deportista no aprobó");
        }
    }

    public void registrarAprobado() {
        aprobados++;
    }

    public int getAprobados() {
        return aprobados;
    }
}