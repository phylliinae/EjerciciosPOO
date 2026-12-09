package RestaurantePractica;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private Scanner entrada;
    private Restaurante restaurante;

    private Main() {
        entrada = new Scanner(System.in);
        restaurante = new Restaurante(crearCarta());
    }

    public static void main(String[] args) {
        Main programa = new Main();
        programa.ejecutar();
        programa.entrada.close();
    }

    private void ejecutar() {
        String opcion;
        do {
            mostrarMenu();
            opcion = leer("Elige una opción: ");
            switch (opcion) {
                case "1":
                    restaurante.mostrarCarta();
                    break;
                case "2":
                    registrarCliente();
                    break;
                case "3":
                    mostrarClientes();
                    break;
                case "4":
                    realizarPedido();
                    break;
                case "5":
                    mostrarHistorial();
                    break;
                case "6":
                    mostrarResumen();
                    break;
                case "0":
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (!opcion.equals("0"));
    }

    private void mostrarMenu() {
        System.out.println("\n=== Menú principal ===");
        System.out.println("1. Mostrar carta del restaurante");
        System.out.println("2. Registrar cliente");
        System.out.println("3. Mostrar clientes registrados");
        System.out.println("4. Realizar pedido");
        System.out.println("5. Mostrar historial de pedidos");
        System.out.println("6. Mostrar resumen del día");
        System.out.println("0. Salir");
    }

    private void registrarCliente() {
        String id = leer("Identificador del cliente: ");
        String nombre = leer("Nombre del cliente: ");
        if (restaurante.registrarCliente(id, nombre)) {
            System.out.println("Cliente registrado correctamente.");
        } else {
            System.out.println("Revisa que los datos no estén vacíos y que el identificador no esté repetido.");
        }
    }

    private void mostrarClientes() {
        ArrayList<Cliente> clientes = restaurante.listarClientes();
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        }
        for (Cliente cliente : clientes) {
            System.out.println(cliente.getId() + " | " + cliente.getNombre());
        }
        System.out.println("Total de clientes: " + clientes.size());
    }

    private void realizarPedido() {
        if (restaurante.listarClientes().isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        Cliente cliente = restaurante.buscarCliente(leer("Identificador del cliente: "));
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        Pedido pedido = restaurante.crearPedido(cliente);
        restaurante.mostrarCarta();
        agregarProductos(pedido);
        if (pedido.listarDetalles().isEmpty()) {
            System.out.println("El pedido debe tener al menos un producto.");
            return;
        }
        mostrarPedido(pedido);
        procesarPago(pedido);
    }

    private void agregarProductos(Pedido pedido) {
        while (true) {
            String codigo = leer("Código del producto (0 para terminar): ");
            if (codigo.equals("0")) {
                return;
            }
            Producto producto = restaurante.buscarProducto(codigo);
            if (producto == null) {
                System.out.println("Producto no encontrado.");
                continue;
            }
            if (pedido.agregarProducto(producto, leerCantidad())) {
                System.out.println("Producto agregado.");
            }


        }
    }

    private void procesarPago(Pedido pedido) {
        while (true) {
            System.out.println("1. Efectivo");
            System.out.println("2. Tarjeta");
            System.out.println("0. Cancelar pedido");
            switch (leer("Método de pago: ")) {
                case "1":
                    pagarEnEfectivo(pedido);
                    return;
                case "2":
                    if (restaurante.confirmarPedido(pedido, new PagoTarjeta())) {
                        System.out.println("Pago con tarjeta confirmado.");
                        System.out.println("Pedido registrado correctamente.");
                    }
                    return;
                case "0":
                    System.out.println("Pedido cancelado.");
                    return;
                default:
                    System.out.println("Método de pago inválido.");
            }
        }
    }

    private void pagarEnEfectivo(Pedido pedido) {
        long total = pedido.calcularTotal();
        while (true) {
            System.out.print("Dinero entregado (0 para cancelar): ");
            if (!entrada.hasNextLong()) {
                entrada.nextLine();
                System.out.println("Ingresa un monto entero en pesos.");
                continue;
            }
            long monto = entrada.nextLong();
            entrada.nextLine();
            if (monto == 0) {
                System.out.println("Pedido cancelado.");
                return;
            }
            if (monto < 0) {
                System.out.println("El monto debe ser positivo.");
                continue;
            }

            PagoEfectivo pago = new PagoEfectivo(monto);
            if (restaurante.confirmarPedido(pedido, pago)) {
                System.out.println("Dinero recibido: " + formatearMonto(monto));
                System.out.println("Vuelto: " + formatearMonto(pago.calcularVuelto(total)));
                System.out.println("Pago realizado correctamente.");
                System.out.println("Pedido registrado correctamente.");
                return;
            } else {
                System.out.println("Dinero insuficiente. Puedes ingresar otro monto o cancelar.");
            }
        }
    }

    private void mostrarHistorial() {
        ArrayList<Pedido> historial = restaurante.listarHistorial();
        if (historial.isEmpty()) {
            System.out.println("No hay pedidos pagados.");
        }
        for (Pedido pedido : historial) {
            mostrarPedido(pedido);
        }
    }

    private void mostrarPedido(Pedido pedido) {
        System.out.println("\nPedido #" + pedido.getNumero() + " | Cliente: " + pedido.getCliente().getNombre());
        for (DetallePedido detalle : pedido.listarDetalles()) {
            System.out.println(detalle.getProducto().getNombre() + " | Cantidad: " + detalle.getCantidad()
                    + " | Subtotal: " + formatearMonto(detalle.calcularSubtotal()));
        }
        System.out.println("Total del pedido: " + formatearMonto(pedido.calcularTotal()));
    }

    private void mostrarResumen() {
        System.out.println("\n=== Resumen del día ===");
        System.out.println("Clientes registrados: " + restaurante.listarClientes().size());
        System.out.println("Pedidos pagados: " + restaurante.listarHistorial().size());
        System.out.println("Unidades de productos vendidas: " + restaurante.contarUnidadesVendidas());
        System.out.println("Total recaudado: " + formatearMonto(restaurante.calcularRecaudacion()));
        System.out.println("Promedio por pedido: " + formatearPromedio(restaurante.calcularPromedioPorPedido()));
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

    private int leerCantidad() {
        int cantidad = 0;
        while (cantidad <= 0) {
            System.out.print("Cantidad: ");
            if (entrada.hasNextInt()) {
                cantidad = entrada.nextInt();
                if (cantidad <= 0) {
                    System.out.println("La cantidad debe ser mayor que cero.");
                }
            } else {
                System.out.println("Ingresa un número entero.");
            }
            // Consumir el resto de la línea antes de volver a leer texto.
            entrada.nextLine();
        }
        return cantidad;
    }

    private static String formatearMonto(long monto) {
        return "$" + monto;
    }

    private static String formatearPromedio(double monto) {
        return "$" + monto;
    }

    private static ArrayList<Producto> crearCarta() {
        ArrayList<Producto> carta = new ArrayList<>();
        carta.add(new Comida("01", "Hamburguesa", 5000, 15));
        carta.add(new Comida("02", "Pizza", 7000, 20));
        carta.add(new Comida("03", "Papas fritas", 3000, 10));
        carta.add(new Bebida("04", "Bebida", 1500, 350));
        carta.add(new Bebida("05", "Jugo natural", 2000, 500));
        return carta;
    }
}
