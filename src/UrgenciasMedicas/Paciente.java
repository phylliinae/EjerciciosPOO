package UrgenciasMedicas;

public class Paciente {
    private String identificador;
    private String nombre;
    private int edad;
    private String motivoConsulta;
    private int prioridad;
    private int turnoLlegada;

    public Paciente(String identificador, String nombre, int edad, String motivoConsulta,
                    int prioridad, int turnoLlegada) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.edad = edad;
        this.motivoConsulta = motivoConsulta;
        this.prioridad = prioridad;
        this.turnoLlegada = turnoLlegada;
    }
    public String getIdentificador() {
        return identificador;
    }
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    public String getMotivoConsulta() {
        return motivoConsulta;
    }
    public void setMotivoConsulta(String motivoConsulta) {
        if (motivoConsulta == null) {
            return;
        }
        if (!motivoConsulta.isBlank()) {
            this.motivoConsulta = motivoConsulta.trim();
        }
    }
    public int getPrioridad() {
        return prioridad;
    }
    public int getTurnoLlegada() {
        return turnoLlegada;
    }
    public String getNombrePrioridad() {
        switch (prioridad) {
            case 1: return "Crítico";
            case 2: return "Alto";
            case 3: return "Medio";
            case 4: return "Bajo";
            default: return "Prioridad inválida";
        }
    }
    public int getDuracionAtencion() {
        switch (prioridad) {
            case 1: return 4;
            case 2: return 3;
            case 3: return 2;
            case 4: return 1;
            default: return 0;
        }
    }
    public boolean tienePrioridadSobre(Paciente otro) {
        if (prioridad < otro.getPrioridad()) {
            return true;
        }
        if (prioridad == otro.getPrioridad()) {
            return turnoLlegada < otro.getTurnoLlegada();
        }
        return false;
    }
}
