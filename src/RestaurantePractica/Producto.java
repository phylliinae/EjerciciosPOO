package RestaurantePractica;


public abstract class Producto {
    private String codigo;
    private String nombre;
    private int precio;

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
        System.out.print(codigo + " | " + nombre + " | $" + precio);
    }
}
