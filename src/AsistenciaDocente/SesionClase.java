package AsistenciaDocente;

import java.time.LocalDate;
import java.time.LocalTime;

public class SesionClase {
    private final String id;
    private final Asignatura asignatura;
    private final LocalDate fecha;
    private final LocalTime inicio;
    private final LocalTime termino;
    private final Profesor profesorOriginal;
    private EstadoSesion estado = EstadoSesion.PENDIENTE;
    private int minutosAtraso;
    private Sustitucion sustitucion;

    SesionClase(String id, Asignatura asignatura, LocalDate fecha, LocalTime inicio,
                LocalTime termino, Profesor profesorOriginal) {
        if (fecha == null || inicio == null || termino == null) {
            throw new IllegalArgumentException("La fecha y el horario son obligatorios.");
        }
        if (!termino.isAfter(inicio)) {
            throw new IllegalArgumentException("La hora de término debe ser posterior al inicio.");
        }
        this.id = id;
        this.asignatura = asignatura;
        this.fecha = fecha;
        this.inicio = inicio;
        this.termino = termino;
        this.profesorOriginal = profesorOriginal;
    }

    public String getId() {
        return id;
    }

    public Asignatura getAsignatura() {
        return asignatura;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getInicio() {
        return inicio;
    }

    public LocalTime getTermino() {
        return termino;
    }

    public Profesor getProfesorOriginal() {
        return profesorOriginal;
    }

    public EstadoSesion getEstado() {
        return estado;
    }

    public int getMinutosAtraso() {
        return minutosAtraso;
    }

    public Sustitucion getSustitucion() {
        return sustitucion;
    }

    void registrarAsistencia(EstadoSesion resultado, int minutos) {
        verificarPendiente();
        if (resultado != EstadoSesion.ASISTIO && resultado != EstadoSesion.ATRASADO
                && resultado != EstadoSesion.AUSENTE) {
            throw new IllegalArgumentException("Selecciona un resultado de asistencia válido.");
        }
        if (resultado == EstadoSesion.ATRASADO && minutos <= 0) {
            throw new IllegalArgumentException("Los minutos de atraso deben ser mayores que cero.");
        }
        if (resultado != EstadoSesion.ATRASADO && minutos != 0) {
            throw new IllegalArgumentException("Los minutos solo se registran cuando hay atraso.");
        }
        minutosAtraso = minutos;
        estado = resultado;
    }

    void registrarSustitucion(Profesor sustituto, String motivo) {
        verificarPendiente();
        sustitucion = new Sustitucion(profesorOriginal, sustituto, motivo);
        estado = EstadoSesion.SUSTITUIDA;
    }

    void cancelar() {
        verificarPendiente();
        estado = EstadoSesion.CANCELADA;
    }

    private void verificarPendiente() {
        if (estado != EstadoSesion.PENDIENTE) {
            throw new IllegalStateException("La sesión ya tiene un resultado definitivo.");
        }
    }
}
