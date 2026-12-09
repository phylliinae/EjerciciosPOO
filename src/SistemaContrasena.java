import java.util.Scanner;

public class SistemaContrasena {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String contrasena = "";
        boolean contraseñaValida = false;

        // Crear contraseña
        while (!contraseñaValida) {

            System.out.print("Cree una contraseña: ");
            contrasena = sc.nextLine();

            boolean tiene8Caracteres = contrasena.length() >= 8;
            boolean comienzaConLetra = false;
            boolean tieneNumero = false;

            // Verificar si comienza con una letra
            if (contrasena.length() > 0) {

                char primerCaracter = contrasena.charAt(0);

                if (Character.isLetter(primerCaracter)) {
                    comienzaConLetra = true;
                }
            }

            // Verificar si contiene al menos un número
            for (int i = 0; i < contrasena.length(); i++) {

                char caracter = contrasena.charAt(i);

                if (Character.isDigit(caracter)) {
                    tieneNumero = true;
                }
            }

            // Verificar todas las condiciones
            if (tiene8Caracteres && tieneNumero && comienzaConLetra) {

                contraseñaValida = true;
                System.out.println("Contraseña creada correctamente.");

            } else {

                System.out.println("La contraseña no cumple con los requisitos.");

                if (!tiene8Caracteres) {
                    System.out.println("- Debe tener al menos 8 caracteres.");
                }

                if (!tieneNumero) {
                    System.out.println("- Debe contener al menos un numero.");
                }

                if (!comienzaConLetra) {
                    System.out.println("- Debe comenzar con una letra.");
                }
            }
        }

        // Inicio de sesión
        int intentos = 0;
        boolean acceso = false;

        while (intentos < 3 && !acceso) {

            System.out.print("\nIngrese su contraseña: ");
            String contrasenaIngresada = sc.nextLine();

            if (contrasenaIngresada.equals(contrasena)) {

                acceso = true;
                System.out.println("Inicio de sesion exitoso.");

            } else {

                intentos++;
                System.out.println("Contraseña incorrecta.");
            }
        }

        // Bloquear cuenta si se agotaron los intentos
        if (!acceso) {
            System.out.println("La cuenta ha sido bloqueada.");
        }

        sc.close();
    }
}
