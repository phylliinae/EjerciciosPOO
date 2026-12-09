package Practicas;
import java.util.Scanner;

public class WhileDoWhile2 {
    static void main(String[] args) {

        //Validar antes de ejecutar
        int edad = 15;

        while (edad >= 18) {
            System.out.println("Puede ingresar.");
        }

        //Este es probablemente el ejemplo más útil para explicar por qué existe do-while:
        // la entrada debe solicitarse al menos una vez

        int numero;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("Ingrese un número positivo:");
            numero = scanner.nextInt();
        } while (numero <= 0);

    }
}
