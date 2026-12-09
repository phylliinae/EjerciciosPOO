package UrgenciasMedicas;

import java.util.ArrayList;
import java.util.Scanner;

public class AplicacionUrgencias {
    private Scanner entrada;
    private Hospital hospital;
    private SistemaAsignacion sistemaAsignacion;

    public AplicacionUrgencias() {
        entrada = new Scanner(System.in);
        hospital = new Hospital();
        sistemaAsignacion = new SistemaAsignacion();
    }
    public void ejecutar() {
        System.out.println("Simulación académica: las prioridades se ingresan manualmente.");
        System.out.println("Solo la opción 4 asigna pacientes. La opción 5 avanza el tiempo.");
        String opcion;
        do {
            mostrarMenu();
            opcion = leerTexto("Opción: ");
            switch (opcion) {
                case "1":
                    mostrarMedicos();
                    break;
                case "2":
                    registrarPaciente();
                    break;
                case "3":
                    mostrarPacientesEnEspera();
                    break;
                case "4":
                    asignarPacientes();
                    break;
                case "5":
                    avanzarTurno();
                    break;
                case "6":
                    mostrarAtencionesEnCurso();
                    break;
                case "7":
                    mostrarHistorial();
                    break;
                case "8":
                    mostrarEstadisticas();
                    break;
                case "9":
                    mostrarEjemploGuiado();
                    break;
                case "0":
                    System.out.println("Fin de la simulación.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (!opcion.equals("0"));
        entrada.close();
    }
    private void mostrarMenu() {
        System.out.println("\n=== Urgencias médicas | Turno " + hospital.getTurnoActual() + " ===");
        System.out.println("1. Mostrar médicos y disponibilidad");
        System.out.println("2. Registrar nuevo paciente");
        System.out.println("3. Mostrar pacientes en espera");
        System.out.println("4. Asignar pacientes a médicos disponibles");
        System.out.println("5. Avanzar un turno de simulación");
        System.out.println("6. Mostrar pacientes en atención");
        System.out.println("7. Mostrar historial de atenciones finalizadas");
        System.out.println("8. Mostrar estadísticas de la jornada");
        System.out.println("9. Mostrar ejemplo guiado (no modifica la jornada)");
        System.out.println("0. Salir");
    }
    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }
    private String leerTextoObligatorio(String mensaje) {
        String texto = leerTexto(mensaje);
        while (texto.isEmpty()) {
            System.out.println("Este dato no puede quedar vacío.");
            texto = leerTexto(mensaje);
        }
        return texto;
    }
    private int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            if (entrada.hasNextInt()) {
                int numero = entrada.nextInt();
                entrada.nextLine();
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.println("Ingresa un valor entre " + minimo + " y " + maximo + ".");
            } else {
                entrada.nextLine();
                System.out.println("Debes ingresar un número entero.");
            }
        }
    }
    private void mostrarMedicos() {
        for (Medico medico : hospital.listarMedicos()) {
            String estado = "Ocupado";
            if (medico.estaDisponible()) {
                estado = "Disponible";
            }
            System.out.println(medico.getIdentificador() + " | " + medico.getNombre()
                    + " | " + medico.getTipo() + " | " + estado);
        }
    }
    private void registrarPaciente() {
        String identificador = leerTextoObligatorio("Identificador: ");
        if (hospital.buscarPaciente(identificador) != null) {
            System.out.println("Ya existe un paciente con ese identificador en la jornada.");
            return;
        }
        String nombre = leerTextoObligatorio("Nombre: ");
        int edad = leerEntero("Edad (0 a 120): ", 0, 120);
        String motivo = leerTextoObligatorio("Motivo de consulta: ");
        System.out.println("1. Crítico (4 turnos) | 2. Alto (3) | 3. Medio (2) | 4. Bajo (1)");
        int prioridad = leerEntero("Prioridad: ", 1, 4);
        Paciente paciente = new Paciente(identificador, nombre, edad, motivo,
                prioridad, hospital.getTurnoActual());
        if (hospital.registrarPaciente(paciente)) {
            System.out.println("Paciente registrado en el turno " + hospital.getTurnoActual() + ".");
        } else {
            System.out.println("No se pudo registrar: revisa los datos del paciente.");
        }
    }
    private void mostrarPacientesEnEspera() {
        ArrayList<Paciente> pacientes = hospital.listarEsperaOrdenada();
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes en espera.");
            return;
        }
        for (Paciente paciente : pacientes) {
            int esperaActual = hospital.getTurnoActual() - paciente.getTurnoLlegada();
            System.out.println(paciente.getIdentificador() + " | " + paciente.getNombre()
                    + " | Edad: " + paciente.getEdad() + " | Motivo: " + paciente.getMotivoConsulta()
                    + " | Prioridad: " + paciente.getPrioridad() + " - " + paciente.getNombrePrioridad()
                    + " | Llegada: " + paciente.getTurnoLlegada() + " | Espera actual: " + esperaActual);
        }
    }
    private void asignarPacientes() {
        if (hospital.listarPacientesEnEspera().isEmpty()) {
            System.out.println("No hay pacientes en espera.");
            return;
        }
        if (!hospital.hayMedicosDisponibles()) {
            System.out.println("Todos los médicos están ocupados. Los pacientes siguen esperando.");
            return;
        }
        System.out.println("1. Seleccionar comparando prioridades");
        System.out.println("2. Seleccionar revisando los niveles del 1 al 4");
        System.out.println("Ambas alternativas respetan gravedad y orden de llegada.");
        int opcion = leerEntero("Forma de selección: ", 1, 2);
        EstrategiaSeleccion estrategia;
        if (opcion == 1) {
            estrategia = new SeleccionPorPrioridad();
        } else {
            estrategia = new SeleccionPorNiveles();
        }
        ArrayList<Atencion> nuevas = sistemaAsignacion.asignarPacientes(hospital, estrategia);
        for (Atencion atencion : nuevas) {
            System.out.println("Asignado: " + atencion.getPaciente().getNombre()
                    + " | Médico: " + atencion.getMedico().getIdentificador()
                    + " | Inicio: " + atencion.getTurnoInicio()
                    + " | Duración: " + atencion.getTurnosRestantes()
                    + " | Espera: " + atencion.calcularTiempoEspera());
        }
        if (nuevas.isEmpty()) {
            System.out.println("No hay médicos compatibles disponibles para los pacientes en espera.");
        }
        System.out.println("Nuevas atenciones: " + nuevas.size());
        System.out.println("Pacientes que siguen esperando: " + hospital.listarPacientesEnEspera().size());
        System.out.println("El tiempo de estas atenciones se descontará al avanzar el siguiente turno.");
    }
    private void avanzarTurno() {
        ArrayList<Atencion> finalizadas = hospital.avanzarTurno();
        System.out.println("Turno actual: " + hospital.getTurnoActual());
        for (Atencion atencion : finalizadas) {
            System.out.println("Finalizó: " + atencion.getPaciente().getNombre()
                    + " | Médico liberado: " + atencion.getMedico().getIdentificador()
                    + " | Turno de fin: " + atencion.getTurnoFin());
        }
        if (finalizadas.isEmpty()) {
            System.out.println("No finalizaron atenciones en este turno.");
        }
        System.out.println("Para asignar pacientes en espera, utiliza la opción 4.");
    }
    private void mostrarAtencionesEnCurso() {
        if (hospital.listarAtencionesEnCurso().isEmpty()) {
            System.out.println("No hay pacientes actualmente en atención.");
            return;
        }
        for (Atencion atencion : hospital.listarAtencionesEnCurso()) {
            mostrarResumenAtencion(atencion);
            System.out.println("Turnos restantes: " + atencion.getTurnosRestantes());
            mostrarSeguimiento(atencion);
        }
    }
    private void mostrarResumenAtencion(Atencion atencion) {
        Paciente paciente = atencion.getPaciente();
        System.out.println(paciente.getIdentificador() + " | " + paciente.getNombre()
                + " | Prioridad: " + paciente.getNombrePrioridad()
                + " | Médico: " + atencion.getMedico().getIdentificador()
                + " - " + atencion.getMedico().getNombre()
                + " | Llegada: " + paciente.getTurnoLlegada()
                + " | Inicio: " + atencion.getTurnoInicio()
                + " | Tiempo de espera: " + atencion.calcularTiempoEspera());
    }
    private void mostrarSeguimiento(Atencion atencion) {
        for (RegistroSeguimiento registro : atencion.listarSeguimiento()) {
            System.out.println("  Turno " + registro.getTurno() + ": " + registro.getDescripcion()
                    + " | Restantes: " + registro.getTurnosRestantes());
        }
    }
    private void mostrarHistorial() {
        if (hospital.listarHistorial().isEmpty()) {
            System.out.println("El historial está vacío.");
            return;
        }
        for (Atencion atencion : hospital.listarHistorial()) {
            mostrarResumenAtencion(atencion);
            System.out.println("Turno de fin: " + atencion.getTurnoFin());
            mostrarSeguimiento(atencion);
        }
    }
    private void mostrarEstadisticas() {
        System.out.println("=== Resumen de la jornada | Turno " + hospital.getTurnoActual() + " ===");
        System.out.println("Pacientes registrados: " + hospital.contarPacientes());
        System.out.println("Pacientes en espera: " + hospital.listarPacientesEnEspera().size());
        System.out.println("Pacientes en atención: " + hospital.listarAtencionesEnCurso().size());
        System.out.println("Atenciones finalizadas: " + hospital.listarHistorial().size());
        for (Medico medico : hospital.listarMedicos()) {
            System.out.println("Finalizadas por " + medico.getIdentificador() + ": "
                    + hospital.contarFinalizadasPorMedico(medico));
        }
        System.out.println("Espera promedio (atenciones iniciadas): " + hospital.calcularPromedioEspera());
        for (int nivel = 1; nivel <= 4; nivel++) {
            System.out.println("Pacientes de prioridad " + nivel + ": "
                    + hospital.contarPacientesPorPrioridad(nivel));
        }
    }
    private void mostrarEjemploGuiado() {
        System.out.println("=== Ejemplo para reproducir desde una jornada nueva ===");
        System.out.println("Esta guía no agrega pacientes ni avanza el tiempo de tu jornada.");
        System.out.println("Turno 0: registra Ana (A, prioridad 4), Pedro (P, prioridad 2) y María (M, prioridad 1).");
        System.out.println("Ingresa una edad válida y un motivo para cada paciente. Elige 3 para ver la espera.");
        System.out.println("Orden: María, Pedro, Ana. Elige 4 y selección 1.");
        System.out.println("María inicia con E1, Pedro con G1 y Ana con G2. Todos esperan 0 turnos.");
        System.out.println("Turno 1: elige 5. Ana termina. Registra Juan (J, prioridad 3) y asígnalo con 4 y 1.");
        System.out.println("Juan inicia con G2 y espera 0. Los tres médicos quedan ocupados.");
        System.out.println("Turno 2: elige 5. Registra Sofía (S, prioridad 1) e intenta asignar con 4.");
        System.out.println("Sofía espera: el especialista y los generales están ocupados.");
        System.out.println("Turno 3: elige 5. Pedro y Juan terminan; G1 y G2 quedan libres.");
        System.out.println("Si eliges 4 y 1, Sofía sigue esperando: los generales no atienden casos críticos.");
        System.out.println("Turno 4: elige 5. María termina. Elige 4 y 1: Sofía inicia con E1.");
        System.out.println("Espera de Sofía = 4 - 2 = 2 turnos. Aún le quedan los 4 turnos completos de atención.");
        System.out.println("Turnos 5, 6, 7 y 8: elige 5 cuatro veces. Sofía termina en el turno 8.");
        System.out.println("Elige 7 para ver el historial y 8 para el resumen.");
        System.out.println("Resultado: 5 registrados, 0 en espera, 0 en atención y 5 finalizados.");
        System.out.println("Finalizadas por médico: G1 = 1, G2 = 2, E1 = 2.");
        System.out.println("Por prioridad: nivel 1 = 2; niveles 2, 3 y 4 = 1 cada uno.");
        System.out.println("Espera promedio = (0 + 0 + 0 + 0 + 2) / 5 = 0.4 turnos.");
    }
}
