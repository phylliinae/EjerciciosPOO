package RestaurantePractica;

public class Comida extends Producto {
    private int minutosPreparacion;

    public Comida(String codigo, String nombre, int precio, int minutosPreparacion) {
        super(codigo, nombre, precio);
        this.minutosPreparacion = minutosPreparacion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Preparación: " + minutosPreparacion + " min");
    }
}
