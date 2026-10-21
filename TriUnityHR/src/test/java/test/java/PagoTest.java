package test.java;

import org.junit.jupiter.api.Test;
import triunityhr.model.Empleado;
import triunityhr.model.Pago;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class PagoTest {

    @Test
    public void testGettersAndSetters() {
        // Arrange
        int idDepago = 1;
        Date fechaDePago = new Date();
        double montoDePago = 100.0;
        String tipoDePago = "Efectivo";
        String detallesDelPago = "Detalles del pago";
        String estatusDelPago = "Pendiente";
        Date fechaDeProcesamiento = new Date();

        // Act
        Pago pago = new Pago(idDepago, fechaDePago, montoDePago, tipoDePago, detallesDelPago, estatusDelPago, fechaDeProcesamiento);

        // Assert
        assertEquals(idDepago, pago.getIdDepago());
        assertEquals(fechaDePago, pago.getFechaDePago());
        assertEquals(montoDePago, pago.getMontoDePago());
        assertEquals(tipoDePago, pago.getTipoDePago());
        assertEquals(detallesDelPago, pago.getDetallesDelPago());
        assertEquals(estatusDelPago, pago.getEstatusDelPago());
        assertEquals(fechaDeProcesamiento, pago.getFechaDeProcesamiento());
    }

    @Test
    public void testGenerarReciboExitoso() throws IOException {
        // Arrange
        int idDepago = 101;
        Date fechaDePago = new Date();
        double montoDePago = 1500.50;
        String tipoDePago = "Transferencia";
        String detallesDelPago = "Pago de nómina quincenal";
        String estatusDelPago = "Completado";
        Date fechaDeProcesamiento = new Date();

        Pago pago = new Pago(idDepago, fechaDePago, montoDePago, tipoDePago, detallesDelPago, estatusDelPago, fechaDeProcesamiento);

        Empleado empleado = new Empleado();
        empleado.setNombre("Carlos Pérez");
        empleado.setIdentificacion(12345678);
        empleado.setDepartamento("Tecnología");
        empleado.setPuesto("Desarrollador Senior");

        File reciboFile = new File("recibo_pago_" + idDepago + ".txt");
        if (reciboFile.exists()) {
            reciboFile.delete();
        }

        // Act
        pago.generarRecibo(empleado);

        // Assert
        assertTrue(reciboFile.exists(), "El archivo de recibo debe haberse generado");
        String contenido = Files.readString(reciboFile.toPath());
        assertTrue(contenido.contains("ID de Pago: 101"));
        assertTrue(contenido.contains("Carlos Pérez"));
        assertTrue(contenido.contains("12345678"));
        assertTrue(contenido.contains("Tecnología"));
        assertTrue(contenido.contains("Desarrollador Senior"));
        assertTrue(contenido.contains("1500.50") || contenido.contains("1500,50"));
        assertTrue(contenido.contains("Transferencia"));
        assertTrue(contenido.contains("Completado"));

        // Cleanup
        reciboFile.delete();
    }

    @Test
    public void testGenerarReciboConEmpleadoNulo() {
        // Arrange
        Pago pago = new Pago(102, new Date(), 500.0, "Efectivo", "Anticipo", "Pendiente", new Date());

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pago.generarRecibo(null);
        });

        assertEquals("El empleado no puede ser nulo", exception.getMessage());
    }
}