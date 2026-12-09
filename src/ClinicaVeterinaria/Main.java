package ClinicaVeterinaria;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private Scanner entrada = new Scanner(System.in);
    private Clinica clinica;

    public Main() {
        ArrayList<Consulta> consultas = new ArrayList<>();
        consultas.add(new ConsultaGeneral(15000, 30));
        consultas.add(new ConsultaEspecializada(20000, "Dermatología", 10000));
        ArrayList<Procedimiento> procedimientos = new ArrayList<>();
        procedimientos.add(new Procedimiento("01", "Vacunación", 12000));
        procedimientos.add(new Procedimiento("02", "Desparasitación", 8000));
        procedimientos.add(new Procedimiento("03", "Curación", 10000));
        clinica = new Clinica(consultas, procedimientos);
    }
    public static void main(String[] args) {
        Main programa = new Main();
        programa.ejecutar();
        programa.entrada.close();
    }
    private void ejecutar() {
        String opcion;
        do {
            System.out.println("\n=== Clínica veterinaria ===");
            System.out.println("1. Mostrar servicios y procedimientos");
            System.out.println("2. Registrar propietario");
            System.out.println("3. Registrar mascota");
            System.out.println("4. Mostrar propietarios y mascotas");
            System.out.println("5. Realizar atención veterinaria");
            System.out.println("6. Mostrar historial");
            System.out.println("7. Mostrar resumen de la jornada");
            System.out.println("8. Salir");
            opcion = leerTexto("Opción: ");
            switch (opcion) {
                case "1": mostrarServicios(); break;
                case "2": registrarPropietario(); break;
                case "3": registrarMascota(); break;
                case "4": mostrarPropietarios(); break;
                case "5": realizarAtencion(); break;
                case "6": mostrarHistorial(); break;
                case "7": mostrarResumen(); break;
                case "8": System.out.println("Fin del programa."); break;
                default: System.out.println("Opción inválida.");
            }
        } while (!opcion.equals("8"));
    }
    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }
    private int leerEnteroNoNegativo(String mensaje) {
        int numero = -1;
        while (numero < 0) {
            System.out.print(mensaje);
            if (entrada.hasNextInt()) {
                numero = entrada.nextInt();
                if (numero < 0) { System.out.println("El número no puede ser negativo."); }
            } else {
                System.out.println("Ingresa un número entero válido.");
            }
            // Consumir la línea para que la siguiente lectura de texto funcione.
            entrada.nextLine();
        }
        return numero;
    }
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
