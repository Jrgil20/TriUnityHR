package test.java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RegExValidatorTest {

    @Test
    public void testValidarCorreo_ValidEmail_ReturnsTrue() {
        // Arrange
        String correo = "test@example.com";

        // Act
        boolean result = RegExValidator.validarCorreo(correo);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testValidarCorreo_InvalidEmail_ReturnsFalse() {
        // Arrange
        String correo = "invalid_email";

        // Act
        boolean result = RegExValidator.validarCorreo(correo);

        // Assert
        assertFalse(result);
    }

    @Test
    public void testValidarTelefono_ValidPhoneNumber_ReturnsTrue() {
        // Arrange
        String telefono = "1234567890";

        // Act
        boolean result = RegExValidator.validarTelefono(telefono);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testValidarTelefono_InvalidPhoneNumber_ReturnsFalse() {
        // Arrange
        String telefono = "12345";

        // Act
        boolean result = RegExValidator.validarTelefono(telefono);

        // Assert
        assertFalse(result);
    }

    @Test
    public void testValidarNombre_ValidName_ReturnsTrue() {
        // Arrange
        String nombre = "John Doe";

        // Act
        boolean result = RegExValidator.validarNombre(nombre);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testValidarNombre_InvalidName_ReturnsFalse() {
        // Arrange
        String nombre = "12345";

        // Act
        boolean result = RegExValidator.validarNombre(nombre);

        // Assert
        assertFalse(result);
    }

    @Test
    public void testValidarDireccion_ValidAddress_ReturnsTrue() {
        // Arrange
        String direccion = "123 Main St";

        // Act
        boolean result = RegExValidator.validarDireccion(direccion);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testValidarDireccion_InvalidAddress_ReturnsFalse() {
        // Arrange
        String direccion = "Address with special characters #";

        // Act
        boolean result = RegExValidator.validarDireccion(direccion);

        // Assert
        assertFalse(result);
    }

    @Test
    public void testValidarCadenaAlfanumerica_ValidString_ReturnsTrue() {
        // Arrange
        String cadena = "abc123";

        // Act
        boolean result = RegExValidator.validarCadenaAlfanumerica(cadena);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testValidarCadenaAlfanumerica_InvalidString_ReturnsFalse() {
        // Arrange
        String cadena = "abc!@#";

        // Act
        boolean result = RegExValidator.validarCadenaAlfanumerica(cadena);

        // Assert
        assertFalse(result);
    }
}