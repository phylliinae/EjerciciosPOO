package Restaurante;

public class PagoEfectivo implements MetodoPago {
    private final long montoEntregado;

    public PagoEfectivo(long montoEntregado) {
        this.montoEntregado = montoEntregado;
    }

    @Override
    public boolean pagar(long total) {

        return total > 0 && montoEntregado >= total;
    }

    public long calcularVuelto(long total) {
        if (!pagar(total)) {
            throw new IllegalArgumentException("El monto es insuficiente para calcular el vuelto.");
        }
        return montoEntregado - total;
    }
}
