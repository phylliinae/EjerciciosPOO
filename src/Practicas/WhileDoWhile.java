package Practicas;

public class WhileDoWhile {
    static void main(String[] args) {

        //while: puede ejecutarse 0 veces
        //Como 10 < 5 es falso desde el principio, el ciclo no se ejecuta ninguna vez.

        int numero = 10;
        while (numero < 5) {
            System.out.println("El número es menor que 5");
        }

        //do-while: se ejecuta al menos 1 vez
        //Aunque 10 < 5 sea falso, el código dentro del do se ejecuta una vez antes de comprobar la condición.
        int numero2 = 10;
        do {
            System.out.println("Este mensaje aparece al menos una vez");
        } while (numero2 < 5);
    }
}
