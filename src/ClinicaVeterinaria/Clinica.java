package ClinicaVeterinaria;

import java.util.ArrayList;

public class Clinica {
    private ArrayList<Propietario> propietarios = new ArrayList<>();
    private ArrayList<Mascota> mascotas = new ArrayList<>();
    private ArrayList<Procedimiento> procedimientos;
    private ArrayList<Consulta> consultas;
    private ArrayList<Atencion> historial = new ArrayList<>();
    private int siguienteNumero = 1;

    // Los servicios y procedimientos se crean fuera de la clínica (agregación).
    public Clinica(ArrayList<Consulta> consultas, ArrayList<Procedimiento> procedimientos) {
        this.consultas = new ArrayList<>(consultas);
        this.procedimientos = new ArrayList<>(procedimientos);
    }

    public ArrayList<Consulta> listarConsultas() { return new ArrayList<>(consultas); }

    public ArrayList<Procedimiento> listarProcedimientos() { return new ArrayList<>(procedimientos); }

    public ArrayList<Propietario> listarPropietarios() { return new ArrayList<>(propietarios); }

    public ArrayList<Mascota> listarMascotas() { return new ArrayList<>(mascotas); }

    public ArrayList<Atencion> listarHistorial() { return new ArrayList<>(historial); }

    private boolean textoVacio(String texto) {
        if (texto == null) { return true; }
        return texto.isBlank();
    }

    public Propietario buscarPropietario(String identificador) {
        for (Propietario propietario : propietarios) {
            if (propietario.getIdentificador().equalsIgnoreCase(identificador)) { return propietario; }
        }
        return null;
    }

    public Mascota buscarMascota(String identificador) {
        for (Mascota mascota : mascotas) {
            if (mascota.getIdentificador().equalsIgnoreCase(identificador)) { return mascota; }
        }
        return null;
    }

    public Procedimiento buscarProcedimiento(String codigo) {
        for (Procedimiento procedimiento : procedimientos) {
            if (procedimiento.getCodigo().equalsIgnoreCase(codigo)) { return procedimiento; }
        }
        return null;
    }

    public boolean registrarPropietario(String identificador, String nombre, String telefono) {
        if (textoVacio(identificador)) { return false; }
        if (textoVacio(nombre)) { return false; }
        if (textoVacio(telefono)) { return false; }
        identificador = identificador.trim();
        if (buscarPropietario(identificador) != null) { return false; }
        propietarios.add(new Propietario(identificador, nombre.trim(), telefono.trim()));
        return true;
    }

    public boolean registrarMascota(String identificador, String nombre, String especie, int edad, String idPropietario) {
        if (textoVacio(identificador)) { return false; }
        if (textoVacio(nombre)) { return false; }
        if (textoVacio(especie)) { return false; }
        if (edad < 0) { return false; }
        identificador = identificador.trim();
        if (buscarMascota(identificador) != null) { return false; }
        Propietario propietario = buscarPropietario(idPropietario);
        if (propietario == null) { return false; }
        mascotas.add(new Mascota(identificador, nombre.trim(), especie.trim(), edad, propietario));
        return true;
    }

    public Atencion crearAtencion(String idMascota, String motivo) {
        Mascota mascota = buscarMascota(idMascota);
        if (mascota == null) { return null; }
        if (textoVacio(motivo)) { return null; }
        Atencion atencion = new Atencion(siguienteNumero, mascota, motivo.trim());
        siguienteNumero++;
        return atencion;
    }

    public boolean confirmarAtencion(Atencion atencion, MetodoPago metodo) {
        if (atencion == null) { return false; }
        if (!mascotas.contains(atencion.getMascota())) { return false; }
        if (!consultas.contains(atencion.getConsulta())) { return false; }
        if (!atencion.pagar(metodo)) { return false; }
        historial.add(atencion);
        return true;
    }

    public int contarProcedimientosRealizados() {
        int cantidad = 0;
        for (Atencion atencion : historial) { cantidad += atencion.listarRegistros().size(); }
        return cantidad;
    }

    public long calcularIngresos() {
        long ingresos = 0;
        for (Atencion atencion : historial) { ingresos += atencion.getMontoPagado(); }
        return ingresos;
    }

    public double calcularPromedio() {
        if (historial.isEmpty()) { return 0; }
        return (double) calcularIngresos() / historial.size();
    }
}
