package ClinicaVeterinaria;

public class PagoEfectivo implements MetodoPago {
    private long montoRecibido;

    public PagoEfectivo(long montoRecibido) { this.montoRecibido = montoRecibido; }
    public long getMontoRecibido() { return montoRecibido; }

    @Override
    public boolean pagar(long total) {
        if (total <= 0) { return false; }
        return montoRecibido >= total;
    }
    public long calcularVuelto(long total) {
        if (!pagar(total)) { return 0; }
        return montoRecibido - total;
    }
}
