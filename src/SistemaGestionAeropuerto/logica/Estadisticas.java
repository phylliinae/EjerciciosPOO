package SistemaGestionAeropuerto.logica;

import java.util.ArrayList;
import SistemaGestionAeropuerto.dominio.*;

public class Estadisticas {
    // Dependencia: consulta un aeropuerto recibido, sin guardarlo como atributo.
    public ArrayList<String> generarResumen(Aeropuerto aeropuerto) {
        int finalizados = 0;
        int cancelados = 0;
        int retrasados = 0;
        int emergencias = 0;
        int transportados = 0;
        long sumaRetrasos = 0;
        for (Vuelo vuelo : aeropuerto.getVuelos()) {
            if (vuelo.estaActivo() && vuelo.calcularRetraso(aeropuerto.getTurnoActual()) > 0) { retrasados++; }
            if (vuelo.getEstado() == EstadoVuelo.CANCELADO) { cancelados++; }
            if (vuelo.getEstado() == EstadoVuelo.FINALIZADO) {
                finalizados++;
                sumaRetrasos += vuelo.calcularRetraso(aeropuerto.getTurnoActual());
                if (vuelo.getPrioridad() == Prioridad.EMERGENCIA) { emergencias++; }
                if (vuelo.getTipoOperacion() == TipoOperacion.SALIDA) { transportados += vuelo.getCantidadPasajeros(); }
            }
        }
        double promedio = 0;
        if (finalizados > 0) { promedio = (double) sumaRetrasos / finalizados; }
        ArrayList<String> resumen = new ArrayList<String>();
        resumen.add("Turno actual: " + aeropuerto.getTurnoActual());
        resumen.add("Vuelos registrados: " + aeropuerto.getVuelos().size());
        resumen.add("Vuelos finalizados: " + finalizados);
        resumen.add("Vuelos cancelados: " + cancelados);
        resumen.add("Vuelos actualmente retrasados: " + retrasados);
        resumen.add("Aterrizajes de emergencia atendidos: " + emergencias);
        resumen.add("Retraso promedio de finalizados: " + String.format("%.2f", promedio) + " turnos");
        resumen.add("Pasajeros transportados en salidas: " + transportados);
        for (Pista pista : aeropuerto.getPistas()) {
            resumen.add("Operaciones finalizadas en " + pista.getCodigo() + ": " + pista.getOperacionesRealizadas());
        }
        return resumen;
    }
}
