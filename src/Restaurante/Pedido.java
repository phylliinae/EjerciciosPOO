package Restaurante;

import java.util.ArrayList;

public class Pedido {
    private final long numero;
    private final Cliente cliente;
    private final ArrayList<DetallePedido> detalles = new ArrayList<>();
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

    public void agregarProducto(Producto producto, int cantidad) {
        if (pagado) {
            throw new IllegalStateException("El pedido ya fue pagado.");
        }
        detalles.add(new DetallePedido(producto, cantidad));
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
        if (pagado || detalles.isEmpty()) {
            return false;
        }
        pagado = metodo.pagar(calcularTotal());
        return pagado;
    }
}
