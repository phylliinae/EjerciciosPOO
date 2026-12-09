import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de numeros de Fibonacci: ");
        int cantidad = sc.nextInt();

        // Los dos primeros numeros de Fibonacci son 0 y 1

        int anterior = 0;
        int actual = 1;
        System.out.println("Serie de Fibonacci:");

        // Repetimos el proceso la cantidad de veces indicada

        for (int i = 0; i < cantidad; i++) {

            // Mostramos el numero actual de la serie
            System.out.print(anterior + " ");

            // El siguiente numero se obtiene sumando los dos numeros anteriores
            int siguiente = anterior + actual;

            // Avanzamos en la serie: el numero actual pasa a ser el anterior  y el siguiente pasa a ser el actual
            anterior = actual;

            actual = siguiente; } sc.close();
    }
}