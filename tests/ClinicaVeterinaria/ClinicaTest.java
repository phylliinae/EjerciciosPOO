package ClinicaVeterinaria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class ClinicaTest {
    private Clinica clinica;
    private ConsultaGeneral general;

    @BeforeEach
    void prepararClinica() {
        general = new ConsultaGeneral(15000, 30);
        ArrayList<Consulta> consultas = new ArrayList<>();
        consultas.add(general);
        ArrayList<Procedimiento> procedimientos = new ArrayList<>();
        procedimientos.add(new Procedimiento("01", "Vacunación", 12000));
        procedimientos.add(new Procedimiento("02", "Desparasitación", 8000));
        clinica = new Clinica(consultas, procedimientos);
        clinica.registrarPropietario("P1", "Ana", "912345678");
        clinica.registrarMascota("M1", "Luna", "Perro", 3, "P1");
    }
    private Atencion crearAtencionCompleta() {
        Atencion atencion = clinica.crearAtencion("M1", "Control preventivo");
        atencion.seleccionarConsulta(general);
        atencion.agregarProcedimiento(clinica.buscarProcedimiento("01"));
        atencion.agregarProcedimiento(clinica.buscarProcedimiento("02"));
        return atencion;
    }
    @Test
    @DisplayName("Consulta general y dos procedimientos cuestan 35000")
    void calculaCostoCompleto() {
        // Arrange
        Atencion atencion = crearAtencionCompleta();
        // Act
        long total = atencion.calcularTotal();
        // Assert
        assertEquals(15000, general.calcularCosto());
        assertEquals(35000, total);
    }
    @Test
    @DisplayName("La consulta especializada suma el recargo")
    void aplicaRecargo() {
        // Arrange
        Consulta consulta = new ConsultaEspecializada(20000, "Dermatología", 10000);
        // Act
        long costo = consulta.calcularCosto();
        // Assert
        assertEquals(30000, costo);
    }
    @Test
    @DisplayName("Un pago de 40000 registra la atención y entrega 5000 de vuelto")
    void aceptaPagoSuficiente() {
        // Arrange
        Atencion atencion = crearAtencionCompleta();
        PagoEfectivo pago = new PagoEfectivo(40000);
        // Act
        boolean aceptado = clinica.confirmarAtencion(atencion, pago);
        // Assert
        assertTrue(aceptado);
        assertEquals(5000, pago.calcularVuelto(atencion.getMontoPagado()));
        assertEquals(1, clinica.listarHistorial().size());
        assertEquals(2, clinica.contarProcedimientosRealizados());
        assertEquals(35000, clinica.calcularIngresos());
        assertEquals(35000.0, clinica.calcularPromedio());
    }
    @Test
    @DisplayName("Un pago insuficiente no registra la atención")
    void rechazaPagoInsuficiente() {
        // Arrange
        Atencion atencion = crearAtencionCompleta();
        PagoEfectivo pago = new PagoEfectivo(30000);
        // Act
        boolean aceptado = clinica.confirmarAtencion(atencion, pago);
        // Assert
        assertFalse(aceptado);
        assertFalse(atencion.estaPagada());
        assertTrue(clinica.listarHistorial().isEmpty());
        assertEquals(0, clinica.calcularIngresos());
    }
    @Test
    @DisplayName("Sin atenciones, los ingresos y el promedio son cero")
    void calculaRecaudacionSinAtenciones() {
        // Arrange: clínica preparada sin atenciones.
        // Act
        long ingresos = clinica.calcularIngresos();
        double promedio = clinica.calcularPromedio();
        // Assert
        assertEquals(0, ingresos);
        assertEquals(0.0, promedio);
    }
}
