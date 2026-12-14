package SistemaGestionAeropuerto.logica;

import java.util.ArrayList;
import SistemaGestionAeropuerto.dominio.*;

public class Aeropuerto {
    private ArrayList<Aeronave> aeronaves;
    private ArrayList<Vuelo> vuelos;
    private ArrayList<Pasajero> pasajeros;
    private ArrayList<RecursoAeroportuario> recursosSalida;
    private ArrayList<Pista> pistas;
    private ArrayList<SolicitudOperacion> solicitudes;
    private ArrayList<String> acontecimientos;
    private int turnoActual;
    private int siguienteSolicitud;

    public Aeropuerto() {
        aeronaves = new ArrayList<Aeronave>();
        vuelos = new ArrayList<Vuelo>();
        pasajeros = new ArrayList<Pasajero>();
        recursosSalida = new ArrayList<RecursoAeroportuario>();
        pistas = new ArrayList<Pista>();
        solicitudes = new ArrayList<SolicitudOperacion>();
        acontecimientos = new ArrayList<String>();
        turnoActual = 0;
        siguienteSolicitud = 1;
    }
    public int getTurnoActual() { return turnoActual; }
    // Las copias impiden que quien consulta agregue o quite elementos de las listas internas.
    public ArrayList<Aeronave> getAeronaves() { return new ArrayList<Aeronave>(aeronaves); }
    public ArrayList<Vuelo> getVuelos() { return new ArrayList<Vuelo>(vuelos); }
    public ArrayList<Pista> getPistas() { return new ArrayList<Pista>(pistas); }
    public ArrayList<RecursoAeroportuario> getRecursosSalida() { return new ArrayList<RecursoAeroportuario>(recursosSalida); }
    public ArrayList<String> getAcontecimientos() { return new ArrayList<String>(acontecimientos); }
    private void registrarAcontecimiento(String texto) { acontecimientos.add("[Turno " + turnoActual + "] " + texto); }

