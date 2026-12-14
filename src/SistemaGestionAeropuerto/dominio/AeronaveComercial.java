package SistemaGestionAeropuerto.dominio;

public class AeronaveComercial extends Aeronave {
    private int capacidadPasajeros;
    public AeronaveComercial(String matricula, String modelo, int capacidadPasajeros) {
        super(matricula, modelo);
        this.capacidadPasajeros = capacidadPasajeros;
    }
    @Override public String getTipo() { return "Comercial"; }
    @Override public boolean permitePasajeros() { return true; }
    @Override public boolean requierePistaLarga() { return true; }
    @Override public int getCapacidadPasajeros() { return capacidadPasajeros; }
}
