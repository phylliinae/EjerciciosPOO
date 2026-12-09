package Restaurante;

import java.util.ArrayList;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Locale FORMATO_CL = Locale.forLanguageTag("es-CL");
    private final Scanner entrada;
    private final Restaurante restaurante;

    private Main() {
        entrada = new Scanner(System.in);
        restaurante = new Restaurante(crearCarta());
    }

    public static void main(String[] args) {
        Main programa = new Main();
        try {
            programa.ejecutar();
        } catch (NoSuchElementException e) {
            System.out.println("\nFin de la entrada.");
        } finally {
            programa.entrada.close();
        }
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
        } else if (id.isBlank() || nombre.isBlank()) {
            System.out.println("El identificador y el nombre son obligatorios.");
        } else {
            System.out.println("Ya existe un cliente con ese identificador.");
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
            pedido.agregarProducto(producto, leerCantidad());

            String respuesta = leer("¿Deseas agregar otro producto? (s/n): ");
            while (!respuesta.equalsIgnoreCase("s") && !respuesta.equalsIgnoreCase("n")) {
                System.out.println("Responde con s o n.");
                respuesta = leer("¿Deseas agregar otro producto? (s/n): ");
            }
            if (respuesta.equalsIgnoreCase("n")) {
                return;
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
            long monto;
            try {
                monto = Long.parseLong(leer("Dinero entregado (0 para cancelar): "));
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un monto entero en pesos.");
                continue;
            }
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
        while (true) {
            try {
                int cantidad = Integer.parseInt(leer("Cantidad: "));
                if (cantidad > 0) {
                    return cantidad;
                }
            } catch (NumberFormatException e) {
                System.out.println("La cantidad debe ser un número entero.");
                continue;
            }
            System.out.println("La cantidad debe ser mayor que cero.");
        }
    }

    private static String formatearMonto(long monto) {
        return String.format(FORMATO_CL, "$%,d", monto);
    }

    private static String formatearPromedio(double monto) {
        if (monto == (long) monto) {
            return formatearMonto((long) monto);
        }
        return String.format(FORMATO_CL, "$%,.2f", monto);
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
