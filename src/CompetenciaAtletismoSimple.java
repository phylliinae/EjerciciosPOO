import java.util.Random;
import java.util.Scanner;

public class CompetenciaAtletismoSimple {
    public static void main(String[] args) {

        int CANTIDAD_PRUEBAS = 3;
        int PUNTAJE_MAXIMO_PRUEBA = 15;
        int PUNTAJE_TOTAL = 45;
        double PORCENTAJE_APROBACION = 0.60;
        double NOTA_MINIMA = 4.0;
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int cantidadDeportistas = 0;
        boolean cantidadValida = false;

        while (!cantidadValida) {

            System.out.print("Ingrese cantidad de deportistas: ");

            if (scanner.hasNextInt()) {
                cantidadDeportistas = scanner.nextInt();

                if (cantidadDeportistas > 0) {
                    cantidadValida = true;
                } else {
                    System.out.println("La cantidad debe ser mayor que 0.");
                }

            } else {
                System.out.println("Debe ingresar un número entero.");
                scanner.next();
            }
        }

        int aprobados = 0;
        for (int deportista = 1; deportista <= cantidadDeportistas; deportista++) {

            System.out.println("       DEPORTISTA " + deportista);

            int puntajeTotal = 0;

            // Variables para guardar las pruebas sorteadas
            int prueba1 = -1;
            int prueba2 = -1;
            int prueba3 = -1;

            for (int numeroPrueba = 1; numeroPrueba <= CANTIDAD_PRUEBAS; numeroPrueba++) {

                int pruebaSorteada;
                boolean repetida;

                do {
                    pruebaSorteada = random.nextInt(5);
                    repetida = false;

                    // Comprobar si coincide con alguna de las pruebas anteriores
                    if (numeroPrueba >= 2 &&
                            pruebaSorteada == prueba1) {
                        repetida = true;
                    }

                    if (numeroPrueba >= 3 &&
                            (pruebaSorteada == prueba1 ||
                                    pruebaSorteada == prueba2)) {
                        repetida = true;
                    }

                } while (repetida);

                // Guardar la prueba sorteada
                if (numeroPrueba == 1) {
                    prueba1 = pruebaSorteada;

                } else if (numeroPrueba == 2) {
                    prueba2 = pruebaSorteada;

                } else {
                    prueba3 = pruebaSorteada;
                }

                int puntajePrueba = 0;

                switch (pruebaSorteada) {
                    case 0:
                        System.out.println("\nPrueba " + numeroPrueba + ": Salto largo");
                        System.out.println("Marca requerida: 5.00 metros");

                        for (int intento = 1; intento <= 3; intento++) {

                            int resultado = random.nextInt(201) + 400;

                            System.out.println("Intento " + intento + ": " + resultado / 100.0 + " metros");

                            if (resultado >= 500) {
                                if (intento == 1) {
                                    puntajePrueba = 15;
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
                        System.out.println("\nPrueba " + numeroPrueba + ": Lanzamiento de bala");
                        System.out.println("Marca requerida: 10.00 metros");

                        for (int intento = 1; intento <= 3; intento++) {

                            int resultado = random.nextInt(401) + 800;

                            System.out.println("Intento " + intento + ": " + resultado / 100.0 + " metros");

                            if (resultado >= 1000) {
                                if (intento == 1) {
                                    puntajePrueba = 15;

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
                        System.out.println("\nPrueba " + numeroPrueba + ": Salto alto");

                        System.out.println("Marca requerida: 1.50 metros");

                        for (int intento = 1; intento <= 3; intento++) {

                            int resultado = random.nextInt(101) + 100;

                            System.out.println("Intento " + intento + ": " + resultado / 100.0 + " metros");

                            if (resultado >= 150) {

                                if (intento == 1) {
                                    puntajePrueba = 15;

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

                        System.out.println("\nPrueba " + numeroPrueba + ": Lanzamiento de jabalina");

                        System.out.println("Marca requerida: 30.00 metros");

                        for (int intento = 1; intento <= 3; intento++) {

                            int resultado = random.nextInt(1001) + 2500;

                            System.out.println("Intento " + intento + ": " + resultado / 100.0 + " metros");

                            if (resultado >= 3000) {

                                if (intento == 1) {
                                    puntajePrueba = 15;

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

                        System.out.println("\nPrueba " + numeroPrueba + ": Carrera de 100 metros");
                        System.out.println("Marca requerida: 15.00 segundos");

                        for (int intento = 1; intento <= 3; intento++) {

                            int resultado = random.nextInt(401) + 1300;

                            System.out.println("Intento " + intento + ": " + resultado / 100.0 + " segundos");

                            if (resultado <= 1500) {

                                if (intento == 1) {
                                    puntajePrueba = 15;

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

                if (puntajePrueba > 0) {
                    System.out.println("¡Consiguió " + puntajePrueba + " puntos!");

                } else {
                    System.out.println("No consiguió puntos.");
                }

                puntajeTotal += puntajePrueba;
            }

            System.out.println("Puntaje total: " + puntajeTotal + "/" + PUNTAJE_TOTAL);

            double nota;

            if (puntajeTotal >=
                    PUNTAJE_TOTAL * PORCENTAJE_APROBACION) {

                nota =
                        (1.0 / 9.0) * puntajeTotal + 1;

            } else {

                nota =
                        (1.0 / 6.0) * puntajeTotal - 0.5;
            }

            System.out.println("Nota final: " + nota);

            if (nota >= NOTA_MINIMA) {
                System.out.println("Resultado: APROBADO");
                aprobados++;

            } else {
                System.out.println("Resultado: REPROBADO");
            }
        }

        System.out.println("Cantidad de deportistas aprobados: " + aprobados);

        scanner.close();
    }
}