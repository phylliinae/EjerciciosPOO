package Practicas;

public class NumeroPar {

    static void main(String[] args) {

        //CORRECTO
        int numero = 8;

        if (numero % 2 == 0) {
            System.out.println("El número es par");
        } else {
            System.out.println("El número es impar");
        }

        //INCORRECTO
        int numero2 = 8;

        if (numero2 == 0) {
            System.out.println("El número es par");
        } else if (numero2 == 1) {
            System.out.println("El número es impar");
        } else if (numero2 == 2) {
            System.out.println("El número es par");
        } else if (numero2 == 3) {
            System.out.println("El número es impar");
        } else if (numero2 == 4) {
            System.out.println("El número es par");
        } else if (numero2 == 5) {
            System.out.println("El número es impar");
        } else if (numero2 == 6) {
            System.out.println("El número es par");
        } else if (numero2 == 7) {
            System.out.println("El número es impar");
        } else if (numero2 == 8) {
            System.out.println("El número es par");
        }
// ... y seguir hasta quién sabe dónde xd

    }
}
