package RestaurantePractica;

public class PagoTarjeta implements MetodoPago {
    @Override
    public boolean pagar(long total) {
        return total > 0;
    }
}
