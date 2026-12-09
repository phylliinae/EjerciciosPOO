package AsistenciaDocente;

public class Sustitucion {
    private final Profesor profesorOriginal;
    private final Profesor profesorSustituto;
    private final String motivo;

    Sustitucion(Profesor profesorOriginal, Profesor profesorSustituto, String motivo) {
        if (profesorOriginal == profesorSustituto) {
            throw new IllegalArgumentException("El sustituto debe ser distinto del profesor original.");
        }
        if (motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("El motivo de la sustitución es obligatorio.");
        }
        this.profesorOriginal = profesorOriginal;
        this.profesorSustituto = profesorSustituto;
        this.motivo = motivo.trim();
    }

    public Profesor getProfesorOriginal() {
        return profesorOriginal;
    }

    public Profesor getProfesorSustituto() {
        return profesorSustituto;
    }

    public String getMotivo() {
        return motivo;
    }
}
