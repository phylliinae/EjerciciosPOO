package UrgenciasMedicas;

public class MedicoEspecialista extends Medico {
    private String especialidad;

    public MedicoEspecialista(String identificador, String nombre, String especialidad) {
        super(identificador, nombre);
        this.especialidad = especialidad;
    }
    public String getEspecialidad() {
        return especialidad;
    }
    @Override
    public boolean puedeAtender(Paciente paciente) {
        if (paciente == null) {
            return false;
        }
        return paciente.getPrioridad() >= 1 && paciente.getPrioridad() <= 4;
    }
    @Override
    public String getTipo() {
        return "Especialista en " + especialidad;
    }
}
