public class CalculadoraSumaMatrices {
    public static void main(String[] args) {

        // Primera matriz
        int[][] matrizA = { {1, 2}, {3, 4} };

        // Segunda matriz
        int[][] matrizB = { {5, 6}, {7, 8} };

        // Matriz donde guardaremos el resultado
        int[][] resultado = new int[2][2];

        // Recorremos las filas
        for (int i = 0; i < 2; i++) {

            // Recorremos las columnas
            for (int j = 0; j < 2; j++) {

                // Sumamos los elementos que están en la misma posición de ambas matrices.
                resultado[i][j] =+ matrizA[i][j] + matrizB[i][j];
            }
        }

        // Mostrar el resultado
        System.out.println("Resultado de la suma:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(resultado[i][j] + " ");
            }

            // Cambiamos de línea al terminar una fila.
            System.out.println();
        }
    }
}
