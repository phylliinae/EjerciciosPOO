package PracticaJUnit;

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Locale FORMATO_CL = Locale.forLanguageTag("es-CL");

    public static void main(String[] args) {
        Producto[] productos = {
                new Producto("01", "Cuaderno", 2500),
                new Producto("02", "Lápiz", 800),
                new Producto("03", "Mochila", 12000)
        };
        CarritoCompra carrito = new CarritoCompra();

        try (Scanner entrada = new Scanner(System.in)) {
            String opcion;
            do {
                mostrarMenu();
                opcion = entrada.nextLine().trim();
                try {
                    switch (opcion) {
                        case "1":
                            agregarProducto(entrada, productos, carrito);
                            break;
                        case "2":
                            mostrarCarrito(carrito);
                            break;
                        case "3":
                            mostrarTotal(carrito);
                            break;
                        case "4":
                            aplicarDescuento(entrada, carrito);
                            break;
                        case "0":
                            System.out.println("Fin del programa.");
                            break;
                        default:
                            System.out.println("Opción inválida.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Ingresa una cantidad entera o un porcentaje numérico.");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } while (!opcion.equals("0"));
        } catch (NoSuchElementException e) {
            System.out.println("Fin de la entrada.");
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Carrito de compras ===");
        System.out.println("1. Agregar producto");
        System.out.println("2. Visualizar carrito");
        System.out.println("3. Calcular total");
        System.out.println("4. Aplicar descuento");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void agregarProducto(Scanner entrada, Producto[] productos, CarritoCompra carrito) {
        for (Producto producto : productos) {
            System.out.printf(FORMATO_CL, "%s | %s | $%,.2f%n",
                    producto.getCodigo(), producto.getNombre(), producto.getPrecio());
        }
        System.out.print("Código del producto: ");
        String codigo = entrada.nextLine().trim();
        for (Producto producto : productos) {
            if (producto.getCodigo().equals(codigo)) {
                System.out.print("Cantidad: ");
                int cantidad = Integer.parseInt(entrada.nextLine().trim());
                carrito.agregarProducto(producto, cantidad);
                System.out.println("Producto agregado.");
                return;
            }
        }
        System.out.println("Producto no encontrado.");
    }

    private static void mostrarCarrito(CarritoCompra carrito) {
        if (carrito.estaVacio()) {
            System.out.println("El carrito está vacío.");
            return;
        }
        for (ItemCarrito item : carrito.listarItems()) {
            System.out.printf(FORMATO_CL, "%s | Cantidad: %d | Subtotal: $%,.2f%n",
                    item.getProducto().getNombre(), item.getCantidad(), item.calcularSubtotal());
        }
        mostrarTotal(carrito);
    }

    private static void mostrarTotal(CarritoCompra carrito) {
        System.out.printf(FORMATO_CL, "Total: $%,.2f%n", carrito.calcularTotal());
    }

    private static void aplicarDescuento(Scanner entrada, CarritoCompra carrito) {
        System.out.print("Porcentaje de descuento (0 a 100): ");
        String texto = entrada.nextLine().trim().replace(',', '.');
        carrito.aplicarDescuento(Double.parseDouble(texto));
        System.out.println("Descuento actualizado.");
        mostrarTotal(carrito);
    }
}