    public Aeronave buscarAeronave(String matricula) {
        for (Aeronave aeronave : aeronaves) {
            if (aeronave.getMatricula().equalsIgnoreCase(matricula)) { return aeronave; }
        }
        return null;
    }
    public Vuelo buscarVuelo(String codigo) {
        for (Vuelo vuelo : vuelos) {
            if (vuelo.getCodigo().equalsIgnoreCase(codigo)) { return vuelo; }
        }
        return null;
    }
    public RecursoAeroportuario buscarRecurso(String codigo) {
        for (RecursoAeroportuario recurso : recursosSalida) {
            if (recurso.getCodigo().equalsIgnoreCase(codigo)) { return recurso; }
        }
        for (Pista pista : pistas) {
            if (pista.getCodigo().equalsIgnoreCase(codigo)) { return pista; }
        }
        return null;
    }
    public String registrarAeronave(Aeronave aeronave) {
        if (buscarAeronave(aeronave.getMatricula()) != null) { return "Ya existe esa matrícula."; }
        if (aeronave.getCapacidadPasajeros() <= 0 && aeronave.getCapacidadCarga() <= 0) {
            return "La capacidad debe ser positiva.";
        }
        aeronaves.add(aeronave);
        return "Aeronave registrada.";
    }
    public String registrarVuelo(String codigo, String origen, String destino, String matricula,
                                 int turno, TipoOperacion tipo) {
        if (buscarVuelo(codigo) != null) { return "Ya existe ese código de vuelo."; }
        Aeronave aeronave = buscarAeronave(matricula);
        if (aeronave == null) { return "Aeronave no encontrada."; }
        if (turno < 0) { return "El turno no puede ser negativo."; }
        if (origen.equalsIgnoreCase(destino)) { return "Origen y destino deben ser diferentes."; }
        for (Vuelo vuelo : vuelos) {
            if (vuelo.getAeronave() == aeronave && vuelo.estaActivo()) {
                return "La aeronave ya tiene un vuelo activo.";
            }
        }
        vuelos.add(new Vuelo(codigo, origen, destino, aeronave, turno, tipo));
        return "Vuelo registrado.";
    }
    public String registrarPuerta(PuertaEmbarque puerta) { return registrarRecursoSalida(puerta); }
    public String registrarTerminal(TerminalCarga terminal) { return registrarRecursoSalida(terminal); }
    private String registrarRecursoSalida(RecursoAeroportuario recurso) {
        if (buscarRecurso(recurso.getCodigo()) != null) { return "Ya existe ese código de recurso."; }
        recursosSalida.add(recurso);
        return "Recurso registrado.";
    }
    public String registrarPista(Pista pista) {
        if (buscarRecurso(pista.getCodigo()) != null) { return "Ya existe ese código de recurso."; }
        pistas.add(pista);
        return "Pista registrada.";
    }
    public String registrarPasajero(String codigoVuelo, String documento, String nombre) {
        Vuelo vuelo = buscarVuelo(codigoVuelo);
        if (vuelo == null) { return "Vuelo no encontrado."; }
        Pasajero pasajero = null;
        for (Pasajero existente : pasajeros) {
            if (existente.getDocumento().equalsIgnoreCase(documento)) { pasajero = existente; }
        }
        if (pasajero != null && !pasajero.getNombre().equalsIgnoreCase(nombre)) {
            return "Ese documento ya está registrado con otro nombre.";
        }
        boolean nuevo = pasajero == null;
        if (nuevo) { pasajero = new Pasajero(documento, nombre); }
        if (!vuelo.registrarPasajero(pasajero)) {
            return "Registro rechazado: verifica salida de pasajeros, estado, cupo y documento duplicado.";
        }
        if (nuevo) { pasajeros.add(pasajero); }
        // Si estaba listo para despegar, el nuevo pasajero debe embarcar primero.
        quitarSolicitud(vuelo);
        if (vuelo.getRecursoSalida() != null) { vuelo.actualizarEstado(EstadoVuelo.ESPERANDO_PREPARACION); }
        return "Pasajero registrado en " + codigoVuelo + ".";
    }
    public String embarcarPasajero(String codigoVuelo, String documento) {
        Vuelo vuelo = buscarVuelo(codigoVuelo);
        if (vuelo == null) { return "Vuelo no encontrado."; }
        if (!vuelo.embarcarPasajero(documento)) {
            return "No se pudo embarcar: verifica puerta asignada, pasajero registrado, estado y embarque previo.";
        }
        prepararVuelos();
        return "Pasajero embarcado.";
    }
    public String prepararCarga(String codigoVuelo) {
        Vuelo vuelo = buscarVuelo(codigoVuelo);
        if (vuelo == null) { return "Vuelo no encontrado."; }
        if (!vuelo.confirmarCarga()) { return "Solo se prepara carga de una salida de carga pendiente."; }
        prepararVuelos();
        return "Carga preparada.";
    }
    private void quitarSolicitud(Vuelo vuelo) {
        for (int indice = solicitudes.size() - 1; indice >= 0; indice--) {
            if (solicitudes.get(indice).getVuelo() == vuelo) { solicitudes.remove(indice); }
        }
    }
    private void solicitarPista(Vuelo vuelo) {
        for (SolicitudOperacion solicitud : solicitudes) {
            if (solicitud.getVuelo() == vuelo) { return; }
        }
        solicitudes.add(new SolicitudOperacion(vuelo, siguienteSolicitud));
        siguienteSolicitud++;
        registrarAcontecimiento("Solicitud de pista: " + vuelo.getCodigo() + " (" + vuelo.getPrioridad() + ").");
    }
    private void asignarRecursoSalida(Vuelo vuelo) {
        for (RecursoAeroportuario recurso : recursosSalida) {
            // Polimorfismo: puerta y terminal aplican sus propias compatibilidades.
            if (recurso.asignar(vuelo)) {
                vuelo.asignarRecursoSalida(recurso);
                registrarAcontecimiento("Recurso " + recurso.getCodigo() + " asignado a " + vuelo.getCodigo() + ".");
                return;
            }
        }
    }
    private void prepararVuelos() {
        for (Vuelo vuelo : vuelos) {
            if (vuelo.estaPendiente(turnoActual)) {
                if (vuelo.getTipoOperacion() == TipoOperacion.SALIDA && vuelo.getRecursoSalida() == null) {
                    asignarRecursoSalida(vuelo);
                }
                if (vuelo.getTipoOperacion() == TipoOperacion.SALIDA && vuelo.getRecursoSalida() == null) {
                    vuelo.actualizarEstado(EstadoVuelo.ESPERANDO_RECURSO);
                    quitarSolicitud(vuelo);
                } else if (!vuelo.estaPreparado()) {
                    vuelo.actualizarEstado(EstadoVuelo.ESPERANDO_PREPARACION);
                    quitarSolicitud(vuelo);
                } else {
                    vuelo.actualizarEstado(EstadoVuelo.ESPERANDO_PISTA);
                    solicitarPista(vuelo);
                }
            }
        }
    }
    private void ordenarSolicitudes() {
        // Ordenación por selección: prioridad, turno programado y orden de solicitud.
        for (int inicio = 0; inicio < solicitudes.size(); inicio++) {
            int mejor = inicio;
            for (int indice = inicio + 1; indice < solicitudes.size(); indice++) {
                if (solicitudes.get(indice).tienePrioridadSobre(solicitudes.get(mejor))) { mejor = indice; }
            }
            SolicitudOperacion temporal = solicitudes.get(inicio);
            solicitudes.set(inicio, solicitudes.get(mejor));
            solicitudes.set(mejor, temporal);
        }
    }
    private Pista elegirPista(Aeronave aeronave) {
        // Preferir una corta para privados conserva las largas para los demás.
        for (Pista pista : pistas) {
            if (!pista.esLarga() && pista.estaDisponible() && pista.esCompatible(aeronave)) { return pista; }
        }
        for (Pista pista : pistas) {
            if (pista.estaDisponible() && pista.esCompatible(aeronave)) { return pista; }
        }
        return null;
    }
    private void asignarPistas() {
        ordenarSolicitudes();
        int indice = 0;
        while (indice < solicitudes.size()) {
            Vuelo vuelo = solicitudes.get(indice).getVuelo();
            Pista pista = elegirPista(vuelo.getAeronave());
            if (pista != null) {
                pista.asignar(vuelo);
                vuelo.iniciarOperacion(turnoActual);
                solicitudes.remove(indice);
                registrarAcontecimiento("INICIA " + vuelo.getCodigo() + " en " + pista.getCodigo()
                    + " | " + vuelo.getPrioridad() + " | Retraso: " + vuelo.calcularRetraso(turnoActual));
            } else {
                // No bloquear la cola: otra solicitud puede usar una pista corta libre.
                indice++;
            }
        }
    }
    private void liberarRecursoSalida(Vuelo vuelo) {
        RecursoAeroportuario recurso = vuelo.getRecursoSalida();
        if (recurso != null) {
            recurso.liberar();
            vuelo.asignarRecursoSalida(null);
        }
    }
    public void avanzarTurno() {
        turnoActual++;
        registrarAcontecimiento("Comienza el turno.");
        for (Pista pista : pistas) {
            Vuelo vuelo = pista.getVueloAsignado();
            if (vuelo != null && vuelo.getTurnoInicio() < turnoActual) {
                vuelo.actualizarEstado(EstadoVuelo.FINALIZADO);
                pista.registrarOperacionFinalizada();
                pista.liberar();
                liberarRecursoSalida(vuelo);
                registrarAcontecimiento("FINALIZA " + vuelo.getCodigo() + "; pista " + pista.getCodigo() + " liberada.");
            }
        }
        prepararVuelos();
        asignarPistas();
        for (Vuelo vuelo : vuelos) {
            if (vuelo.estaActivo() && vuelo.getEstado() != EstadoVuelo.EN_OPERACION) {
                if (vuelo.estaPendiente(turnoActual)) {
                    registrarAcontecimiento("Espera " + vuelo.getCodigo() + ": " + vuelo.getEstado()
                        + " | Retraso acumulado: " + vuelo.calcularRetraso(turnoActual));
                }
            }
        }
    }
    public String declararEmergencia(String codigo) {
        Vuelo vuelo = buscarVuelo(codigo);
        if (vuelo == null) { return "Vuelo no encontrado."; }
        if (!vuelo.declararEmergencia()) { return "Solo se declara emergencia en una llegada pendiente."; }
        registrarAcontecimiento("EMERGENCIA declarada para " + codigo + ".");
        prepararVuelos();
        // Atención inmediata en el turno actual, solo si existe una pista libre.
        asignarPistas();
        return "Emergencia registrada; ninguna operación en curso fue interrumpida.";
    }
    public String cancelarVuelo(String codigo) {
        Vuelo vuelo = buscarVuelo(codigo);
        if (vuelo == null) { return "Vuelo no encontrado."; }
        if (!vuelo.sePuedeModificar()) { return "No se puede cancelar un vuelo en operación, finalizado o ya cancelado."; }
        quitarSolicitud(vuelo);
        liberarRecursoSalida(vuelo);
        vuelo.actualizarEstado(EstadoVuelo.CANCELADO);
        registrarAcontecimiento("CANCELADO " + codigo + ".");
        prepararVuelos();
        return "Vuelo cancelado y recursos liberados.";
    }
    public String cambiarDisponibilidad(String codigo, boolean habilitado) {
        RecursoAeroportuario recurso = buscarRecurso(codigo);
        if (recurso == null) { return "Recurso no encontrado."; }
        if (!recurso.cambiarDisponibilidad(habilitado)) {
            return "No se puede deshabilitar un recurso con una operación en curso.";
        }
        Vuelo afectado = recurso.getVueloAsignado();
        if (!habilitado && afectado != null) {
            quitarSolicitud(afectado);
            liberarRecursoSalida(afectado);
            registrarAcontecimiento("El vuelo " + afectado.getCodigo() + " necesita reasignación.");
        }
        registrarAcontecimiento("Recurso " + codigo + " habilitado: " + habilitado + ".");
        prepararVuelos();
        return "Disponibilidad actualizada.";
    }
}
