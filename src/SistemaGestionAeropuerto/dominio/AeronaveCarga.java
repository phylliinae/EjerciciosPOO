package SistemaGestionAeropuerto.dominio;

public class AeronaveCarga extends Aeronave {
    private int capacidadCarga;
    public AeronaveCarga(String matricula, String modelo, int capacidadCarga) {
        super(matricula, modelo);
        this.capacidadCarga = capacidadCarga;
    }
    @Override public String getTipo() { return "Carga"; }
    @Override public boolean permitePasajeros() { return false; }
    @Override public boolean requierePistaLarga() { return true; }
    @Override public int getCapacidadCarga() { return capacidadCarga; }
}
