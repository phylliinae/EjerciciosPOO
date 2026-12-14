package PromedioEstudiantes;

import java.util.Scanner;

public class Principal {
    private Scanner entrada;
    private Estudiante[] estudiantes;

    public Principal() {
        entrada = new Scanner(System.in);
        estudiantes = new Estudiante[3];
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
        for (int indice = 0; indice < estudiantes.length; indice++) {
            System.out.println("\nEstudiante " + (indice + 1));
            String nombre = leerTexto("Nombre: ");
            String matricula = leerMatricula(-1);
            estudiantes[indice] = new Estudiante(nombre, matricula);
        }
    }

    private void menu() {
        System.out.println("\n1. Ingresar o cambiar notas");
        System.out.println("2. Cambiar datos personales");
        System.out.println("3. Calcular promedio de un estudiante");
        System.out.println("4. Mostrar nombre, matrícula o notas");
        System.out.println("5. Determinar el mejor promedio del curso");
        System.out.println("0. Salir");
    }

    private int seleccionarEstudiante() {
        for (int indice = 0; indice < estudiantes.length; indice++) {
            Estudiante estudiante = estudiantes[indice];
            System.out.println((indice + 1) + ". " + estudiante.getNombre()
                    + " | Matrícula: " + estudiante.getMatricula());
        }
        return leerEntero("Selecciona un estudiante: ", 1, estudiantes.length) - 1;
    }

    private void ingNotas() {
        Estudiante estudiante = estudiantes[seleccionarEstudiante()];
        System.out.println("Ingresa las tres notas entre 1 y 7.");
        estudiante.setNota1(leerNota("Nota 1: "));
        estudiante.setNota2(leerNota("Nota 2: "));
        estudiante.setNota3(leerNota("Nota 3: "));
        System.out.println("Notas guardadas.");
    }

    private void solActInfoPers() {
        int indice = seleccionarEstudiante();
        String nombre = leerTexto("Nuevo nombre: ");
        String matricula = leerMatricula(indice);
        estudiantes[indice].actInfoPers(nombre, matricula);
        System.out.println("Datos personales actualizados.");
    }

    private void solProm() {
        Estudiante estudiante = estudiantes[seleccionarEstudiante()];
        if (!estudiante.tieneNotas()) {
            System.out.println("Primero debes ingresar sus tres notas.");
            return;
        }
        System.out.printf("Promedio de %s: %.2f%n", estudiante.getNombre(), estudiante.calcProm());
    }

    private void muestraInfo() {
        Estudiante estudiante = estudiantes[seleccionarEstudiante()];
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
        // Se requieren las notas de los tres para comparar el curso completo.
        for (Estudiante estudiante : estudiantes) {
            if (!estudiante.tieneNotas()) {
                System.out.println("Primero ingresa las notas de los tres estudiantes.");
                return;
            }
        }

        double mejorPromedio = estudiantes[0].calcProm();
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.calcProm() > mejorPromedio) {
                mejorPromedio = estudiante.getPromedio();
            }
        }

        System.out.println("Estudiante(s) con el mejor promedio:");
        for (Estudiante estudiante : estudiantes) {
            // La tolerancia evita diferencias diminutas al operar con decimales.
            if (Math.abs(estudiante.getPromedio() - mejorPromedio) < 0.000001) {
                System.out.printf("%s | Matrícula: %s | Promedio: %.2f%n",
                        estudiante.getNombre(), estudiante.getMatricula(), estudiante.getPromedio());
            }
        }
    }

    private String leerMatricula(int indiceActual) {
        while (true) {
            String matricula = leerTexto("Matrícula: ");
            boolean repetida = false;
            for (int indice = 0; indice < estudiantes.length; indice++) {
                if (indice != indiceActual && estudiantes[indice] != null) {
                    if (estudiantes[indice].getMatricula().equalsIgnoreCase(matricula)) {
                        repetida = true;
                    }
                }
            }
            if (!repetida) {
                return matricula;
            }
            System.out.println("Esa matrícula ya pertenece a otro estudiante.");
        }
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
