package RestaurantePractica;

public class Bebida extends Producto {
    private int volumenMl;

    public Bebida(String codigo, String nombre, int precio, int volumenMl) {
        super(codigo, nombre, precio);
        this.volumenMl = volumenMl;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Volumen: " + volumenMl + " ml");
    }
}
