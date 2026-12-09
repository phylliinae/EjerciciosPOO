package PracticaJUnit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ItemCarritoTest {
    @Test
    @DisplayName("El subtotal multiplica el precio por la cantidad")
    void calculaElSubtotal() {
        // Arrange
        Producto cuaderno = new Producto("01", "Cuaderno", 2500);
        ItemCarrito item = new ItemCarrito(cuaderno, 3);

        // Act
        double subtotal = item.calcularSubtotal();

        // Assert
        assertEquals(7500, subtotal, 0.001);
    }

    @Test
    @DisplayName("Una cantidad negativa genera una excepción")
    void rechazaUnaCantidadNegativa() {
        // Arrange
        Producto cuaderno = new Producto("01", "Cuaderno", 2500);
        int cantidadNegativa = -2;

        // Act y Assert: assertThrows ejecuta la operación y comprueba la excepción.
        assertThrows(IllegalArgumentException.class,
                () -> new ItemCarrito(cuaderno, cantidadNegativa));
    }
}
