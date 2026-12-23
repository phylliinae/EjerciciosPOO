package OperacionesArreglos;

import java.util.Random;

public class Arreglo {
    private int[] datos;

    public Arreglo(int longitud) {
        datos = new int[longitud];
    }

    public void ingDatos() {
        Random azar = new Random();
        for (int i = 0; i < datos.length; i++) {
            datos[i] = azar.nextInt(100) + 1;
        }
    }

    public void mostrar() {
        for (int i = 0; i < datos.length; i++) {
            System.out.print(datos[i] + " ");
        }
        System.out.println();
    }

    public int buscarMayor() {
        int mayor = datos[0];
        for (int i = 1; i < datos.length; i++) {
            if (datos[i] > mayor) {
                mayor = datos[i];
            }
        }
        return mayor;
    }

    public int buscarMenor() {
        int menor = datos[0];
        for (int i = 1; i < datos.length; i++) {
            if (datos[i] < menor) {
                menor = datos[i];
            }
        }
        return menor;
    }

    public int contarValor(int valor) {
        int cantidad = 0;
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] == valor) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public int[] buscarValor(int valor) {
        int[] posiciones = new int[contarValor(valor)];
        int siguiente = 0;
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] == valor) {
                posiciones[siguiente] = i;
                siguiente++;
            }
        }
        return posiciones;
    }

    public double promedio() {
        double suma = 0;
        for (int i = 0; i < datos.length; i++) {
            suma += datos[i];
        }
        return suma / datos.length;
    }

    public double mediana() {
        // Ordenamos una copia para conservar las posiciones del arreglo original.
        int[] copia = datos.clone();
        ordenarDatos(copia, true);
        int centro = copia.length / 2;
        if (copia.length % 2 == 0) {
            return (copia[centro - 1] + copia[centro]) / 2.0;
        }
        return copia[centro];
    }

    public void ordenar(boolean ascendente) {
        ordenarDatos(datos, ascendente);
    }

    private void ordenarDatos(int[] numeros, boolean ascendente) {
        // En cada vuelta buscamos el valor que corresponde a la posición i.
        for (int i = 0; i < numeros.length - 1; i++) {
            int elegido = i;
            for (int j = i + 1; j < numeros.length; j++) {
                if (ascendente && numeros[j] < numeros[elegido]) {
                    elegido = j;
                } else if (!ascendente && numeros[j] > numeros[elegido]) {
                    elegido = j;
                }
            }
            int auxiliar = numeros[i];
            numeros[i] = numeros[elegido];
            numeros[elegido] = auxiliar;
        }
    }

    public int similitud(Arreglo otro) {
        int coincidencias = 0;
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] == otro.datos[i]) {
                coincidencias++;
            }
        }
        return coincidencias;
    }
}
