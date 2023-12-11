package test.java;

import org.junit.jupiter.api.Test;

import triunityhr.model.Pago;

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

    // Add more test methods here to test other functionalities of the Pago class

}