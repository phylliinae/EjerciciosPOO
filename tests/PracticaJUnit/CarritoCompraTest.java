package PracticaJUnit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CarritoCompraTest {
    private CarritoCompra carrito;
    private Producto cuaderno;
    private Producto lapiz;

    @BeforeEach
    void prepararCarrito() {
        // Arrange común: cada prueba recibe un carrito nuevo.
        carrito = new CarritoCompra();
        cuaderno = new Producto("01", "Cuaderno", 2500);
        lapiz = new Producto("02", "Lápiz", 800);
    }

    @Test
    @DisplayName("Un carrito nuevo está vacío")
    void comienzaVacio() {
        // Arrange: usar el carrito nuevo de prepararCarrito().

        // Act
        boolean vacio = carrito.estaVacio();

        // Assert
        assertTrue(vacio);
    }

    @Test
    @DisplayName("El carrito deja de estar vacío al agregar un producto")
    void dejaDeEstarVacioAlAgregarUnProducto() {
        // Arrange
        carrito.agregarProducto(cuaderno, 1);

        // Act
        boolean vacio = carrito.estaVacio();

        // Assert
        assertFalse(vacio);
    }

    @Test
    @DisplayName("El total suma los subtotales de todos los productos")
    void calculaElTotalDeLaCompra() {
        // Arrange
        carrito.agregarProducto(cuaderno, 2);
        carrito.agregarProducto(lapiz, 3);

        // Act
        double total = carrito.calcularTotal();

        // Assert
        assertEquals(7400, total, 0.001);
    }

    @Test
    @DisplayName("Un descuento del 10 % reduce un total de 5000 a 4500")
    void calculaElTotalConDescuento() {
        // Arrange
        carrito.agregarProducto(cuaderno, 2);
        carrito.aplicarDescuento(10);

        // Act
        double total = carrito.calcularTotal();

        // Assert
        assertEquals(4500, total, 0.001);
    }
}
