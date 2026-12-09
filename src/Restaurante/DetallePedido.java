package Restaurante;

public class DetallePedido {
    private final Producto producto;
    private final int cantidad;

    DetallePedido(Producto producto, int cantidad) {
        if (producto == null || cantidad <= 0) {
            throw new IllegalArgumentException("El detalle requiere un producto y una cantidad positiva.");
        }
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public long calcularSubtotal() {
        return (long) producto.getPrecio() * cantidad;
    }
}
