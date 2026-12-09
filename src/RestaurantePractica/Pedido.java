package RestaurantePractica;

import java.util.ArrayList;

public class Pedido {
    private long numero;
    private Cliente cliente;
    private ArrayList<DetallePedido> detalles = new ArrayList<>();
    private boolean pagado;

    public Pedido(long numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
    }

    public long getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<DetallePedido> listarDetalles() {
        return new ArrayList<>(detalles);
    }

    public boolean agregarProducto(Producto producto, int cantidad) {
        if (pagado) {
            return false;
        }
        if (producto == null) {
            return false;
        }
        if (cantidad <= 0) {
            return false;
        }
        detalles.add(new DetallePedido(producto, cantidad));
        return true;
    }

    public long calcularTotal() {
        long total = 0;
        for (DetallePedido detalle : detalles) {
            total += detalle.calcularSubtotal();
        }
        return total;
    }

    public long contarUnidades() {
        long unidades = 0;
        for (DetallePedido detalle : detalles) {
            unidades += detalle.getCantidad();
        }
        return unidades;
    }

    boolean pagar(MetodoPago metodo) {
        if (pagado) {
            return false;
        }
        if (metodo == null) {
            return false;
        }
        if (detalles.isEmpty()) {
            return false;
        }
        pagado = metodo.pagar(calcularTotal());
        return pagado;
    }
}
