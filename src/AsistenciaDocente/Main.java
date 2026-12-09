package AsistenciaDocente;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private final Scanner entrada;
    private final SistemaAsistencia sistema = new SistemaAsistencia();

    private Main(Scanner entrada) {
        this.entrada = entrada;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Main programa = new Main(scanner);
            programa.ejecutar();
        }
    }

    private void ejecutar() {
        while (true) {
            mostrarMenu();
            try {
                String opcion = leer("Selecciona una opción: ");
                switch (opcion) {
                    case "1":
                        registrarProfesor();
                        break;
                    case "2":
                        registrarAsignatura();
                        break;
                    case "3":
                        registrarSesion();
                        break;
                    case "4":
                        registrarAsistencia();
                        break;
                    case "5":
                        registrarSustitucion();
                        break;
                    case "6":
                        cancelarSesion();
                        break;
                    case "7":
                        mostrarRegistros();
                        break;
                    case "8":
                        System.out.println(sistema.generarEstadisticas(leer("Identificador del profesor: ")));
                        break;
                    case "0":
                        System.out.println("Fin del programa.");
                        return;
                    default:
                        System.out.println("Opción inválida.");
                        break;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Usa una fecha válida con formato AAAA-MM-DD y horarios HH:mm.");
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número entero para los minutos de atraso.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            } catch (NoSuchElementException e) {
                return;
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n=== Asistencia docente universitaria ===");
        System.out.println("1. Registrar profesor");
        System.out.println("2. Registrar asignatura");
        System.out.println("3. Registrar sesión");
        System.out.println("4. Registrar asistencia");
        System.out.println("5. Registrar sustitución");
        System.out.println("6. Cancelar sesión");
        System.out.println("7. Listar profesores, asignaturas y sesiones");
        System.out.println("8. Consultar estadísticas de un profesor");
        System.out.println("0. Salir");
    }

    private void registrarProfesor() {
        String id = leer("Identificador del profesor: ");
        String nombre = leer("Nombre completo: ");
        sistema.registrarProfesor(id, nombre);
        System.out.println("Profesor registrado.");
    }

    private void registrarAsignatura() {
        String codigo = leer("Código de la asignatura: ");
        String nombre = leer("Nombre de la asignatura: ");
        sistema.registrarAsignatura(codigo, nombre);
        System.out.println("Asignatura registrada.");
    }

    private void registrarSesion() {
        String id = leer("Identificador de la sesión: ");
        String asignatura = leer("Código de la asignatura: ");
        LocalDate fecha = LocalDate.parse(leer("Fecha (AAAA-MM-DD): "));
        LocalTime inicio = LocalTime.parse(leer("Hora de inicio (HH:mm): "));
        LocalTime termino = LocalTime.parse(leer("Hora de término (HH:mm): "));
        String profesor = leer("Identificador del profesor original: ");
        sistema.registrarSesion(id, asignatura, fecha, inicio, termino, profesor);
        System.out.println("Sesión registrada. Su asistencia está pendiente.");
    }

    private void registrarAsistencia() {
        String id = leer("Identificador de la sesión: ");
        System.out.println("1. Asistió a tiempo");
        System.out.println("2. Llegó atrasado");
        System.out.println("3. Ausente sin sustitución");
        switch (leer("Resultado: ")) {
            case "1":
                sistema.registrarAsistencia(id, EstadoSesion.ASISTIO, 0);
                break;
            case "2":
                int minutos = Integer.parseInt(leer("Minutos de atraso: "));
                sistema.registrarAsistencia(id, EstadoSesion.ATRASADO, minutos);
                break;
            case "3":
                sistema.registrarAsistencia(id, EstadoSesion.AUSENTE, 0);
                break;
            default:
                throw new IllegalArgumentException("Resultado inválido.");
        }
        System.out.println("Asistencia registrada.");
    }

    private void registrarSustitucion() {
        String sesion = leer("Identificador de la sesión: ");
        String sustituto = leer("Identificador del profesor sustituto: ");
        String motivo = leer("Motivo de la sustitución: ");
        sistema.registrarSustitucion(sesion, sustituto, motivo);
        System.out.println("Sustitución registrada.");
    }

    private void cancelarSesion() {
        sistema.cancelarSesion(leer("Identificador de la sesión: "));
        System.out.println("Sesión cancelada.");
    }

    private void mostrarRegistros() {
        System.out.println("\nProfesores");
        for (Profesor profesor : sistema.listarProfesores()) {
            System.out.println(profesor.getId() + " | " + profesor.getNombre());
        }

        System.out.println("\nAsignaturas");
        for (Asignatura asignatura : sistema.listarAsignaturas()) {
            System.out.println(asignatura.getCodigo() + " | " + asignatura.getNombre());
        }

        System.out.println("\nSesiones");
        for (SesionClase sesion : sistema.listarSesiones()) {
            System.out.println(sesion.getId() + " | " + sesion.getAsignatura().getNombre()
                    + " | " + sesion.getFecha() + " " + sesion.getInicio() + "-" + sesion.getTermino()
                    + " | Profesor original: " + sesion.getProfesorOriginal().getNombre()
                    + " | " + sesion.getEstado());
            if (sesion.getEstado() == EstadoSesion.ATRASADO) {
                System.out.println("  Minutos de atraso: " + sesion.getMinutosAtraso());
            } else if (sesion.getEstado() == EstadoSesion.SUSTITUIDA) {
                Sustitucion sustitucion = sesion.getSustitucion();
                System.out.println("  Sustituto: " + sustitucion.getProfesorSustituto().getNombre()
                        + " | Motivo: " + sustitucion.getMotivo());
            }
        }
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }
}
