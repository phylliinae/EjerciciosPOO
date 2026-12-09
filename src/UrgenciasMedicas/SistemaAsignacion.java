package UrgenciasMedicas;

import java.util.ArrayList;

public class SistemaAsignacion {
    public ArrayList<Atencion> asignarPacientes(Hospital hospital, EstrategiaSeleccion estrategia) {
        ArrayList<Atencion> nuevasAtenciones = new ArrayList<>();
        if (estrategia == null) {
            return nuevasAtenciones;
        }
        ArrayList<Paciente> pendientes = hospital.listarPacientesEnEspera();
        while (!pendientes.isEmpty()) {
            if (!hospital.hayMedicosDisponibles()) {
                break;
            }
            Paciente paciente = estrategia.seleccionarPaciente(pendientes);
            if (paciente == null) {
                break;
            }
            Medico medico = buscarMedicoCompatible(hospital.listarMedicos(), paciente);
            if (medico != null) {
                Atencion atencion = hospital.iniciarAtencion(paciente, medico);
                if (atencion != null) {
                    nuevasAtenciones.add(atencion);
                }
            }
            // Solo se retira de esta copia; si no pudo asignarse, sigue en espera.
            pendientes.remove(paciente);
        }
        return nuevasAtenciones;
    }
    private Medico buscarMedicoCompatible(ArrayList<Medico> medicos, Paciente paciente) {
        // Hospital registra G1, G2 y E1: se elige el primer médico libre compatible.
        for (Medico medico : medicos) {
            if (medico.estaDisponible()) {
                if (medico.puedeAtender(paciente)) {
                    return medico;
                }
            }
        }
        return null;
    }
}
