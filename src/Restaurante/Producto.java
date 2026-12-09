package Restaurante;

import java.util.Locale;

public abstract class Producto {
    private final String codigo;
    private final String nombre;
    private final int precio;

    protected Producto(String codigo, String nombre, int precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public void mostrarInformacion() {
        System.out.printf(Locale.forLanguageTag("es-CL"), "%s | %s | $%,d", codigo, nombre, precio);
    }
}
