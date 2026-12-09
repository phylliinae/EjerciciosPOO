package ClinicaVeterinaria;

import java.util.ArrayList;

public class Atencion {
    private int numero;
    private Mascota mascota;
    private Consulta consulta;
    private String motivo;
    private ArrayList<RegistroProcedimiento> registros;
    private boolean pagada;
    private long montoPagado;

    Atencion(int numero, Mascota mascota, String motivo) {
        this.numero = numero;
        this.mascota = mascota;
        this.motivo = motivo;
        registros = new ArrayList<>();
    }
    public int getNumero() { return numero; }
    public Mascota getMascota() { return mascota; }
    public Consulta getConsulta() { return consulta; }
    public String getMotivo() { return motivo; }
    public boolean estaPagada() { return pagada; }
    public long getMontoPagado() { return montoPagado; }
    public ArrayList<RegistroProcedimiento> listarRegistros() { return new ArrayList<>(registros); }
    public boolean seleccionarConsulta(Consulta consulta) {
        if (pagada) { return false; }
        if (consulta == null) { return false; }
        this.consulta = consulta;
        return true;
    }
    public boolean agregarProcedimiento(Procedimiento procedimiento) {
        if (pagada) { return false; }
        if (procedimiento == null) { return false; }
        registros.add(new RegistroProcedimiento(procedimiento));
        return true;
    }
    public long calcularTotal() {
        long total = 0;
        if (consulta != null) { total = consulta.calcularCosto(); }
        for (RegistroProcedimiento registro : registros) {
            total += registro.getPrecioAplicado();
        }
        return total;
    }
    boolean pagar(MetodoPago metodo) {
        if (pagada) { return false; }
        if (consulta == null) { return false; }
        if (metodo == null) { return false; }
        long total = calcularTotal();
        if (!metodo.pagar(total)) { return false; }
        montoPagado = total;
        pagada = true;
        return true;
    }
}
