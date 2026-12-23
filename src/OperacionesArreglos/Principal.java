package OperacionesArreglos;

import java.util.Scanner;

public class Principal {
    private Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        Principal programa = new Principal();
        programa.ejecutar();
    }

    public void ejecutar() {
        int longitud = leerEntero("Longitud de los dos arreglos (1 a 10000): ", 1, 10000);
        Arreglo primero = new Arreglo(longitud);
        Arreglo segundo = new Arreglo(longitud);
        primero.ingDatos();
        segundo.ingDatos();
        int opcion;
        do {
            System.out.print("\nPrimer arreglo: ");
            primero.mostrar();
            System.out.println("1. Generar nuevos datos para ambos arreglos");
            System.out.println("2. Buscar mayor     3. Buscar menor");
            System.out.println("4. Buscar valor     5. Contar valor");
            System.out.println("6. Promedio         7. Mediana");
            System.out.println("8. Ordenar          9. Comparar con el segundo arreglo");
            System.out.println("0. Salir");
            opcion = leerEntero("Opción: ", 0, 9);
            switch (opcion) {
                case 1:
                    primero.ingDatos();
                    segundo.ingDatos();
                    break;
                case 2:
                    System.out.println("Mayor: " + primero.buscarMayor());
                    break;
                case 3:
                    System.out.println("Menor: " + primero.buscarMenor());
                    break;
                case 4:
                    int buscado = leerEntero("Valor a buscar: ", 1, 100);
                    int[] posiciones = primero.buscarValor(buscado);
                    if (posiciones.length == 0) {
                        System.out.println("El valor no aparece.");
                    }
                    for (int i = 0; i < posiciones.length; i++) {
                        System.out.println("Índice (desde 0): " + posiciones[i]);
                    }
                    break;
                case 5:
                    int valor = leerEntero("Valor a contar: ", 1, 100);
                    System.out.println("Apariciones: " + primero.contarValor(valor));
                    break;
                case 6:
                    System.out.println("Promedio: " + primero.promedio());
                    break;
                case 7:
                    System.out.println("Mediana: " + primero.mediana());
                    break;
                case 8:
                    int orden = leerEntero("1. Ascendente | 2. Descendente: ", 1, 2);
                    primero.ordenar(orden == 1);
                    break;
                case 9:
                    System.out.print("Segundo arreglo: ");
                    segundo.mostrar();
                    System.out.println("Coincidencias en la misma posición: " + primero.similitud(segundo));
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
            }
        } while (opcion != 0);
    }

    private int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            if (entrada.hasNextInt()) {
                int valor = entrada.nextInt();
                entrada.nextLine();
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } else {
                entrada.nextLine();
            }
            System.out.println("Ingresa un entero entre " + minimo + " y " + maximo + ".");
        }
    }
}
