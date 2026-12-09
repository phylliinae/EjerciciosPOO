package UrgenciasMedicas;

import java.util.ArrayList;

public class SeleccionPorNiveles implements EstrategiaSeleccion {
    @Override
    public Paciente seleccionarPaciente(ArrayList<Paciente> pacientes) {
        // Otra forma de aplicar las mismas reglas: revisar un nivel a la vez.
        for (int nivel = 1; nivel <= 4; nivel++) {
            Paciente seleccionado = null;
            for (Paciente paciente : pacientes) {
                if (paciente.getPrioridad() == nivel) {
                    if (seleccionado == null) {
                        seleccionado = paciente;
                    } else if (paciente.getTurnoLlegada() < seleccionado.getTurnoLlegada()) {
                        seleccionado = paciente;
                    }
                }
            }
            if (seleccionado != null) {
                return seleccionado;
            }
        }
        return null;
    }
}
