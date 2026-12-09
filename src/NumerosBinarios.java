import java.util.Scanner;

public class NumerosBinarios {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int numero = sc.nextInt();

        int original= numero;
        String binario = "";

        // Repetimos mientras todavía quede una parte del número.
        while (numero > 0) {

            // El resto de dividir por 2 siempre será 0 o 1.
            int resto = numero % 2;

            // Agregamos el resto al principio.
            binario = resto + binario;

            // Dividimos el número por 2 para continuar.
            numero = numero / 2;
        }

        System.out.println(original + " en binario es: " + binario);

        sc.close();
    }
}