package SistemaVentas;

// Clase Venta: representa la venta de un producto con una cantidad.
// Demuestra: clase, un objeto que usa otro objeto (una Venta contiene un Producto),
// constructor con parámetros y métodos con valor de retorno.
public class Venta {

    // Atributos de la clase.
    private Producto producto;
    private int cantidad;

    // Constructor con parámetros.
    public Venta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    // Método con valor de retorno: calcula el subtotal de esta venta.
    // Operación matemática sencilla: precio del producto por cantidad vendida.
    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    // Método sin valor de retorno: muestra el detalle de esta venta.
    public void mostrarDetalle() {
        System.out.println(producto.getNombre() + " x " + cantidad
                + " = $" + calcularSubtotal());
    }
}
