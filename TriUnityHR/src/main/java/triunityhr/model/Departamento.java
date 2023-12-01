package triunityhr.model;

import java.util.List;

public class Departamento {
    // Atributos
    private String nombreDepartamento;
    private Departamento dependeDe;
    private String idDepartamento;
    private String[] contacto;
    private set<Empleado> listaEmpleados;

    private Gerente jefeDepartamento;
    
    // Constructor
    public Departamento(String nombreDepartamento, Departamento dependeDe, String idDepartamento, String[] contacto, String[] listaEmpleados, Gerente jefeDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
        this.dependeDe = dependeDe;
        this.idDepartamento = idDepartamento;
        this.contacto = contacto;
        this.listaEmpleados = listaEmpleados;
        this.jefeDepartamento = jefeDepartamento;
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

    public List<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public void setListaEmpleados(List<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }

    public Gerente getJefeDepartamento() {
        return jefeDepartamento;
    }

    public void setJefeDepartamento(Gerente jefeDepartamento) {
        this.jefeDepartamento = jefeDepartamento;
    }

    // Metodos de la clase
    public void agregarEmpleado(Empleado empleado) {
        listaEmpleados.add(empleado);
    }

    public void eliminarEmpleado(Empleado empleado) {
        listaEmpleados.remove(empleado);
    }
  
    public Empleado buscarEmpleadoPorId(String idEmpleado) {
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getIdEmpleado().equals(idEmpleado)) {
                return empleado;
            }
        }
        return null;
    }
  
}