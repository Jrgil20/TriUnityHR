package test.java;

import org.junit.jupiter.api.Test;
import triunityhr.model.Gerente;
import triunityhr.model.PlanDeContratacion;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class PlanDeContratacionTest {

    @Test
    public void testGetPeriodo() {
        // Arrange
        Date periodo = new Date();
        String[] vacantes = {"Vacante 1", "Vacante 2"};
        String[] contratacionRequerida = {"Requisito 1", "Requisito 2"};
        Gerente responsable = new Gerente("Nombre del gerente", 25, 'm', "vzl", 1000, "av.", "04", "@", "soltero", "Universidad", null, null,null, null, null, null, null, null, "Gerente");

        PlanDeContratacion plan = new PlanDeContratacion(periodo, vacantes, contratacionRequerida, responsable);

        // Act
        Date result = plan.getPeriodo();

        // Assert
        assertEquals(periodo, result);
    }

    @Test
    public void testSetPeriodo() {
        // Arrange
        Date periodo = new Date();
        String[] vacantes = {"Vacante 1", "Vacante 2"};
        String[] contratacionRequerida = {"Requisito 1", "Requisito 2"};
        Gerente responsable = new Gerente("Nombre del gerente", 25, 'm', "vzl", 1000, "av.", "04", "@", "soltero", "Universidad", null, null, null, null, null, null, null, null, "Gerente");

        PlanDeContratacion plan = new PlanDeContratacion(periodo, vacantes, contratacionRequerida, responsable);

        // Act
        Date newPeriodo = new Date();
        plan.setPeriodo(newPeriodo);

        // Assert
        assertEquals(newPeriodo, plan.getPeriodo());
    }

    // Agrega más pruebas para los demás métodos y atributos de la clase PlanDeContratacion
}