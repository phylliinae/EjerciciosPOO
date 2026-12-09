import java.util.Random;
import java.util.Scanner;

public class CompetenciaAtletismoIA {

    // Constantes
    static final int CANTIDAD_PRUEBAS = 3;
    static final int PUNTAJE_MAXIMO_PRUEBA = 15;
    static final int PUNTAJE_TOTAL = 45;
    static final double PORCENTAJE_APROBACION = 0.60;
    static final double NOTA_MINIMA = 4.0;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] pruebas = {
                "Salto largo",
                "Lanzamiento de bala",
                "Salto alto",
                "Lanzamiento de jabalina",
                "Carrera de 100 metros"
        };

        // ==========================================
        // VALIDAR CANTIDAD DE DEPORTISTAS
        // ==========================================

        int cantidadDeportistas = 0;
        boolean cantidadValida = false;

        while (!cantidadValida) {

            System.out.print("Ingrese cantidad de deportistas: ");

            if (scanner.hasNextInt()) {

                cantidadDeportistas = scanner.nextInt();

                if (cantidadDeportistas > 0) {
                    cantidadValida = true;
                } else {
                    System.out.println(
                            "La cantidad debe ser mayor que 0."
                    );
                }

            } else {

                System.out.println(
                        "Debe ingresar un número entero."
                );

                scanner.next();
            }
        }

        int aprobados = 0;

        // ==========================================
        // RECORRER DEPORTISTAS
        // ==========================================

        for (int deportista = 1;
             deportista <= cantidadDeportistas;
             deportista++) {

            System.out.println("\n======================================");
            System.out.println("       DEPORTISTA " + deportista);
            System.out.println("======================================");

            int puntajeTotal = 0;

            // Guardará las pruebas que ya fueron sorteadas
            int[] pruebasSeleccionadas =
                    new int[CANTIDAD_PRUEBAS];

            // ==========================================
            // SORTEAR LAS 3 PRUEBAS
            // ==========================================

            for (int prueba = 0;
                 prueba < CANTIDAD_PRUEBAS;
                 prueba++) {

                int pruebaSorteada;
                boolean repetida;

                // Buscar una prueba que no se haya seleccionado
                do {

                    pruebaSorteada =
                            random.nextInt(pruebas.length);

                    repetida = false;

                    // Revisar si ya fue seleccionada
                    for (int i = 0; i < prueba; i++) {

                        if (pruebaSorteada ==
                                pruebasSeleccionadas[i]) {

                            repetida = true;
                        }
                    }

                } while (repetida);

                pruebasSeleccionadas[prueba] =
                        pruebaSorteada;

                System.out.println(
                        "\nPrueba " + (prueba + 1) + ": "
                                + pruebas[pruebaSorteada]
                );

                // ==========================================
                // REALIZAR LA PRUEBA
                // ==========================================

                int puntajePrueba = 0;

                switch (pruebaSorteada) {

                    case 0:

                        System.out.println(
                                "Marca requerida: 5.00 metros"
                        );

                        for (int intento = 1;
                             intento <= 3;
                             intento++) {

                            int resultado =
                                    random.nextInt(201) + 400;

                            System.out.println(
                                    "Intento " + intento + ": "
                                            + resultado / 100.0
                                            + " metros"
                            );

                            if (resultado >= 500) {

                                if (intento == 1) {
                                    puntajePrueba =
                                            PUNTAJE_MAXIMO_PRUEBA;

                                } else if (intento == 2) {
                                    puntajePrueba = 10;

                                } else {
                                    puntajePrueba = 5;
                                }

                                break;
                            }
                        }

                        break;

                    case 1:

                        System.out.println(
                                "Marca requerida: 10.00 metros"
                        );

                        for (int intento = 1;
                             intento <= 3;
                             intento++) {

                            int resultado =
                                    random.nextInt(401) + 800;

                            System.out.println(
                                    "Intento " + intento + ": "
                                            + resultado / 100.0
                                            + " metros"
                            );

                            if (resultado >= 1000) {

                                if (intento == 1) {
                                    puntajePrueba =
                                            PUNTAJE_MAXIMO_PRUEBA;

                                } else if (intento == 2) {
                                    puntajePrueba = 10;

                                } else {
                                    puntajePrueba = 5;
                                }

                                break;
                            }
                        }

                        break;

                    case 2:

                        System.out.println(
                                "Marca requerida: 1.50 metros"
                        );

                        for (int intento = 1;
                             intento <= 3;
                             intento++) {

                            int resultado =
                                    random.nextInt(101) + 100;

                            System.out.println(
                                    "Intento " + intento + ": "
                                            + resultado / 100.0
                                            + " metros"
                            );

                            if (resultado >= 150) {

                                if (intento == 1) {
                                    puntajePrueba =
                                            PUNTAJE_MAXIMO_PRUEBA;

                                } else if (intento == 2) {
                                    puntajePrueba = 10;

                                } else {
                                    puntajePrueba = 5;
                                }

                                break;
                            }
                        }

                        break;

                    case 3:

                        System.out.println(
                                "Marca requerida: 30.00 metros"
                        );

                        for (int intento = 1;
                             intento <= 3;
                             intento++) {

                            int resultado =
                                    random.nextInt(1001) + 2500;

                            System.out.println(
                                    "Intento " + intento + ": "
                                            + resultado / 100.0
                                            + " metros"
                            );

                            if (resultado >= 3000) {

                                if (intento == 1) {
                                    puntajePrueba =
                                            PUNTAJE_MAXIMO_PRUEBA;

                                } else if (intento == 2) {
                                    puntajePrueba = 10;

                                } else {
                                    puntajePrueba = 5;
                                }

                                break;
                            }
                        }

                        break;

                    case 4:

                        System.out.println(
                                "Marca requerida: 15.00 segundos"
                        );

                        for (int intento = 1;
                             intento <= 3;
                             intento++) {

                            int resultado =
                                    random.nextInt(401) + 1300;

                            System.out.println(
                                    "Intento " + intento + ": "
                                            + resultado / 100.0
                                            + " segundos"
                            );

                            if (resultado <= 1500) {

                                if (intento == 1) {
                                    puntajePrueba =
                                            PUNTAJE_MAXIMO_PRUEBA;

                                } else if (intento == 2) {
                                    puntajePrueba = 10;

                                } else {
                                    puntajePrueba = 5;
                                }

                                break;
                            }
                        }

                        break;
                }

                // ==========================================
                // RESULTADO DE LA PRUEBA
                // ==========================================

                if (puntajePrueba > 0) {

                    System.out.println(
                            "¡Consiguió "
                                    + puntajePrueba
                                    + " puntos!"
                    );

                } else {

                    System.out.println(
                            "No consiguió puntos."
                    );
                }

                puntajeTotal += puntajePrueba;
            }

            // ==========================================
            // RESULTADO DEL DEPORTISTA
            // ==========================================

            System.out.println(
                    "\n--------------------------------------"
            );

            System.out.println(
                    "Puntaje total: "
                            + puntajeTotal
                            + "/"
                            + PUNTAJE_TOTAL
            );

            double nota;

            if (puntajeTotal >=
                    PUNTAJE_TOTAL * PORCENTAJE_APROBACION) {

                nota =
                        (1.0 / 9.0) * puntajeTotal + 1;

            } else {

                nota =
                        (1.0 / 6.0) * puntajeTotal - 0.5;
            }

            System.out.println(
                    "Nota final: " + nota
            );

            if (nota >= NOTA_MINIMA) {

                System.out.println(
                        "Resultado: APROBADO"
                );

                aprobados++;

            } else {

                System.out.println(
                        "Resultado: REPROBADO"
                );
            }
        }

        // ==========================================
        // RESULTADO FINAL
        // ==========================================

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "Cantidad de deportistas aprobados: "
                        + aprobados
        );

        System.out.println(
                "======================================"
        );

        scanner.close();
    }
}