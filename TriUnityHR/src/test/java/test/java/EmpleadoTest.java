package test.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import triunityhr.model.Contrato;
import triunityhr.model.Empleado;
import triunityhr.model.HorarioLaboral;

import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoTest {

    private Empleado empleado;

    @BeforeEach
    public void setUp() {
        String nombre = "John Doe";
        int edad = 30;
        char sexo = 'M';
        String nacionalidad = "USA";
        int identificacion = 123456789;
        String direccion = "123 Main St";
        String telefono = "555-1234";
        String correo = "john.doe@example.com";
        String estadoCivil = "Soltero";
        String escolaridad = "Universidad";
        String profesion = "Ingeniero";
        String iDdeEmpleado = "E001";
        ArrayList<String> experienciaLaboral = new ArrayList<>();
        String fechaDeContratacion = "2022-01-01";
        ArrayList<String> habilidades = new ArrayList<>();
        String departamento = "Ventas";
        ArrayList<String> beneficios = new ArrayList<>();
        ArrayList<String> reconocimientos = new ArrayList<>();
        String puesto = "Vendedor";

        empleado = new Empleado(nombre, edad, sexo, nacionalidad, identificacion, direccion, telefono, correo,
                estadoCivil, escolaridad, profesion, iDdeEmpleado, experienciaLaboral, fechaDeContratacion,
                habilidades, departamento, beneficios, reconocimientos, puesto);
    }

    @Test
    public void testGetIDdeEmpleado() {
        // Arrange
        String expectedID = "E001";

        // Act
        String actualID = empleado.getIDdeEmpleado();

        // Assert
        assertEquals(expectedID, actualID);
    }

    @Test
    public void testSetIDdeEmpleado() {
        // Arrange
        String newID = "E002";

        // Act
        empleado.setIDdeEmpleado(newID);

        // Assert
        assertEquals(newID, empleado.getIDdeEmpleado());
    }

    @Test
    public void testGetExperienciaLaboral() {
        // Arrange
        ArrayList<String> expectedExperienciaLaboral = new ArrayList<>();

        // Act
        ArrayList<String> actualExperienciaLaboral = empleado.getExperienciaLaboral();

        // Assert
        assertEquals(expectedExperienciaLaboral, actualExperienciaLaboral);
    }

    @Test
    public void testSetExperienciaLaboral() {
        // Arrange
        ArrayList<String> newExperienciaLaboral = new ArrayList<>();
        newExperienciaLaboral.add("Experiencia 1");
        newExperienciaLaboral.add("Experiencia 2");

        // Act
        empleado.setExperienciaLaboral(newExperienciaLaboral);

        // Assert
        assertEquals(newExperienciaLaboral, empleado.getExperienciaLaboral());
    }

    @Test
    public void testRegistrarEntradaConHora() {
        // Arrange
        Time inicio = Time.valueOf("09:00:00");
        Time fin = Time.valueOf("17:00:00");
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, null, null, 0);
        Contrato contrato = new Contrato("C001", "Fijo", new Date(), new Date(), null, 15, horario);
        empleado.agregarContrato(contrato);

        Time horaEntrada = Time.valueOf("08:55:00");

        // Act
        empleado.registrarEntrada(horaEntrada);

        // Assert
        assertEquals(horaEntrada, horario.getEntrada());
    }

    @Test
    public void testRegistrarSalidaConHorasExtra() {
        // Arrange
        Time inicio = Time.valueOf("09:00:00");
        Time fin = Time.valueOf("17:00:00");
        Time entrada = Time.valueOf("08:00:00");
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, entrada, null, 0);
        Contrato contrato = new Contrato("C002", "Fijo", new Date(), new Date(), null, 15, horario);
        empleado.agregarContrato(contrato);

        Time horaSalida = Time.valueOf("18:00:00"); // 10 hrs trabajadas vs 8 hrs jornada = 2 hrs extra

        // Act
        empleado.registrarSalida(horaSalida);

        // Assert
        assertEquals(horaSalida, horario.getSalida());
        assertEquals(2, horario.getHorasExtra());
    }

    @Test
    public void testRegistrarEntradaSalidaSinContratos() {
        // Arrange: empleado sin contratos
        assertDoesNotThrow(() -> {
            empleado.registrarEntrada();
            empleado.registrarSalida();
        });
    }

    @Test
    public void testRegistrarEntradaHoraActual() {
        // Arrange
        Time inicio = Time.valueOf("09:00:00");
        Time fin = Time.valueOf("17:00:00");
        HorarioLaboral horario = new HorarioLaboral(inicio, fin, null, null, 0);
        Contrato contrato = new Contrato("C003", "Fijo", new Date(), new Date(), null, 15, horario);
        empleado.agregarContrato(contrato);

        // Act
        empleado.registrarEntrada();

        // Assert
        assertNotNull(horario.getEntrada());
    }
}