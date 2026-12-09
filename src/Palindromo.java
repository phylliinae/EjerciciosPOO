import java.util.Scanner;

public class Palindromo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una frase: ");
        String frase = sc.nextLine();

        frase = frase.toLowerCase().replace(" ", "");

        boolean palindromo = true;

        for (int i = 0; i < frase.length() / 2; i++) {
            if (frase.charAt(i) != frase.charAt(frase.length() - 1 - i)) {
                palindromo = false;
                break;
            }
        }

        if (palindromo) {
            System.out.println("La frase es palindroma.");
        } else {
            System.out.println("La frase no es palindroma.");
        }

        sc.close();
    }
}