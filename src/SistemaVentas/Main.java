package SistemaVentas;
import java.util.Scanner;

// Clase Main: punto de entrada y control del programa.
// Contiene el menú, la entrada de datos, los arreglos, y los acumuladores y contadores.
public class Main {

    // Arreglo: guarda hasta 20 productos del catálogo.
    private Producto[] catalogo = new Producto[20];

    // Arreglo: guarda hasta 100 ventas registradas.
    private Venta[] ventas = new Venta[100];

    // Contador: cuántos productos se han registrado.
    private int contadorProductos = 0;

    // Contador: cuántas ventas se han realizado.
    private int contadorVentas = 0;

    // Acumulador: suma el dinero total de las ventas.
    private double totalVentas = 0;

    // Acumulador: suma la cantidad total de unidades vendidas.
    private int totalUnidadesVendidas = 0;

    // Scanner: se usa para leer datos del teclado.
    private Scanner scanner = new Scanner(System.in);

    // Punto de entrada del programa.
    public static void main(String[] args) {
        // Se crea un objeto de la clase Main y se inicia el programa.
        Main sistema = new Main();
        sistema.iniciar();
    }

    // Método que controla el flujo principal del programa.
    private void iniciar() {
        int opcion;

        System.out.println("Bienvenido al Sistema de Ventas");

        // Bucle do-while: repite el menú hasta que el usuario elija salir (opción 5).
        do {
            mostrarMenu();
            opcion = leerEntero("Elija una opción: ");

            // switch: ejecuta una acción diferente según la opción elegida.
            switch (opcion) {
                case 1:
                    registrarProducto();
                    break;
                case 2:
                    verCatalogo();
                    break;
                case 3:
                    registrarVenta();
                    break;
                case 4:
                    mostrarResumen();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    // default: se ejecuta cuando ninguna opción coincide (como un else).
                    System.out.println("Opción no válida. Intente de nuevo.");
                    break;
            }

            System.out.println(); // línea en blanco para separar una acción de otra

        } while (opcion != 5);
    }

    // Método que muestra el menú de opciones.
    private void mostrarMenu() {
        System.out.println("===== SISTEMA DE VENTAS =====");
        System.out.println("1. Registrar producto");
        System.out.println("2. Ver catálogo de productos");
        System.out.println("3. Registrar una venta");
        System.out.println("4. Mostrar resumen de ventas");
        System.out.println("5. Salir");
    }

    // Método que registra un nuevo producto en el catálogo.
    private void registrarProducto() {
        // if/else: valida que el catálogo no esté lleno.
        if (contadorProductos >= catalogo.length) {
            System.out.println("El catálogo está lleno. No se pueden registrar más productos.");
            return;
        }

        int codigo = leerEntero("Código del producto: ");

        // if/else: valida que el código no esté repetido.
        if (buscarProducto(codigo) != null) {
            System.out.println("Ya existe un producto con ese código.");
            return;
        }

        System.out.print("Nombre del producto: ");
        String nombre = scanner.nextLine();

        double precio = leerDouble("Precio del producto: $");

        // if/else: valida que el precio sea mayor que cero.
        if (precio <= 0) {
            System.out.println("El precio debe ser mayor que cero.");
            return;
        }

        // Se crea un objeto Producto y se guarda en el arreglo.
        Producto nuevoProducto = new Producto(codigo, nombre, precio);
        catalogo[contadorProductos] = nuevoProducto;

        // Contador: se incrementa cada vez que se registra un producto.
        contadorProductos++;

        System.out.println("Producto registrado correctamente.");
    }

    // Método que muestra todos los productos del catálogo.
    private void verCatalogo() {
        // if/else: valida que el catálogo no esté vacío.
        if (contadorProductos == 0) {
            System.out.println("El catálogo está vacío. Registre productos primero.");
            return;
        }

        System.out.println("----- Catálogo de productos -----");

        // Bucle for: recorre el arreglo de productos registrados.
        for (int i = 0; i < contadorProductos; i++) {
            catalogo[i].mostrarInformacion();
        }
    }

