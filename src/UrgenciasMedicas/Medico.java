package UrgenciasMedicas;

public abstract class Medico {
    private String identificador;
    private String nombre;
    private boolean disponible;

    public Medico(String identificador, String nombre) {
        this.identificador = identificador;
        this.nombre = nombre;
        disponible = true;
    }
    public String getIdentificador() {
        return identificador;
    }
    public String getNombre() {
        return nombre;
    }
    public boolean estaDisponible() {
        return disponible;
    }
    boolean ocupar() {
        if (!disponible) {
            return false;
        }
        disponible = false;
        return true;
    }
    void liberar() {
        disponible = true;
    }
    public abstract boolean puedeAtender(Paciente paciente);
    public abstract String getTipo();
}
