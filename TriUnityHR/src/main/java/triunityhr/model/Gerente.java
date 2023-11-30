package triunityhr.model;

import java.util.ArrayList;
import java.util.List;

public class Gerente extends Empleado {
    // Atributos
    private List<Permiso> Permisos;

    // Constructor
    public Gerente() {
        super();
        Permisos = new ArrayList<>();
    }

    // Getters y Setters
    public List<Permiso> getPermisos() {
        return Permisos;
    }

    public void setPermisos(List<Permiso> permisos) {
        Permisos = permisos;
    }
}
