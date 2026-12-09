package UrgenciasMedicas;

public class RegistroSeguimiento {
    private int turno;
    private int turnosRestantes;
    private String descripcion;

    RegistroSeguimiento(int turno, int turnosRestantes, String descripcion) {
        this.turno = turno;
        this.turnosRestantes = turnosRestantes;
        this.descripcion = descripcion;
    }
    public int getTurno() {
        return turno;
    }
    public int getTurnosRestantes() {
        return turnosRestantes;
    }
    public String getDescripcion() {
        return descripcion;
    }
}
