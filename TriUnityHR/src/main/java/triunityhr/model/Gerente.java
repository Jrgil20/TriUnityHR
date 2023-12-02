package triunityhr.model;

import java.util.ArrayList;
import java.util.Set;

public class Gerente extends Empleado {
    // Atributos
    private Set<Permiso> Permisos;

    // Constructor
    public Gerente(String nombre,int edad, char sexo, String Nacionalidad, int Identificacion,
    String direccion, String telefono, String correo, String estadoCivil, String escolaridad, 
    String profesion, String iDdeEmpleado, ArrayList<String> experienciaLaboral, 
    String fechaDeContratacion, ArrayList<String> contratos, ArrayList<String> habilidades, 
    String departamento, ArrayList<String> beneficios, ArrayList<String> reconocimientos,
    String puesto,Set<Permiso> Permisos) {
        super( nombre,  edad, sexo, Nacionalidad, Identificacion, direccion, telefono, correo, estadoCivil, escolaridad, profesion, iDdeEmpleado, experienciaLaboral, fechaDeContratacion, contratos, habilidades, departamento, beneficios, reconocimientos, puesto);
        this.Permisos = Permisos;
    }

    // Getters y Setters
    public Set<Permiso> getPermisos() {
        return Permisos;
    }

    public void setPermisos(Set<Permiso> permisos) {
        Permisos = permisos;
    }
}
