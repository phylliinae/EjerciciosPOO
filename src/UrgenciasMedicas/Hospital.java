package UrgenciasMedicas;

import java.util.ArrayList;

public class Hospital {
    private ArrayList<Medico> medicos;
    private ArrayList<Paciente> pacientes;
    private ArrayList<Paciente> pacientesEnEspera;
    private ArrayList<Atencion> atencionesEnCurso;
    private ArrayList<Atencion> historial;
    private int turnoActual;

    public Hospital() {
        medicos = new ArrayList<>();
        medicos.add(new MedicoGeneral("G1", "Laura Pérez"));
        medicos.add(new MedicoGeneral("G2", "Diego Soto"));
        medicos.add(new MedicoEspecialista("E1", "Carolina Rojas", "Urgencias"));
        pacientes = new ArrayList<>();
        pacientesEnEspera = new ArrayList<>();
        atencionesEnCurso = new ArrayList<>();
        historial = new ArrayList<>();
        turnoActual = 0;
    }
    public int getTurnoActual() {
        return turnoActual;
    }
    public ArrayList<Medico> listarMedicos() {
        return new ArrayList<>(medicos);
    }
    public ArrayList<Paciente> listarPacientesEnEspera() {
        return new ArrayList<>(pacientesEnEspera);
    }
    public ArrayList<Paciente> listarEsperaOrdenada() {
        ArrayList<Paciente> pendientes = listarPacientesEnEspera();
        ArrayList<Paciente> ordenados = new ArrayList<>();
        EstrategiaSeleccion estrategia = new SeleccionPorPrioridad();
        while (!pendientes.isEmpty()) {
            Paciente paciente = estrategia.seleccionarPaciente(pendientes);
            ordenados.add(paciente);
            pendientes.remove(paciente);
        }
        return ordenados;
    }
    public ArrayList<Atencion> listarAtencionesEnCurso() {
        return new ArrayList<>(atencionesEnCurso);
    }
    public ArrayList<Atencion> listarHistorial() {
        return new ArrayList<>(historial);
    }
    public Paciente buscarPaciente(String identificador) {
        if (identificador == null) {
            return null;
        }
        for (Paciente paciente : pacientes) {
            if (paciente.getIdentificador().trim().equalsIgnoreCase(identificador.trim())) {
                return paciente;
            }
        }
        return null;
    }
    public boolean registrarPaciente(Paciente paciente) {
        if (paciente == null) {
            return false;
        }
        if (textoVacio(paciente.getIdentificador())) {
            return false;
        }
        if (textoVacio(paciente.getNombre())) {
            return false;
        }
        if (textoVacio(paciente.getMotivoConsulta())) {
            return false;
        }
        if (buscarPaciente(paciente.getIdentificador()) != null) {
            return false;
        }
        if (paciente.getEdad() < 0 || paciente.getEdad() > 120) {
            return false;
        }
        if (paciente.getPrioridad() < 1 || paciente.getPrioridad() > 4) {
            return false;
        }
        if (paciente.getTurnoLlegada() != turnoActual) {
            return false;
        }
        pacientes.add(paciente);
        pacientesEnEspera.add(paciente);
        return true;
    }
    private boolean textoVacio(String texto) {
        if (texto == null) {
            return true;
        }
        return texto.isBlank();
    }
    public boolean hayMedicosDisponibles() {
        for (Medico medico : medicos) {
            if (medico.estaDisponible()) {
                return true;
            }
        }
        return false;
    }
    Atencion iniciarAtencion(Paciente paciente, Medico medico) {
        if (!pacientesEnEspera.contains(paciente)) {
            return null;
        }
        if (!medicos.contains(medico)) {
            return null;
        }
        if (!medico.estaDisponible()) {
            return null;
        }
        if (!medico.puedeAtender(paciente)) {
            return null;
        }
        medico.ocupar();
        Atencion atencion = new Atencion(paciente, medico, turnoActual);
        pacientesEnEspera.remove(paciente);
        atencionesEnCurso.add(atencion);
        return atencion;
    }
    public ArrayList<Atencion> avanzarTurno() {
        turnoActual++;
        ArrayList<Atencion> finalizadas = new ArrayList<>();
        for (Atencion atencion : atencionesEnCurso) {
            atencion.avanzarTurno(turnoActual);
            if (atencion.estaFinalizada()) {
                atencion.getMedico().liberar();
                historial.add(atencion);
                finalizadas.add(atencion);
            }
        }
        // Se retiran después del recorrido para no modificar la lista al recorrerla.
        for (Atencion atencion : finalizadas) {
            atencionesEnCurso.remove(atencion);
        }
        return finalizadas;
    }
    public int contarPacientes() {
        return pacientes.size();
    }
    public int contarFinalizadasPorMedico(Medico medico) {
        int cantidad = 0;
        for (Atencion atencion : historial) {
            if (atencion.getMedico() == medico) {
                cantidad++;
            }
        }
        return cantidad;
    }
    public int contarPacientesPorPrioridad(int prioridad) {
        int cantidad = 0;
        for (Paciente paciente : pacientes) {
            if (paciente.getPrioridad() == prioridad) {
                cantidad++;
            }
        }
        return cantidad;
    }
    public double calcularPromedioEspera() {
        int cantidad = atencionesEnCurso.size() + historial.size();
        if (cantidad == 0) {
            return 0;
        }
        long suma = 0;
        for (Atencion atencion : atencionesEnCurso) {
            suma += atencion.calcularTiempoEspera();
        }
        for (Atencion atencion : historial) {
            suma += atencion.calcularTiempoEspera();
        }
        return (double) suma / cantidad;
    }
}
