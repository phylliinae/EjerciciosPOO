package ClinicaVeterinaria;

public class ConsultaEspecializada extends Consulta {
    private String especialidad;
    private long recargo;

    public ConsultaEspecializada(long precioBase, String especialidad, long recargo) {
        super("Consulta especializada", precioBase);
        this.especialidad = especialidad;
        this.recargo = recargo;
    }
    public String getEspecialidad() { return especialidad; }
    public long getRecargo() { return recargo; }
    @Override
    public long calcularCosto() { return getPrecioBase() + recargo; }
    @Override
    public String obtenerInformacion() {
        return getNombre() + " | " + especialidad + " | Base: $" + getPrecioBase()
                + " | Recargo: $" + recargo + " | Total: $" + calcularCosto();
    }
}
