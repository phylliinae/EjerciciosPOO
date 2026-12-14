package SistemaGestionAeropuerto.dominio;

// Generalización: aquí se reúnen los datos comunes de las tres aeronaves.
public abstract class Aeronave {
    private String matricula;
    private String modelo;

    public Aeronave(String matricula, String modelo) {
        this.matricula = matricula;
        this.modelo = modelo;
    }
    public String getMatricula() { return matricula; }
    public String getModelo() { return modelo; }
    public abstract String getTipo();
    public abstract boolean permitePasajeros();
    public abstract boolean requierePistaLarga();
    public int getCapacidadPasajeros() { return 0; }
    public int getCapacidadCarga() { return 0; }

    public String obtenerInformacion() {
        return matricula + " | " + getTipo() + " | " + modelo
            + " | Pasajeros: " + getCapacidadPasajeros() + " | Carga (kg): " + getCapacidadCarga();
    }
}
