public class Ciclico {
    static void main(String[] args) {
        //>
        //<


        for (int i = 0; i <= 5; i++) {
            System.out.println(i);
        }

        System.out.println("------------");





        //for (int i=0; i<5; i--){
        //    System.out.println(i);
        //}





        for (int i = 0; i > -5; i--) {
            System.out.println(i);
        }

        System.out.println("-----------");

        for (int i = 5; i > 0; i--) {
            System.out.println(i);
        }

        System.out.println("-----------");

        int numero = 1;

        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 3; columna++) {
                System.out.print(numero);
                numero++;
            }

            System.out.println();
        }

        System.out.println("----------");

        int[][] matriz = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 3; columna++) {
                System.out.print(matriz[fila][columna] + " ");
            }
            System.out.println();
        }

    }
}

