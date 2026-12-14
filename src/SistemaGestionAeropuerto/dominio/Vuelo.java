package SistemaGestionAeropuerto.dominio;

import java.util.ArrayList;

public class Vuelo {
    private String codigo;
    private String origen;
    private String destino;
    private Aeronave aeronave;
    private int turnoProgramado;
    private TipoOperacion tipoOperacion;
    private Prioridad prioridad;
    private EstadoVuelo estado;
    private ArrayList<RegistroEmbarque> embarques;
    private RecursoAeroportuario recursoSalida;
    private boolean cargaPreparada;
    private int turnoInicio;

    public Vuelo(String codigo, String origen, String destino, Aeronave aeronave,
                 int turnoProgramado, TipoOperacion tipoOperacion) {
        this.codigo = codigo;
        this.origen = origen;
        this.destino = destino;
        this.aeronave = aeronave;
        this.turnoProgramado = turnoProgramado;
        this.tipoOperacion = tipoOperacion;
        prioridad = Prioridad.DESPEGUE;
        if (tipoOperacion == TipoOperacion.LLEGADA) { prioridad = Prioridad.ATERRIZAJE; }
        estado = EstadoVuelo.PROGRAMADO;
        embarques = new ArrayList<RegistroEmbarque>();
        turnoInicio = -1;
    }
    public String getCodigo() { return codigo; }
    public Aeronave getAeronave() { return aeronave; }
    public int getTurnoProgramado() { return turnoProgramado; }
    public TipoOperacion getTipoOperacion() { return tipoOperacion; }
    public Prioridad getPrioridad() { return prioridad; }
    public EstadoVuelo getEstado() { return estado; }
    public int getTurnoInicio() { return turnoInicio; }
    public RecursoAeroportuario getRecursoSalida() { return recursoSalida; }
    public int getCantidadPasajeros() { return embarques.size(); }
    public boolean estaActivo() { return estado != EstadoVuelo.FINALIZADO && estado != EstadoVuelo.CANCELADO; }
    public boolean sePuedeModificar() { return estaActivo() && estado != EstadoVuelo.EN_OPERACION; }
    public boolean estaPendiente(int turno) {
        return sePuedeModificar() && (turnoProgramado <= turno || prioridad == Prioridad.EMERGENCIA);
    }
    public void actualizarEstado(EstadoVuelo estado) { this.estado = estado; }
    public void asignarRecursoSalida(RecursoAeroportuario recurso) { recursoSalida = recurso; }

    public boolean registrarPasajero(Pasajero pasajero) {
        if (!sePuedeModificar() || tipoOperacion != TipoOperacion.SALIDA || !aeronave.permitePasajeros()) { return false; }
        if (embarques.size() >= aeronave.getCapacidadPasajeros()) { return false; }
        for (RegistroEmbarque registro : embarques) {
            if (registro.getPasajero().getDocumento().equalsIgnoreCase(pasajero.getDocumento())) { return false; }
        }
        // Composición: el vuelo crea sus propios registros de embarque.
        embarques.add(new RegistroEmbarque(pasajero));
        return true;
    }
    public boolean embarcarPasajero(String documento) {
        if (!sePuedeModificar() || recursoSalida == null) { return false; }
        for (RegistroEmbarque registro : embarques) {
            if (registro.getPasajero().getDocumento().equalsIgnoreCase(documento)) {
                return registro.embarcar();
            }
        }
        return false;
    }
    public boolean confirmarCarga() {
        if (!sePuedeModificar() || tipoOperacion != TipoOperacion.SALIDA || aeronave.permitePasajeros()) { return false; }
        cargaPreparada = true;
        return true;
    }
    public boolean estaPreparado() {
        if (tipoOperacion == TipoOperacion.LLEGADA) { return true; }
        if (recursoSalida == null || !recursoSalida.estaHabilitado()) { return false; }
        if (!aeronave.permitePasajeros()) { return cargaPreparada; }
        for (RegistroEmbarque registro : embarques) {
            if (!registro.estaEmbarcado()) { return false; }
        }
        return true;
    }
    public boolean declararEmergencia() {
        if (!sePuedeModificar() || tipoOperacion != TipoOperacion.LLEGADA) { return false; }
        prioridad = Prioridad.EMERGENCIA;
        return true;
    }
    public void iniciarOperacion(int turno) {
        turnoInicio = turno;
        estado = EstadoVuelo.EN_OPERACION;
    }
    public int calcularRetraso(int turnoActual) {
        if (estado == EstadoVuelo.CANCELADO) { return 0; }
        if (turnoInicio >= 0) { return Math.max(0, turnoInicio - turnoProgramado); }
        return Math.max(0, turnoActual - turnoProgramado);
    }
    public ArrayList<String> obtenerDetallePasajeros() {
        ArrayList<String> detalles = new ArrayList<String>();
        for (RegistroEmbarque registro : embarques) {
            detalles.add(registro.getPasajero().getDocumento() + " | " + registro.getPasajero().getNombre()
                + " | Embarcado: " + registro.estaEmbarcado());
        }
        return detalles;
    }
    public String obtenerInformacion(int turnoActual) {
        String recurso = "Sin recurso de salida";
        if (recursoSalida != null) { recurso = recursoSalida.getCodigo(); }
        return codigo + " | " + origen + " -> " + destino + " | " + aeronave.getMatricula()
            + " | " + tipoOperacion + " | " + prioridad + " | " + estado
            + " | Programado: " + turnoProgramado + " | Inicio: " + turnoInicio
            + " | Retraso: " + calcularRetraso(turnoActual) + " | " + recurso
            + " | Pasajeros: " + embarques.size() + " | Carga preparada: " + cargaPreparada;
    }
}
