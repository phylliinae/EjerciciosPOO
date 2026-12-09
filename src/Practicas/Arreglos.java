package Practicas;
import java.util.Scanner;


public class Arreglos {
    static void main(String[] args) {
        // Un String[] permite almacenar varios textos.
        Scanner scanner = new Scanner(System.in);
        String[] nombres = {"Ana", "Pedro", "Camila", "Juan", "Sofía"};

        // Un int[] permite almacenar varios números enteros.
        int[] edades = {20, 22, 24, 19, 21};

        // Etc...
        double[] decimales ={2.2, 3.4, 5.4, 5.6};

        // .length indica la cantidad de elementos del array.
        System.out.println("Cantidad de personas: " + nombres.length);
        System.out.println("Cantidad de edades registradas: "+edades.length);

        System.out.println();

        // Los índices SIEMPRE comienzan desde 0.
        System.out.println("Primer nombre: " + nombres[0]);
        System.out.println("Segunda edad: " + edades[1]);

        System.out.println();

        // Podemos cambiar el valor de una posición.
        nombres[1] = "Pablo";
        System.out.println("Nuevo segundo nombre: " + nombres[1]);

        System.out.println();

        // Se puede recorrer todo el arreglo en for

        for (int i = 0; i < nombres.length; i++) {
            // i representa la posición actual.
            System.out.println("Nombre: " + nombres[i]);
        }

        System.out.println();

        // En este caso, la posición relaciona los datos:
        // nombres[0] → Ana
        // edades[0]  → 20
        // nombres[1] → Pablo
        // edades[1]  → 22

        for (int i = 0; i < nombres.length; i++) {
            System.out.println(
                    nombres[i] + " tiene " + edades[i] + " años."
            );
        }

        System.out.println();


        // Buscar un elemento

        String buscado = "Camila";
        boolean encontrado = false;

        for (int i = 0; i < nombres.length; i++) {

            if (nombres[i].equals(buscado)) {
                encontrado = true;
            }
        }

        System.out.println();

        if (encontrado) {
            System.out.println("El nombre fue encontrado.");
        } else {
            System.out.println("El nombre no fue encontrado.");
        }

        System.out.println();
        // Contar elementos que cumplen una condición

        int contador = 0;

        for (int i = 0; i < edades.length; i++) {

            // Contamos cuántas personas tienen 21 años o más.
            if (edades[i] >= 21) {
                contador++;
            }
        }

        System.out.println(
                "Personas con 21 años o más: " + contador
        );


        System.out.println();
        // Sumar los elementos de un int[]

        int suma = 0;

        for (int i = 0; i < edades.length; i++) {

            // El acumulador va guardando la suma.
            suma += edades[i];
        }

        System.out.println("Suma de las edades: " + suma);


        // Calcular un promedio

        double promedio = (double) suma / edades.length;

        System.out.println("Promedio de edades: " + promedio);


        // Encontrar el mayor

        int mayor = edades[0];

        for (int i = 1; i < edades.length; i++) {

            if (edades[i] > mayor) {
                mayor = edades[i];
            }
        }

        System.out.println("Mayor edad: " + mayor);


        // Ingresar datos a un arreglo con scanner

        int[] numeros = new int[5];

        // El array tiene 5 posiciones:
        //
        // numeros[0]
        // numeros[1]
        // numeros[2]
        // numeros[3]
        // numeros[4]

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Ingrese número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        // Mostrar datos ingresados

        System.out.println("Números ingresados:");

        for (int i = 0; i < numeros.length; i++) {

            System.out.println(numeros[i]);
        }

        scanner.close();

    }
}
