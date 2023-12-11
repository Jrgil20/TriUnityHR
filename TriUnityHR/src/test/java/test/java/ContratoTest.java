package test.java;

import org.junit.jupiter.api.Test;
import triunityhr.model.Contrato;
import triunityhr.model.HorarioLaboral;
import triunityhr.model.Salario;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class ContratoTest {

    @Test
    public void testSetAndGetIdContrato() {
        // Arrange
        Contrato contrato = new Contrato(null, null, null, null, null, 0, null);
        String idContrato = "1";

        // Act
        contrato.setIdContrato(idContrato);
        String result = contrato.getIdContrato();

        // Assert
        assertEquals(idContrato, result);
    }

    @Test
    public void testSetAndGetTipoContrato() {
        // Arrange
        Contrato contrato = new Contrato(null, null, null, null, null, 0, null);
        String tipoContrato = "Tipo Contrato";

        // Act
        contrato.setTipoContrato(tipoContrato);
        String result = contrato.getTipoContrato();

        // Assert
        assertEquals(tipoContrato, result);
    }

    @Test
    public void testSetAndGetFechaDeInicio() {
        // Arrange
        Contrato contrato = new Contrato(null, null, null, null, null, 0, null);
        Date fechaDeInicio = new Date(2021, 1, 1);

        // Act
        contrato.setFechaDeInicio(fechaDeInicio);
        Date result = contrato.getFechaDeInicio();

        // Assert
        assertEquals(fechaDeInicio, result);
    }

    @Test
    public void testSetAndGetFechaFinal() {
        // Arrange
        Contrato contrato = new Contrato(null, null, null, null, null, 0, null);
        Date fechaFinal = new Date(2022, 1, 1);

        // Act
        contrato.setFechaFinal(fechaFinal);
        Date result = contrato.getFechaFinal();

        // Assert
        assertEquals(fechaFinal, result);
    }

    @Test
    public void testSetAndGetSalario() {
        // Arrange
        Contrato contrato = new Contrato(null, null, null, null, null, 0, null);
        Salario salario = new Salario(0, null, null);

        // Act
        contrato.setSalario(salario);
        Salario result = contrato.getSalario();

        // Assert
        assertEquals(salario, result);
    }

    @Test
    public void testSetAndGetTiempoLibre() {
        // Arrange
        Contrato contrato = new Contrato(null, null, null, null, null, 0, null);
        int tiempoLibre = 10;

        // Act
        contrato.setTiempoLibre(tiempoLibre);
        int result = contrato.getTiempoLibre();

        // Assert
        assertEquals(tiempoLibre, result);
    }

    @Test
    public void testSetAndGetHorarioLaboral() {
        // Arrange
        Contrato contrato = new Contrato(null, null, null, null, null, 0, null);
        HorarioLaboral horario = new HorarioLaboral(null, null, null, null, 0);

        // Act
        contrato.setHorarioLaboral(horario);
        HorarioLaboral result = contrato.getHorarioLaboral();

        // Assert
        assertEquals(horario, result);
    }
    // Agrega más pruebas según tus necesidades

}