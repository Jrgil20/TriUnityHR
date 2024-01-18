package triunityhr.model;

import java.util.HashSet;
import java.util.Set;

public class Departamento {
    // Atributos
    private String nombreDepartamento;
    private Departamento dependeDe;
    private String idDepartamento;
    private String[] contacto;
    private Set<Empleado> listaEmpleados;
    private Gerente jefeDepartamento;

    // Constructor
    public Departamento(String nombreDepartamento, Departamento dependeDe,
            String idDepartamento, String[] contacto, Gerente jefeDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
        this.dependeDe = dependeDe;
        this.idDepartamento = idDepartamento;
        this.contacto = contacto;
        this.listaEmpleados = new HashSet<>();
        this.jefeDepartamento = jefeDepartamento;
    }

    // constructor con nombre y id
    public Departamento(String nombreDepartamento, String idDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
        this.dependeDe = null;
        this.idDepartamento = idDepartamento;
        this.contacto = new String[0];
        this.listaEmpleados = new HashSet<>();
        this.jefeDepartamento = null;
    }

    // constructor con nombre
    public Departamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
        this.dependeDe = null;
        this.idDepartamento = "";
        this.contacto = new String[0];
        this.listaEmpleados = new HashSet<>();
        this.jefeDepartamento = null;
    }

    // Getters y Setters
    public String getNombreDepartamento() {
        return nombreDepartamento;
    }

    public void setNombreDepartamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
    }

    public Departamento getDependeDe() {
        return dependeDe;
    }

    public void setDependeDe(Departamento dependeDe) {
        this.dependeDe = dependeDe;
    }

    public String getIdDepartamento() {
        return idDepartamento;
    }

    public void setIdDepartamento(String idDepartamento) {
        this.idDepartamento = idDepartamento;
    }

    public String[] getContacto() {
        return contacto;
    }

    public void setContacto(String[] contacto) {
        this.contacto = contacto;
    }

    public Set<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public void setListaEmpleados(Set<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }

    public Gerente getJefeDepartamento() {
        return jefeDepartamento;
    }

    public void setJefeDepartamento(Gerente jefeDepartamento) {
        this.jefeDepartamento = jefeDepartamento;
    }

    // Métodos de la clase

    // Método para agregar un empleado a la lista
    public void agregarEmpleado(Empleado empleado) {
        listaEmpleados.add(empleado);
    }

    // Método para eliminar un empleado de la lista
    public void eliminarEmpleado(Empleado empleado) {
        listaEmpleados.remove(empleado);
    }

    // Método para buscar un empleado en la lista según su ID, se necesita el ID del
    // empleado
    public Empleado buscarEmpleadoPorId(String idEmpleado) {
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getIDdeEmpleado().equals(idEmpleado)) {
                return empleado;
            }
        }
        return null;
    }

    public String empleadosAString() {
        String departamentos = "";
        for (Empleado empleado : listaEmpleados) {
            departamentos += empleado.iDdeEmpleado.toString() + ", ";
        }
        return departamentos;
    }

    /**
     * Método para buscar un empleado en la lista según su identificación, se
     * necesita la identificación del empleado
     * 
     * @param identificacion
     * @return
     */
    public Empleado buscarEmpleadoPorIdentificacion(int identificacion) {
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getIdentificacion() == identificacion) {
                return empleado;
            }
        }
        return null;
    }

}