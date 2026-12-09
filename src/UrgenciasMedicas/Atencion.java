package UrgenciasMedicas;

import java.util.ArrayList;

public class Atencion {
    private Paciente paciente;
    private Medico medico;
    private int turnoInicio;
    private int turnoFin;
    private int turnosRestantes;
    private int ultimoTurnoRegistrado;
    private ArrayList<RegistroSeguimiento> seguimiento;

    Atencion(Paciente paciente, Medico medico, int turnoInicio) {
        this.paciente = paciente;
        this.medico = medico;
        this.turnoInicio = turnoInicio;
        turnoFin = -1;
        turnosRestantes = paciente.getDuracionAtencion();
        ultimoTurnoRegistrado = turnoInicio;
        seguimiento = new ArrayList<>();
        seguimiento.add(new RegistroSeguimiento(turnoInicio, turnosRestantes, "Inicio de atención"));
    }
    public Paciente getPaciente() {
        return paciente;
    }
    public Medico getMedico() {
        return medico;
    }
    public int getTurnoInicio() {
        return turnoInicio;
    }
    public int getTurnoFin() {
        return turnoFin;
    }
    public int getTurnosRestantes() {
        return turnosRestantes;
    }
    public int calcularTiempoEspera() {
        return turnoInicio - paciente.getTurnoLlegada();
    }
    public boolean estaFinalizada() {
        return turnosRestantes == 0;
    }
    public ArrayList<RegistroSeguimiento> listarSeguimiento() {
        return new ArrayList<>(seguimiento);
    }
    boolean avanzarTurno(int turnoActual) {
        if (estaFinalizada()) {
            return false;
        }
        // Evita descontar dos veces o descontar en el turno del inicio.
        if (turnoActual != ultimoTurnoRegistrado + 1) {
            return false;
        }
        turnosRestantes--;
        ultimoTurnoRegistrado = turnoActual;
        String descripcion = "Atención en curso";
        if (estaFinalizada()) {
            turnoFin = turnoActual;
            descripcion = "Atención finalizada";
        }
        seguimiento.add(new RegistroSeguimiento(turnoActual, turnosRestantes, descripcion));
        return true;
    }
}
