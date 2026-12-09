package RestaurantePractica;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RestauranteTest {
    @Test
    void dosHamburguesasCuestanDiezMil() {
        Producto hamburguesa = new Comida("01", "Hamburguesa", 5000, 15);
        DetallePedido detalle = new DetallePedido(hamburguesa, 2);

        assertEquals(10_000L, detalle.calcularSubtotal());
    }

    @Test
    void dosHamburguesasYDosBebidasCuestanTreceMil() {
        Restaurante restaurante = crearRestaurante();
        Pedido pedido = crearPedidoDeTreceMil(restaurante);

        assertEquals(13_000L, pedido.calcularTotal());
    }

    @Test
    void aceptaQuinceMilEnEfectivoYEntregaDosMilDeVuelto() {
        Restaurante restaurante = crearRestaurante();
        Pedido pedido = crearPedidoDeTreceMil(restaurante);
        PagoEfectivo pago = new PagoEfectivo(15_000);

        assertTrue(restaurante.confirmarPedido(pedido, pago));
        assertEquals(2_000L, pago.calcularVuelto(pedido.calcularTotal()));
        assertEquals(1, restaurante.listarHistorial().size());
    }

    @Test
    void rechazaDiezMilEnEfectivoYDejaElHistorialVacio() {
        Restaurante restaurante = crearRestaurante();
        Pedido pedido = crearPedidoDeTreceMil(restaurante);
        PagoEfectivo pago = new PagoEfectivo(10_000);

        assertFalse(restaurante.confirmarPedido(pedido, pago));
        assertTrue(restaurante.listarHistorial().isEmpty());
    }

    @Test
    void laRecaudacionSinPedidosEsCero() {
        Restaurante restaurante = crearRestaurante();

        assertEquals(0L, restaurante.calcularRecaudacion());
    }

    @Test
    void rechazaCantidadInvalidaSinAgregarDetalle() {
        Restaurante restaurante = crearRestaurante();
        restaurante.registrarCliente("101", "Pedro");
        Pedido pedido = restaurante.crearPedido(restaurante.buscarCliente("101"));

        assertFalse(pedido.agregarProducto(restaurante.buscarProducto("01"), 0));
        assertFalse(pedido.agregarProducto(restaurante.buscarProducto("01"), -2));
        assertFalse(pedido.agregarProducto(null, 1));
        assertTrue(pedido.listarDetalles().isEmpty());
    }

    @Test
    void pedidoPagadoNoSeModificaNiSeRegistraDosVeces() {
        Restaurante restaurante = crearRestaurante();
        Pedido pedido = crearPedidoDeTreceMil(restaurante);

        assertTrue(restaurante.confirmarPedido(pedido, new PagoTarjeta()));
        assertFalse(pedido.agregarProducto(restaurante.buscarProducto("01"), 1));
        assertFalse(restaurante.confirmarPedido(pedido, new PagoTarjeta()));
        assertEquals(1, restaurante.listarHistorial().size());
        assertEquals(13000, restaurante.calcularRecaudacion());
        assertEquals(4, restaurante.contarUnidadesVendidas());
        assertEquals(13000.0, restaurante.calcularPromedioPorPedido());
    }

    private Restaurante crearRestaurante() {
        ArrayList<Producto> carta = new ArrayList<>();
        carta.add(new Comida("01", "Hamburguesa", 5000, 15));
        carta.add(new Bebida("04", "Bebida", 1500, 350));
        return new Restaurante(carta);
    }

    private Pedido crearPedidoDeTreceMil(Restaurante restaurante) {
        restaurante.registrarCliente("101", "Pedro");
        Pedido pedido = restaurante.crearPedido(restaurante.buscarCliente("101"));
        pedido.agregarProducto(restaurante.buscarProducto("01"), 2);
        pedido.agregarProducto(restaurante.buscarProducto("04"), 2);
        return pedido;
    }
}
