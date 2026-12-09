package Restaurante;

import java.util.ArrayList;

public class Restaurante {
    private final ArrayList<Producto> carta;
    private final ArrayList<Cliente> clientes = new ArrayList<>();
    private final ArrayList<Pedido> historial = new ArrayList<>();
    private long siguienteNumero = 1;

    public Restaurante(ArrayList<Producto> carta) {
        this.carta = new ArrayList<>(carta);
    }

    public void mostrarCarta() {
        System.out.println("\n=== Carta del restaurante ===");
        if (carta.isEmpty()) {
            System.out.println("La carta está vacía.");
        }
        for (Producto producto : carta) {
            producto.mostrarInformacion();
        }
    }

    public Producto buscarProducto(String codigo) {
        for (Producto producto : carta) {
            if (producto.getCodigo().equals(codigo)) {
                return producto;
            }
        }
        return null;
    }

    public boolean registrarCliente(String id, String nombre) {
        if (id.isBlank() || nombre.isBlank() || buscarCliente(id) != null) {
            return false;
        }
        clientes.add(new Cliente(id, nombre));
        return true;
    }

    public Cliente buscarCliente(String id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId().equalsIgnoreCase(id)) {
                return cliente;
            }
        }
        return null;
    }

    public ArrayList<Cliente> listarClientes() {
        return new ArrayList<>(clientes);
    }

    public Pedido crearPedido(Cliente cliente) {
        if (!clientes.contains(cliente)) {
            throw new IllegalArgumentException("El cliente debe estar registrado.");
        }
        return new Pedido(siguienteNumero++, cliente);
    }

    public boolean confirmarPedido(Pedido pedido, MetodoPago metodo) {
        if (!pedido.pagar(metodo)) {
            return false;
        }
        historial.add(pedido);
        return true;
    }

    public ArrayList<Pedido> listarHistorial() {
        return new ArrayList<>(historial);
    }

    public long contarUnidadesVendidas() {
        long unidades = 0;
        for (Pedido pedido : historial) {
            unidades += pedido.contarUnidades();
        }
        return unidades;
    }

    public long calcularRecaudacion() {
        long recaudacion = 0;
        for (Pedido pedido : historial) {
            recaudacion += pedido.calcularTotal();
        }
        return recaudacion;
    }

    public double calcularPromedioPorPedido() {
        if (historial.isEmpty()) {
            return 0;
        }
        return (double) calcularRecaudacion() / historial.size();
    }
}
