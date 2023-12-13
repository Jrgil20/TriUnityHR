package triunityhr.model;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class Empresa {
    // Atributos
    private int id;
    private String nombre;
    private String direccion;

    //se usa set en vez de list para que no se repitan los departamentos
    private Set<Departamento> listaDepartamentos;

    // Constructor
    public Empresa(int id, String nombre, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.listaDepartamentos = new HashSet<>();
    }

    // Getters y Setters de los atributos
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    // Getter y Setter para listaDepartamentos
    public Set<Departamento> getListaDepartamentos() {
        return listaDepartamentos;
    }

    public void setListaDepartamentos(Set<Departamento> listaDepartamentos) {
        this.listaDepartamentos = listaDepartamentos;
    }
    
    // Métodos
    
    //Método para agregar un departamento
    public void agregarDepartamento(Departamento departamento) {
        this.listaDepartamentos.add(departamento);
    }
    
    //Método para eliminar un departamento
    public void eliminarDepartamento(Departamento departamento) {
        this.listaDepartamentos.remove(departamento);
    }
    
    public Informe generarInforme(int id, Date fecha, 
    String datos, String analisis){        
        return new Informe(id,fecha,datos,analisis);
    }

}