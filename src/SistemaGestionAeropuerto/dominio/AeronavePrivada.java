package SistemaGestionAeropuerto.dominio;

public class AeronavePrivada extends Aeronave {
    private int capacidadPasajeros;
    public AeronavePrivada(String matricula, String modelo, int capacidadPasajeros) {
        super(matricula, modelo);
        this.capacidadPasajeros = capacidadPasajeros;
    }
    @Override public String getTipo() { return "Privada"; }
    @Override public boolean permitePasajeros() { return true; }
    @Override public boolean requierePistaLarga() { return false; }
    @Override public int getCapacidadPasajeros() { return capacidadPasajeros; }
}
