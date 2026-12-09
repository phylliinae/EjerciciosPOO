package SistemaVentas;

// Clase Producto: representa un producto de la tienda.
// Demuestra: clase, atributos, constructor con parámetros,
// métodos con valor de retorno (getters) y un método sin valor de retorno.
public class Producto {

    // Atributos (variables de instancia) de la clase.
    private int codigo;
    private String nombre;
    private double precio;

    // Constructor: recibe parámetros para inicializar los atributos.
    public Producto(int codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Métodos "getter": devuelven el valor de un atributo.
    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // Método sin valor de retorno: muestra la información del producto.
    public void mostrarInformacion() {
        System.out.println("Código " + codigo + " | " + nombre + " | Precio: $" + precio);
    }
}
