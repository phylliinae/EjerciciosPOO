package ClinicaVeterinaria;

public abstract class Consulta {
    private String nombre;
    private long precioBase;

    public Consulta(String nombre, long precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }
    public String getNombre() { return nombre; }
    public long getPrecioBase() { return precioBase; }
    public abstract long calcularCosto();
    public abstract String obtenerInformacion();
}
