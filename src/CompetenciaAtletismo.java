import java.util.Scanner;
import java.util.Random;

public class CompetenciaAtletismo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean valido = false;

        String[] pruebas = {"Salto largo", "Lanzamiento de bala", "Salto alto", "Lanzamiento jabalina", "Carrera de 100 metros"};

        int cantidadDeportistas=0;
        int aprobados=0;

        do {
            System.out.println("Ingrese cantidad de deportistas:");

            if (scanner.hasNextInt()) {
                cantidadDeportistas = scanner.nextInt();
                valido=true;

                if (cantidadDeportistas <= 0) {
                    System.out.println("La cantidad debe ser mayor que 0.");
                    valido=false;
                }

            } else {
                System.out.println("Debe ingresar un número entero.");
                scanner.next();
                valido=false;
            }

        } while (!valido);


        for (int i = 1; i <= cantidadDeportistas; i++) {
            System.out.println("El deportista " + i + " hará las pruebas: ");

            int[] elecciones = new int[3];
            int puntaje=0;
            int puntajeTotal=45;

            for (int j = 0; j < 3; j++) {

                int eleccion;
                do {
                    Random random = new Random();
                    eleccion = random.nextInt(pruebas.length);

                } while ((j >= 1 && eleccion == elecciones[0]) ||
                        (j >= 2 && eleccion == elecciones[1])
                );

                elecciones[j] = eleccion;
                System.out.print((j + 1) + ". " + pruebas[eleccion] + " ");

                Random random = new Random();

                int intentos;

                switch (eleccion) {

                    case 0:
                        intentos = 0;

                        for (int m = 0; m < 3; m++) {
                            intentos++;
                            // Salto largo: 4,00 a 6,00 metros
                            int intentoSaltoLargo = random.nextInt(201) + 400;
                            System.out.print(intentoSaltoLargo / 100.0 + " metros. ");

                            if (intentoSaltoLargo >= 500 && intentos == 1) {
                                System.out.println("Felicidades, acabas de recopilar: " + 15 + " puntos");
                                puntaje = puntaje + 15;
                                break;
                            } else if (intentoSaltoLargo >= 500 && intentos == 2) {
                                System.out.println("Felicidades, acabas de recopilar: " + 10 + " puntos");
                                puntaje = puntaje + 10;
                                break;
                            } else if (intentos == 3) {
                                if (intentoSaltoLargo >= 500) {
                                    System.out.println("Felicidades, acabas de recopilar: " + 5 + " puntos");
                                    puntaje = puntaje + 5;
                                    break;
                                } else if (intentoSaltoLargo < 500) {
                                    System.out.println("No has conseguido ningún puntaje");
                                    break;
                                }
                            }
                        }

                        break;

                    case 1:
                        intentos = 0;

                        for (int m = 0; m < 3; m++) {
                            intentos++;
                            // Lanzamiento de bala: 8,00 a 12,00 metros
                            int intentoBala = random.nextInt(401) + 800;
                            //int intentoBala=1200;
                            System.out.print(intentoBala / 100.0 + " metros. ");

                            if (intentoBala >= 1000 && intentos == 1) {
                                System.out.println("Felicidades, acabas de recopilar: " + 15 + " puntos");
                                puntaje = puntaje + 15;
                                break;
                            } else if (intentoBala >= 1000 && intentos == 2) {
                                System.out.println("Felicidades, acabas de recopilar: " + 10 + " puntos");
                                puntaje = puntaje + 10;
                                break;
                            } else if (intentos == 3) {
                                if (intentoBala >= 1000) {
                                    System.out.println("Felicidades, acabas de recopilar: " + 5 + " puntos");
                                    puntaje = puntaje + 5;
                                    break;
                                } else if (intentoBala < 1000) {
                                    System.out.println("No has conseguido ningún puntaje");
                                    break;
                                }
                            }
                        }

                        break;

                    case 2:
                        intentos = 0;

                        for (int m = 0; m < 3; m++) {
                            intentos++;
                            // Salto alto: 1,00 a 2,00 metros
                            int intentoSaltoAlto = random.nextInt(101) + 100;
                            System.out.print(intentoSaltoAlto / 100.0 + " metros. ");

                            if (intentoSaltoAlto >= 150 && intentos == 1) {
                                System.out.println("Felicidades, acabas de recopilar: " + 15 + " puntos");
                                puntaje = puntaje + 15;
                                break;
                            } else if (intentoSaltoAlto >= 150 && intentos == 2) {
                                System.out.println("Felicidades, acabas de recopilar: " + 10 + " puntos");
                                puntaje = puntaje + 10;
                                break;
                            } else if (intentos == 3) {
                                if (intentoSaltoAlto >= 150) {
                                    System.out.println("Felicidades, acabas de recopilar: " + 5 + " puntos");
                                    puntaje = puntaje + 5;
                                    break;
                                } else if (intentoSaltoAlto < 150) {
                                    System.out.println("No has conseguido ningún puntaje");
                                    break;
                                }
                            }
                        }
                        break;

                    case 3:
                        intentos = 0;

                        for (int m = 0; m < 3; m++) {
                            intentos++;
                            // Lanzamiento de jabalina: 25,00 a 35,00 metros
                            int intentoJabalina = random.nextInt(1001) + 2500;
                            System.out.print(intentoJabalina / 100.0 + " metros. ");

                            if (intentoJabalina >= 3000 && intentos == 1) {
                                System.out.println("Felicidades, acabas de recopilar: " + 15 + " puntos");
                                puntaje = puntaje + 15;
                                break;
                            } else if (intentoJabalina >= 3000 && intentos == 2) {
                                System.out.println("Felicidades, acabas de recopilar: " + 10 + " puntos");
                                puntaje = puntaje + 10;
                                break;
                            } else if (intentos == 3) {
                                if (intentoJabalina >= 3000) {
                                    System.out.println("Felicidades, acabas de recopilar: " + 5 + " puntos");
                                    puntaje = puntaje + 5;
                                    break;
                                } else if (intentoJabalina < 3000) {
                                    System.out.println("No has conseguido ningún puntaje");
                                    break;
                                }
                            }
                        }

                        break;

                    case 4:
                        intentos = 0;

                        for (int m = 0; m < 3; m++) {
                            intentos++;
                            // Carrera de 100 metros: 13,00 a 17,00 segundos
                            int intento100m = random.nextInt(401) + 1300;
                            System.out.print(intento100m / 100.0 + " segundos. ");

                            if (intento100m < 1500 && intentos == 1) {
                                System.out.println("Felicidades, acabas de recopilar: " + 15 + " puntos");
                                puntaje = puntaje + 15;
                                break;
                            } else if (intento100m < 1500 && intentos == 2) {
                                System.out.println("Felicidades, acabas de recopilar: " + 10 + " puntos");
                                puntaje = puntaje + 10;
                                break;
                            } else if (intentos == 3) {
                                if (intento100m < 1500) {
                                    System.out.println("Felicidades, acabas de recopilar: " + 5 + " puntos");
                                    puntaje = puntaje + 5;
                                    break;
                                } else if (intento100m > 1500) {
                                    System.out.println("No has conseguido ningún puntaje");
                                    break;
                                }
                            }
                        }
                }

            }
            System.out.println("El puntaje resultante es: " +puntaje);

            if(puntaje>= (puntajeTotal * 0.60)){
                System.out.println("El puntaje es mayor o igual al 60% del puntaje total");
                double nota= (1.0/9)*puntaje+1;
                System.out.println("La nota es: "+nota);

                if (nota>=4.0){
                    System.out.println("El deportista aprobó");
                    aprobados++;
                }else{
                    System.out.println("El deportista no aprobó");
                }

            }else if( puntaje<(puntajeTotal*0.60)){
                System.out.println("El puntaje es menor al 60% del puntaje total");
                double nota= (1.0/6)*puntaje-(1.0/2);
                System.out.println("La nota es: "+nota);

                if (nota>=4.0){
                    System.out.println("El deportista aprobó");
                    aprobados++;
                }else{
                    System.out.println("El deportista no aprobó");
                }
            }

            System.out.println("");
        }
        System.out.println("Los deportistas que aprobaron fueron: "+aprobados);

    }
}
