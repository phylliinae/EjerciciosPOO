package ClinicaVeterinaria;

public class RegistroProcedimiento {
    private Procedimiento procedimiento;
    private long precioAplicado;

    // Solo Atencion crea estos registros, usando un procedimiento existente.
    RegistroProcedimiento(Procedimiento procedimiento) {
        this.procedimiento = procedimiento;
        this.precioAplicado = procedimiento.getPrecio();
    }
    public Procedimiento getProcedimiento() { return procedimiento; }
    public long getPrecioAplicado() { return precioAplicado; }
}
