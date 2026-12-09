import java.util.Scanner;

public class Elecciones {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese cantidad de regiones: ");
        int cantidadRegiones = sc.nextInt();

        int votosGeneralesC1 = 0;
        int votosGeneralesC2 = 0;
        int votosGeneralesC3 = 0;


        for (int region = 1; region <= cantidadRegiones; region++) {

            System.out.println("\n--- Región " + region + " ---");

            System.out.print("Ingrese población: ");
            int poblacion = sc.nextInt();

            int peso;

            if (poblacion >= 100000 && poblacion <= 300000) {
                peso = 3;
            } else if (poblacion <= 600000) {
                peso = 2;
            } else {
                peso = 1;
            }

            int votosC1 = 0;
            int votosC2 = 0;
            int votosC3 = 0;

            // Se recoge un voto por persona
            for (int persona = 1; persona <= poblacion; persona++) {

                System.out.print("Persona " + persona +
                        ", vote por candidato (1, 2 o 3): ");

                int voto = sc.nextInt();

                if (voto == 1) {
                    votosC1 += peso;
                } else if (voto == 2) {
                    votosC2 += peso;
                } else if (voto == 3) {
                    votosC3 += peso;
                }
            }

            System.out.println("\nResultados Región " + region);
            System.out.println("Candidato 1: " + votosC1);
            System.out.println("Candidato 2: " + votosC2);
            System.out.println("Candidato 3: " + votosC3);

            // Determinar ganador de la región
            if (votosC1 > votosC2 && votosC1 > votosC3) {
                System.out.println("Ganador: Candidato 1");
            } else if (votosC2 > votosC1 && votosC2 > votosC3) {
                System.out.println("Ganador: Candidato 2");
            } else if (votosC3 > votosC1 && votosC3 > votosC2) {
                System.out.println("Ganador: Candidato 3");
            } else {
                System.out.println("Hay empate");
            }

            // Acumular votos para el resultado general
            votosGeneralesC1 += votosC1;
            votosGeneralesC2 += votosC2;
            votosGeneralesC3 += votosC3;
        }

        // Resultado general
        System.out.println("\n===== RESULTADO GENERAL =====");
        System.out.println("Candidato 1: " + votosGeneralesC1);
        System.out.println("Candidato 2: " + votosGeneralesC2);
        System.out.println("Candidato 3: " + votosGeneralesC3);

        if (votosGeneralesC1 > votosGeneralesC2 &&
                votosGeneralesC1 > votosGeneralesC3) {

            System.out.println("Ganador general: Candidato 1");

        } else if (votosGeneralesC2 > votosGeneralesC1 &&
                votosGeneralesC2 > votosGeneralesC3) {

            System.out.println("Ganador general: Candidato 2");

        } else if (votosGeneralesC3 > votosGeneralesC1 &&
                votosGeneralesC3 > votosGeneralesC2) {

            System.out.println("Ganador general: Candidato 3");

        } else {
            System.out.println("Hay empate general");
        }

        sc.close();
    }
}