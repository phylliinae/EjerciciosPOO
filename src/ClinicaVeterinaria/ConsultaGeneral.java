package ClinicaVeterinaria;

public class ConsultaGeneral extends Consulta {
    private int duracionMinutos;

    public ConsultaGeneral(long precioBase, int duracionMinutos) {
        super("Consulta general", precioBase);
        this.duracionMinutos = duracionMinutos;
    }
    public int getDuracionMinutos() { return duracionMinutos; }
    @Override
    public long calcularCosto() { return getPrecioBase(); }
    @Override
    public String obtenerInformacion() {
        return getNombre() + " | " + duracionMinutos + " minutos | $" + calcularCosto();
    }
}
