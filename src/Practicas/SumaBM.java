package Practicas;

public class SumaBM {
    static void main() {
        //Sumar de... 1 + 2 + 3 + 4 + 5 + 6 + 7 + ... + 98 + 99 + 100
        System.out.println("Práctica correcta");
        int suma = 0;

        for (int i = 1; i <= 100; i++) {
            suma += i;
        }

        System.out.println("Suma: " + suma);

        System.out.println("Práctica incorrecta");
        int suma2 = 0;

        suma2 += 1;
        suma2 += 2;
        suma2 += 3;
        suma2 += 4;
        suma2 += 5;
        suma2 += 6;
        suma2 += 7;
        suma2 += 8;
        suma2 += 9;
        suma2 += 10;
        // ...
        suma2 += 98;
        suma2 += 99;
        suma2 += 100;

        System.out.println("Suma: " + suma2);
    }
}
