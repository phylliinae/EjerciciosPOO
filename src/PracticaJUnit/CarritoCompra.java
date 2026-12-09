package PracticaJUnit;

import java.util.ArrayList;

public class CarritoCompra {
    private final ArrayList<ItemCarrito> items = new ArrayList<>();
    private double descuentoPorcentual;

    public void agregarProducto(Producto producto, int cantidad) {
        items.add(new ItemCarrito(producto, cantidad));
    }

    public ArrayList<ItemCarrito> listarItems() {
        return new ArrayList<>(items);
    }

    public boolean estaVacio() {
        return items.isEmpty();
    }

    public void aplicarDescuento(double porcentaje) {
        if (!Double.isFinite(porcentaje) || porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100.");
        }
        descuentoPorcentual = porcentaje;
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemCarrito item : items) {
            total += item.calcularSubtotal();
        }
        return total * (1 - descuentoPorcentual / 100);
    }
}
