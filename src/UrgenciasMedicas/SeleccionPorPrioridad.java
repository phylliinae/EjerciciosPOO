package UrgenciasMedicas;

import java.util.ArrayList;

public class SeleccionPorPrioridad implements EstrategiaSeleccion {
    @Override
    public Paciente seleccionarPaciente(ArrayList<Paciente> pacientes) {
        if (pacientes.isEmpty()) {
            return null;
        }
        Paciente seleccionado = pacientes.get(0);
        for (Paciente paciente : pacientes) {
            if (paciente.tienePrioridadSobre(seleccionado)) {
                seleccionado = paciente;
            }
        }
        // En empate de prioridad y turno se conserva el primero registrado.
        return seleccionado;
    }
}
