package ClinicaVeterinaria;

public class Procedimiento {
    private String codigo;
    private String nombre;
    private long precio;

    public Procedimiento(String codigo, String nombre, long precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public long getPrecio() { return precio; }
}
