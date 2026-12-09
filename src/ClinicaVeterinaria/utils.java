package ClinicaVeterinaria;

import java.util.ArrayList;

public class utils {

    private void mostrarServicios() {
        ArrayList<Consulta> consultas = clinica.listarConsultas();
        for (int i = 0; i < consultas.size(); i++) {
            System.out.println((i + 1) + ". " + consultas.get(i).obtenerInformacion());
        }
        mostrarProcedimientos();
    }
    private void mostrarProcedimientos() {
        for (Procedimiento procedimiento : clinica.listarProcedimientos()) {
            System.out.println(procedimiento.getCodigo() + " | " + procedimiento.getNombre()
                    + " | $" + procedimiento.getPrecio());
        }
    }
    private void registrarPropietario() {
        String id = leerTexto("Identificador: ");
        String nombre = leerTexto("Nombre: ");
        String telefono = leerTexto("Teléfono: ");
        if (clinica.registrarPropietario(id, nombre, telefono)) {
            System.out.println("Propietario registrado.");
        } else {
            System.out.println("Datos vacíos o identificador repetido.");
        }
    }
    private void registrarMascota() {
        if (clinica.listarPropietarios().isEmpty()) {
            System.out.println("Primero registra un propietario.");
            return;
        }
        String idPropietario = leerTexto("Identificador del propietario: ");
        if (clinica.buscarPropietario(idPropietario) == null) {
            System.out.println("Propietario inexistente.");
            return;
        }
        String id = leerTexto("Identificador de mascota: ");
        String nombre = leerTexto("Nombre de mascota: ");
        String especie = leerTexto("Especie: ");
        int edad = leerEnteroNoNegativo("Edad en años: ");
        if (clinica.registrarMascota(id, nombre, especie, edad, idPropietario)) {
            System.out.println("Mascota registrada.");
        } else {
            System.out.println("Datos vacíos o identificador de mascota repetido.");
        }
    }
    private void mostrarPropietarios() {
        if (clinica.listarPropietarios().isEmpty()) { System.out.println("No hay propietarios."); }
        for (Propietario propietario : clinica.listarPropietarios()) {
            System.out.println(propietario.getIdentificador() + " | " + propietario.getNombre()
                    + " | Teléfono: " + propietario.getTelefono());
            int cantidad = 0;
            for (Mascota mascota : clinica.listarMascotas()) {
                if (mascota.getPropietario() == propietario) {
                    System.out.println("  " + mascota.getIdentificador() + " | " + mascota.getNombre()
                            + " | " + mascota.getEspecie() + " | Edad: " + mascota.getEdad());
                    cantidad++;
                }
            }
            if (cantidad == 0) { System.out.println("  Sin mascotas registradas."); }
        }
    }
    private void realizarAtencion() {
        if (clinica.listarMascotas().isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }
        String idMascota = leerTexto("Identificador de mascota: ");
        if (clinica.buscarMascota(idMascota) == null) {
            System.out.println("Mascota inexistente.");
            return;
        }
        mostrarServicios();
        int opcion = leerEnteroNoNegativo("Consulta (1 o 2, 0 para cancelar): ");
        if (opcion == 0) { return; }
        ArrayList<Consulta> consultas = clinica.listarConsultas();
        if (opcion > consultas.size()) {
            System.out.println("Consulta inválida. No se registró la atención.");
            return;
        }
        String motivo = leerTexto("Motivo de la consulta: ");
        Atencion atencion = clinica.crearAtencion(idMascota, motivo);
        if (atencion == null) {
            System.out.println("El motivo es obligatorio.");
            return;
        }
        atencion.seleccionarConsulta(consultas.get(opcion - 1));
        mostrarProcedimientos();
        String codigo = leerTexto("Código de procedimiento (0 para terminar): ");
        while (!codigo.equals("0")) {
            Procedimiento procedimiento = clinica.buscarProcedimiento(codigo);
            if (atencion.agregarProcedimiento(procedimiento)) {
                System.out.println("Procedimiento agregado.");
            } else {
                System.out.println("Procedimiento inexistente.");
            }
            codigo = leerTexto("Código de procedimiento (0 para terminar): ");
        }
        mostrarAtencion(atencion);
        procesarPago(atencion);
    }
    private void procesarPago(Atencion atencion) {
        boolean terminado = false;
        while (!terminado) {
            String opcion = leerTexto("Pago: 1. Efectivo, 2. Tarjeta, 0. Cancelar: ");
            switch (opcion) {
                case "1":
                    long monto = leerEnteroNoNegativo("Monto recibido (0 para cancelar): ");
                    if (monto == 0) {
                        System.out.println("Atención cancelada.");
                        return;
                    }
                    PagoEfectivo pago = new PagoEfectivo(monto);
                    if (clinica.confirmarAtencion(atencion, pago)) {
                        System.out.println("Vuelto: $" + pago.calcularVuelto(atencion.getMontoPagado()));
                        System.out.println("Atención registrada.");
                        terminado = true;
                    } else {
                        System.out.println("Pago insuficiente. Puedes volver a intentar o cancelar.");
                    }
                    break;
                case "2":
                    if (clinica.confirmarAtencion(atencion, new PagoTarjeta())) {
                        System.out.println("Transacción con tarjeta exitosa. Atención registrada.");
                    }
                    terminado = true;
                    break;
                case "0":
                    System.out.println("Atención cancelada.");
                    terminado = true;
                    break;
                default: System.out.println("Opción de pago inválida.");
            }
        }
    }
    private void mostrarAtencion(Atencion atencion) {
        Mascota mascota = atencion.getMascota();
        System.out.println("Atención #" + atencion.getNumero() + " | Mascota: " + mascota.getNombre()
                + " | Propietario: " + mascota.getPropietario().getNombre());
        System.out.println(atencion.getConsulta().obtenerInformacion());
        System.out.println("Motivo: " + atencion.getMotivo());
        if (atencion.listarRegistros().isEmpty()) { System.out.println("Sin procedimientos adicionales."); }
        for (RegistroProcedimiento registro : atencion.listarRegistros()) {
            System.out.println(registro.getProcedimiento().getNombre() + " | $" + registro.getPrecioAplicado());
        }
        System.out.println("Total: $" + atencion.calcularTotal());
        if (atencion.estaPagada()) { System.out.println("Monto pagado: $" + atencion.getMontoPagado()); }
    }
    private void mostrarHistorial() {
        if (clinica.listarHistorial().isEmpty()) { System.out.println("No hay atenciones pagadas."); }
        for (Atencion atencion : clinica.listarHistorial()) { mostrarAtencion(atencion); }
    }
    private void mostrarResumen() {
        System.out.println("Propietarios: " + clinica.listarPropietarios().size());
        System.out.println("Mascotas: " + clinica.listarMascotas().size());
        System.out.println("Atenciones pagadas: " + clinica.listarHistorial().size());
        System.out.println("Procedimientos realizados: " + clinica.contarProcedimientosRealizados());
        System.out.println("Ingresos: $" + clinica.calcularIngresos());
        System.out.println("Promedio por atención: $" + clinica.calcularPromedio());
    }
}
