package PromedioEstudiantesSinArreglos;

import java.util.Scanner;

public class Principal {
    private Scanner entrada;
    private Estudiante estudiante1;
    private Estudiante estudiante2;
    private Estudiante estudiante3;

    public Principal() {
        entrada = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Principal programa = new Principal();
        programa.ejecutar();
    }

    public void ejecutar() {
        System.out.println("REGISTRO DE TRES ESTUDIANTES");
        registrarEstudiantes();
        int opcion;
        do {
            menu();
            opcion = leerEntero("Opción: ", 0, 5);
            switch (opcion) {
                case 1:
                    ingNotas();
                    break;
                case 2:
                    solActInfoPers();
                    break;
                case 3:
                    solProm();
                    break;
                case 4:
                    muestraInfo();
                    break;
                case 5:
                    detMejorProm();
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
            }
        } while (opcion != 0);
    }

    private void registrarEstudiantes() {
        estudiante1 = registrarEstudiante(1);
        estudiante2 = registrarEstudiante(2);
        estudiante3 = registrarEstudiante(3);
    }

    private Estudiante registrarEstudiante(int numero) {
        System.out.println("\nEstudiante " + numero);
        String nombre = leerTexto("Nombre: ");
        String matricula = leerMatricula(null);
        return new Estudiante(nombre, matricula);
    }

    private void menu() {
        System.out.println("\n1. Ingresar o cambiar notas");
        System.out.println("2. Cambiar datos personales");
        System.out.println("3. Calcular promedio de un estudiante");
        System.out.println("4. Mostrar nombre, matrícula o notas");
        System.out.println("5. Determinar el mejor promedio del curso");
        System.out.println("0. Salir");
    }

    private Estudiante seleccionarEstudiante() {
        mostrarOpcion(1, estudiante1);
        mostrarOpcion(2, estudiante2);
        mostrarOpcion(3, estudiante3);
        int opcion = leerEntero("Selecciona un estudiante: ", 1, 3);
        if (opcion == 1) {
            return estudiante1;
        }
        if (opcion == 2) {
            return estudiante2;
        }
        return estudiante3;
    }

    private void mostrarOpcion(int numero, Estudiante estudiante) {
        System.out.println(numero + ". " + estudiante.getNombre()
                + " | Matrícula: " + estudiante.getMatricula());
    }

    private void ingNotas() {
        Estudiante estudiante = seleccionarEstudiante();
        System.out.println("Ingresa las tres notas entre 1 y 7.");
        estudiante.setNota1(leerNota("Nota 1: "));
        estudiante.setNota2(leerNota("Nota 2: "));
        estudiante.setNota3(leerNota("Nota 3: "));
        System.out.println("Notas guardadas.");
    }

    private void solActInfoPers() {
        Estudiante estudiante = seleccionarEstudiante();
        String nombre = leerTexto("Nuevo nombre: ");
        String matricula = leerMatricula(estudiante);
        estudiante.actInfoPers(nombre, matricula);
        System.out.println("Datos personales actualizados.");
    }

    private void solProm() {
        Estudiante estudiante = seleccionarEstudiante();
        if (!estudiante.tieneNotas()) {
            System.out.println("Primero debes ingresar sus tres notas.");
            return;
        }
        System.out.printf("Promedio de %s: %.2f%n", estudiante.getNombre(), estudiante.calcProm());
    }

    private void muestraInfo() {
        Estudiante estudiante = seleccionarEstudiante();
        int dato = leerEntero("1. Nombre | 2. Matrícula | 3. Notas: ", 1, 3);
        switch (dato) {
            case 1:
                System.out.println("Nombre: " + estudiante.getNombre());
                break;
            case 2:
                System.out.println("Matrícula: " + estudiante.getMatricula());
                break;
            case 3:
                if (estudiante.tieneNotas()) {
                    System.out.println("Nota 1: " + estudiante.getNota1());
                    System.out.println("Nota 2: " + estudiante.getNota2());
                    System.out.println("Nota 3: " + estudiante.getNota3());
                } else {
                    System.out.println("Todavía no se han ingresado sus tres notas.");
                }
                break;
        }
    }

    private void detMejorProm() {
        if (!estudiante1.tieneNotas() || !estudiante2.tieneNotas() || !estudiante3.tieneNotas()) {
            System.out.println("Primero ingresa las notas de los tres estudiantes.");
            return;
        }

        double mejorPromedio = estudiante1.getPromedio();
        if (estudiante2.getPromedio() > mejorPromedio) {
            mejorPromedio = estudiante2.getPromedio();
        }
        if (estudiante3.getPromedio() > mejorPromedio) {
            mejorPromedio = estudiante3.getPromedio();
        }

        // Se comprueba a cada estudiante para incluir a todos los empatados.
        System.out.println("Estudiante(s) con el mejor promedio:");
        mostrarSiEsMejor(estudiante1, mejorPromedio);
        mostrarSiEsMejor(estudiante2, mejorPromedio);
        mostrarSiEsMejor(estudiante3, mejorPromedio);
    }

    private void mostrarSiEsMejor(Estudiante estudiante, double mejorPromedio) {
        // Al sumar decimales pueden aparecer pequeñas diferencias de precisión.
        double diferencia = Math.abs(estudiante.getPromedio() - mejorPromedio);
        if (diferencia < 0.000001) {
            System.out.printf("%s | Matrícula: %s | Promedio: %.2f%n",
                    estudiante.getNombre(), estudiante.getMatricula(), estudiante.getPromedio());
        }
    }

    private String leerMatricula(Estudiante actual) {
        while (true) {
            String matricula = leerTexto("Matrícula: ");
            boolean usadaPorPrimero = perteneceAOtro(estudiante1, actual, matricula);
            boolean usadaPorSegundo = perteneceAOtro(estudiante2, actual, matricula);
            boolean usadaPorTercero = perteneceAOtro(estudiante3, actual, matricula);
            if (usadaPorPrimero || usadaPorSegundo || usadaPorTercero) {
                System.out.println("Esa matrícula ya pertenece a otro estudiante.");
            } else {
                return matricula;
            }
        }
    }

    private boolean perteneceAOtro(Estudiante estudiante, Estudiante actual, String matricula) {
        // Al registrar pueden faltar estudiantes. Al editar se permite conservar la matrícula.
        if (estudiante == null || estudiante == actual) {
            return false;
        }
        return estudiante.getMatricula().equalsIgnoreCase(matricula);
    }

    private String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El texto no puede estar vacío.");
        }
    }

    private int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            if (entrada.hasNextInt()) {
                int numero = entrada.nextInt();
                entrada.nextLine();
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.println("Ingresa un número entre " + minimo + " y " + maximo + ".");
            } else {
                entrada.nextLine();
                System.out.println("Ingresa un número entero válido.");
            }
        }
    }

    private double leerNota(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (entrada.hasNextDouble()) {
                double nota = entrada.nextDouble();
                entrada.nextLine();
                if (nota >= 1 && nota <= 7) {
                    return nota;
                }
                System.out.println("La nota debe estar entre 1 y 7.");
            } else {
                entrada.nextLine();
                System.out.println("Ingresa una nota numérica. Si el separador decimal se rechaza, cambia punto por coma o viceversa.");
            }
        }
    }
}
