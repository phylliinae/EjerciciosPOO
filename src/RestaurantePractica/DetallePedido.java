package RestaurantePractica;

public class DetallePedido {
    private Producto producto;
    private int cantidad;

    DetallePedido(Producto producto, int cantidad) {
        // Pedido valida los datos antes de crear el detalle.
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