    // Método que registra una venta.
    private void registrarVenta() {
        // if/else: valida que exista al menos un producto para vender.
        if (contadorProductos == 0) {
            System.out.println("No hay productos. Registre un producto primero.");
            return;
        }

        // if/else: valida que no se haya alcanzado el máximo de ventas.
        if (contadorVentas >= ventas.length) {
            System.out.println("Se alcanzó el máximo de ventas permitido.");
            return;
        }

        verCatalogo();

        int codigo = leerEntero("Código del producto a vender: ");

        // buscarProducto devuelve null si no encuentra el producto.
        Producto producto = buscarProducto(codigo);

        // if/else: valida que el producto exista.
        if (producto == null) {
            System.out.println("No existe un producto con ese código.");
            return;
        }

        int cantidad = leerEntero("Cantidad a vender: ");

        // if/else: valida que la cantidad sea mayor que cero.
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
            return;
        }

        // Se crea un objeto Venta y se guarda en el arreglo.
        Venta venta = new Venta(producto, cantidad);
        ventas[contadorVentas] = venta;

        // Contador: se incrementa cada vez que se registra una venta.
        contadorVentas++;

        // Acumulador: se suma el subtotal de esta venta al total de dinero.
        totalVentas = totalVentas + venta.calcularSubtotal();

        // Acumulador: se suman las unidades vendidas.
        totalUnidadesVendidas = totalUnidadesVendidas + cantidad;

        System.out.println("Venta registrada. Subtotal: $" + venta.calcularSubtotal());
    }

    // Método que muestra el resumen final de las ventas.
    private void mostrarResumen() {
        System.out.println("----- Resumen de ventas -----");

        // if/else: valida si ya se registraron ventas.
        if (contadorVentas == 0) {
            System.out.println("Aún no se han registrado ventas.");
        } else {
            // Bucle for: recorre el arreglo de ventas registradas.
            for (int i = 0; i < contadorVentas; i++) {
                ventas[i].mostrarDetalle();
            }
        }

        System.out.println("--------------------------------");

        // Se muestran los contadores y acumuladores.
        System.out.println("Cantidad de productos registrados: " + contadorProductos);
        System.out.println("Cantidad de ventas realizadas: " + contadorVentas);
        System.out.println("Total de unidades vendidas: " + totalUnidadesVendidas);
        System.out.println("Dinero total recaudado: $" + totalVentas);
    }

    // Método que busca un producto por su código.
    // Devuelve el producto si lo encuentra, o null si no existe.
    private Producto buscarProducto(int codigo) {
        // Bucle for: recorre el arreglo buscando el código.
        for (int i = 0; i < contadorProductos; i++) {
            // if: compara el código buscado con el del producto.
            if (catalogo[i].getCodigo() == codigo) {
                return catalogo[i]; // valor de retorno: producto encontrado
            }
        }
        return null; // valor de retorno: no se encontró
    }

    // Método que lee un número entero del teclado con validación.
    // Recibe un mensaje como parámetro y devuelve el número leído.
    private int leerEntero(String mensaje) {
        System.out.print(mensaje);

        // Bucle while: se repite mientras el usuario no escriba un entero.
        while (!scanner.hasNextInt()) {
            System.out.print("Entrada no válida. " + mensaje);
            scanner.next(); // descarta la entrada incorrecta
        }

        int valor = scanner.nextInt();
        scanner.nextLine(); // consume el salto de línea que queda pendiente
        return valor; // valor de retorno
    }

    // Método que lee un número decimal del teclado con validación.
    private double leerDouble(String mensaje) {
        System.out.print(mensaje);

        // Bucle while: se repite mientras el usuario no escriba un número.
        while (!scanner.hasNextDouble()) {
            System.out.print("Entrada no válida. " + mensaje);
            scanner.next(); // descarta la entrada incorrecta
        }

        double valor = scanner.nextDouble();
        scanner.nextLine(); // consume el salto de línea
        return valor; // valor de retorno
    }
}
