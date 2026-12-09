import java.util.Scanner;

public class SistemaCajeroAutomatico {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Datos iniciales
        int clave = 1234;
        double saldo = 100000;

        // Contadores
        int intentos = 0;
        int cantidadDepositos = 0;
        int cantidadGiros = 0;
        int cantidadGirosRechazados = 0;

        boolean acceso = false;

        // Ingreso de clave
        while (intentos < 3 && !acceso) {

            System.out.print("Ingrese su clave: ");
            int claveIngresada = sc.nextInt();

            if (claveIngresada == clave) {
                acceso = true;
                System.out.println("Clave correcta.");
            } else {
                intentos++;
                System.out.println("Clave incorrecta.");
            }
        }

        // Si la clave es incorrecta después de tres intentos
        if (!acceso) {

            System.out.println("Ha superado el maximo de intentos.");
            System.out.println("Operacion finalizada.");

        } else {

            int opcion = 0;

            while (opcion != 5) {

                System.out.println("\n--- CAJERO AUTOMATICO ---");
                System.out.println("1. Consultar saldo");
                System.out.println("2. Depositar");
                System.out.println("3. Girar dinero");
                System.out.println("4. Cambiar clave");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opcion: ");

                opcion = sc.nextInt();

                switch (opcion) {

                    case 1:
                        System.out.println("Saldo actual: $" + saldo);
                        break;

                    case 2:
                        System.out.print("Ingrese el monto a depositar: ");
                        double deposito = sc.nextDouble();

                        if (deposito > 0) {
                            saldo += deposito;
                            cantidadDepositos++;
                            System.out.println("Deposito realizado.");
                        } else {
                            System.out.println("El monto debe ser positivo.");
                        }
                        break;

                    case 3:
                        System.out.print("Ingrese el monto a girar: ");
                        double giro = sc.nextDouble();

                        if (giro <= 0) {
                            System.out.println("El monto debe ser positivo.");
                            cantidadGirosRechazados++;

                        } else if (giro > 200000) {
                            System.out.println("El monto no puede superar $200000.");
                            cantidadGirosRechazados++;

                        } else if (giro > saldo) {
                            System.out.println("Saldo insuficiente.");
                            cantidadGirosRechazados++;

                        } else {
                            saldo -= giro;
                            cantidadGiros++;
                            System.out.println("Giro realizado.");
                        }
                        break;

                    case 4:
                        System.out.print("Ingrese su nueva clave: ");
                        clave = sc.nextInt();
                        System.out.println("Clave cambiada correctamente.");
                        break;

                    case 5:
                        System.out.println("Sesion finalizada.");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }
            }

            // Resumen final
            System.out.println("\n--- RESUMEN ---");
            System.out.println("Cantidad de depositos: " + cantidadDepositos);
            System.out.println("Cantidad de giros realizados: " + cantidadGiros);
            System.out.println("Cantidad de giros rechazados: " + cantidadGirosRechazados);
            System.out.println("Saldo final: $" + saldo);
        }

        sc.close();
    }
}