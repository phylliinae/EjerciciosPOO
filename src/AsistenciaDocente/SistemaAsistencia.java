package AsistenciaDocente;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class SistemaAsistencia {
    private final ArrayList<Profesor> profesores = new ArrayList<>();
    private final ArrayList<Asignatura> asignaturas = new ArrayList<>();
    private final ArrayList<SesionClase> sesiones = new ArrayList<>();

    public void registrarProfesor(String id, String nombre) {
        id = validarTexto(id, "El identificador del profesor");
        nombre = validarTexto(nombre, "El nombre del profesor");
        if (buscarProfesor(id) != null) {
            throw new IllegalArgumentException("Ya existe un profesor con ese identificador.");
        }
        profesores.add(new Profesor(id, nombre));
    }

    public void registrarAsignatura(String codigo, String nombre) {
        codigo = validarTexto(codigo, "El código de la asignatura");
        nombre = validarTexto(nombre, "El nombre de la asignatura");
        if (buscarAsignatura(codigo) != null) {
            throw new IllegalArgumentException("Ya existe una asignatura con ese código.");
        }
        asignaturas.add(new Asignatura(codigo, nombre));
    }

    public void registrarSesion(String id, String codigoAsignatura, LocalDate fecha,
                                LocalTime inicio, LocalTime termino, String idProfesor) {
        id = validarTexto(id, "El identificador de la sesión");
        if (buscarSesion(id) != null) {
            throw new IllegalArgumentException("Ya existe una sesión con ese identificador.");
        }
        Asignatura asignatura = buscarAsignatura(validarTexto(codigoAsignatura, "El código de la asignatura"));
        if (asignatura == null) {
            throw new IllegalArgumentException("La asignatura indicada no está registrada.");
        }
        Profesor profesor = obtenerProfesor(idProfesor);
        sesiones.add(new SesionClase(id, asignatura, fecha, inicio, termino, profesor));
    }

    public void registrarAsistencia(String idSesion, EstadoSesion estado, int minutosAtraso) {
        obtenerSesion(idSesion).registrarAsistencia(estado, minutosAtraso);
    }

    public void registrarSustitucion(String idSesion, String idSustituto, String motivo) {
        SesionClase sesion = obtenerSesion(idSesion);
        Profesor sustituto = obtenerProfesor(idSustituto);
        sesion.registrarSustitucion(sustituto, motivo);
    }

    public void cancelarSesion(String idSesion) {
        obtenerSesion(idSesion).cancelar();
    }

    public ArrayList<Profesor> listarProfesores() {
        return new ArrayList<>(profesores);
    }

    public ArrayList<Asignatura> listarAsignaturas() {
        return new ArrayList<>(asignaturas);
    }

    public ArrayList<SesionClase> listarSesiones() {
        return new ArrayList<>(sesiones);
    }

    public String generarEstadisticas(String idProfesor) {
        Profesor profesor = obtenerProfesor(idProfesor);
        int asignadas = 0;
        int asistidas = 0;
        int atrasos = 0;
        int ausenciasSinSustitucion = 0;
        int cubiertasPorSustitutos = 0;
        int realizadasComoSustituto = 0;
        int canceladas = 0;
        int pendientes = 0;

        for (SesionClase sesion : sesiones) {
            if (sesion.getProfesorOriginal() == profesor) {
                asignadas++;
                switch (sesion.getEstado()) {
                    case ASISTIO:
                        asistidas++;
                        break;
                    case ATRASADO:
                        asistidas++;
                        atrasos++;
                        break;
                    case AUSENTE:
                        ausenciasSinSustitucion++;
                        break;
                    case SUSTITUIDA:
                        cubiertasPorSustitutos++;
                        break;
                    case CANCELADA:
                        canceladas++;
                        break;
                    case PENDIENTE:
                        pendientes++;
                        break;
                }
            } else if (sesion.getEstado() == EstadoSesion.SUSTITUIDA
                    && sesion.getSustitucion().getProfesorSustituto() == profesor) {
                realizadasComoSustituto++;
            }
        }

        int ausencias = ausenciasSinSustitucion + cubiertasPorSustitutos;
        return "Estadísticas de " + profesor.getNombre() + " (" + profesor.getId() + ")\n"
                + "Clases asignadas: " + asignadas + "\n"
                + "Clases asistidas (incluye atrasos): " + asistidas + "\n"
                + "Atrasos: " + atrasos + "\n"
                + "Ausencias totales: " + ausencias + "\n"
                + "Ausencias sin sustitución: " + ausenciasSinSustitucion + "\n"
                + "Clases cubiertas por sustitutos: " + cubiertasPorSustitutos + "\n"
                + "Clases canceladas: " + canceladas + "\n"
                + "Clases pendientes: " + pendientes + "\n"
                + "Clases realizadas como sustituto: " + realizadasComoSustituto;
    }

    private Profesor obtenerProfesor(String id) {
        Profesor profesor = buscarProfesor(validarTexto(id, "El identificador del profesor"));
        if (profesor == null) {
            throw new IllegalArgumentException("El profesor indicado no está registrado.");
        }
        return profesor;
    }

    private SesionClase obtenerSesion(String id) {
        SesionClase sesion = buscarSesion(validarTexto(id, "El identificador de la sesión"));
        if (sesion == null) {
            throw new IllegalArgumentException("La sesión indicada no está registrada.");
        }
        return sesion;
    }

    private Profesor buscarProfesor(String id) {
        for (Profesor profesor : profesores) {
            if (profesor.getId().equalsIgnoreCase(id)) {
                return profesor;
            }
        }
        return null;
    }

    private Asignatura buscarAsignatura(String codigo) {
        for (Asignatura asignatura : asignaturas) {
            if (asignatura.getCodigo().equalsIgnoreCase(codigo)) {
                return asignatura;
            }
        }
        return null;
    }

    private SesionClase buscarSesion(String id) {
        for (SesionClase sesion : sesiones) {
            if (sesion.getId().equalsIgnoreCase(id)) {
                return sesion;
            }
        }
        return null;
    }

    private String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " es obligatorio.");
        }
        return valor.trim();
    }
}
