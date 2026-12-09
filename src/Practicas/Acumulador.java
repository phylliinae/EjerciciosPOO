package Practicas;

public class Acumulador {
    static void main(String[] args) {

        //Contador: sirve para saber cuántas veces ocurre algo.
        //Acumulador: sirve para ir guardando una suma o resultado que va cambiando.

        //Aquí i es un contador del for, pero no es un acumulador. Solo va tomando los valores 1, 2, 3...10.
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        //Si ahora se quiere sumar los números pares, sí se necesita un acumulador:
        int suma = 0;

        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                suma += i;
            }
        }

        System.out.println("Suma: " + suma);
    }
}
