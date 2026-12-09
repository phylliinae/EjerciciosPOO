package UrgenciasMedicas;

public class MedicoGeneral extends Medico {
    public MedicoGeneral(String identificador, String nombre) {
        super(identificador, nombre);
    }
    @Override
    public boolean puedeAtender(Paciente paciente) {
        if (paciente == null) {
            return false;
        }
        return paciente.getPrioridad() >= 2 && paciente.getPrioridad() <= 4;
    }
    @Override
    public String getTipo() {
        return "General";
    }
}
