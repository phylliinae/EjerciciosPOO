package RestaurantePractica;

public class PagoEfectivo implements MetodoPago {
    private long montoEntregado;

    public PagoEfectivo(long montoEntregado) {
        this.montoEntregado = montoEntregado;
    }

    @Override
    public boolean pagar(long total) {
        if (total <= 0) {
            return false;
        }
        return montoEntregado >= total;
    }

    public long calcularVuelto(long total) {
        if (!pagar(total)) {
            // Si el pago no se acepta, no se entrega vuelto.
            return 0;
        }
        return montoEntregado - total;
    }
}
