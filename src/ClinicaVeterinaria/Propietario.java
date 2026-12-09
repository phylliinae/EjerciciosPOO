package ClinicaVeterinaria;

public class Propietario {
    private String identificador;
    private String nombre;
    private String telefono;

    public Propietario(String identificador, String nombre, String telefono) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.telefono = telefono;
    }
    public String getIdentificador() { return identificador; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) {
        if (telefono == null) { return; }
        if (!telefono.isBlank()) { this.telefono = telefono; }
    }
}
