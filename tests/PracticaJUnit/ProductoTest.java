package PracticaJUnit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductoTest {
    @Test
    @DisplayName("Un producto conserva su código, nombre y precio")
    void conservaLosDatosDelProducto() {
        // Arrange
        String codigo = "01";
        String nombre = "Cuaderno";
        double precio = 2500;

        // Act
        Producto producto = new Producto(codigo, nombre, precio);

        // Assert
        assertEquals(codigo, producto.getCodigo());
        assertEquals(nombre, producto.getNombre());
        assertEquals(precio, producto.getPrecio(), 0.001);
    }

    @Test
    @DisplayName("Un precio negativo genera una excepción")
    void rechazaUnPrecioNegativo() {
        // Arrange
        double precioNegativo = -100;

        // Act y Assert: assertThrows ejecuta la operación y comprueba la excepción.
        assertThrows(IllegalArgumentException.class,
                () -> new Producto("01", "Cuaderno", precioNegativo));
    }
}
