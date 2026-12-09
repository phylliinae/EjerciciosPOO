package CompetenciaAtletismo;

import java.util.Random;
import java.util.Scanner;

public class CompetenciaAtletismoMain {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GeneradorResultados generador = new GeneradorResultados();
        Evaluador evaluador = new Evaluador();
        Competencia competencia = new Competencia();

        Prueba[] pruebas = {
                new Prueba("Salto largo", 500, 400, 600, false),
                new Prueba("Lanzamiento de bala", 1000, 800, 1200, false),
                new Prueba("Salto alto", 150, 100, 200, false),
                new Prueba("Lanzamiento jabalina", 3000, 2500, 3500, false),
                new Prueba("Carrera de 100 metros", 1500, 1300, 1700, true)
        };

        competencia.ejecutar(
                scanner,
                generador,
                evaluador,
                pruebas
        );

        scanner.close();
    }
}