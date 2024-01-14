
package triunityhr.controller;

import java.util.regex.*;

/**
 * The RegExValidator class provides methods for validating different types of input using regular expressions.
 */
public class RegExValidator{

    /**
     * Validates an email address.
     * 
     * @param correo The email address to be validated.
     * @return true if the email address is valid, false otherwise.
     */
    public static boolean validarCorreo(String correo) {
        Pattern pattern = Pattern.compile("^([A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})$");
        Matcher matcher = pattern.matcher(correo);

        return matcher.matches();
    }
    
    /**
     * Validates a phone number.
     * 
     * @param telefono The phone number to be validated.
     * @return true if the phone number is valid, false otherwise.
     */
    public static boolean validarTelefono(String telefono) {
        Pattern pattern = Pattern.compile("^([0-9]{10})$");
        Matcher matcher = pattern.matcher(telefono);

        return matcher.matches();
    }

    /**
     * Validates a name.
     * 
     * @param nombre The name to be validated.
     * @return true if the name is valid, false otherwise.
     */
    public static boolean validarNombre(String nombre) {
        Pattern pattern = Pattern.compile("^([A-Za-zÑñÁáÉéÍíÓóÚú][A-Za-zÑñÁáÉéÍíÓóÚú- ]+[A-Za-zÑñÁáÉéÍíÓóÚú]?)$");
        Matcher matcher = pattern.matcher(nombre);

        return matcher.matches();
    }

    /**
     * Validates an address.
     * 
     * @param direccion The address to be validated.
     * @return true if the address is valid, false otherwise.
     */
    public static boolean validarDireccion(String direccion) {
        Pattern pattern = Pattern.compile("^[A-Za-z0-9- ]+$");
        Matcher matcher = pattern.matcher(direccion);

        return matcher.matches();
    }

    /**
     * Validates an alphanumeric string.
     * 
     * @param cadena The string to be validated.
     * @return true if the string is valid, false otherwise.
     */
    public static boolean validarCadenaAlfanumerica(String cadena) {
        Pattern pattern = Pattern.compile("^[a-zA-Z0-9]+$");
        Matcher matcher = pattern.matcher(cadena);

        return matcher.matches();
    }
}