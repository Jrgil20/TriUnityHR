package triunityhr.model;

import java.time.LocalDateTime;

public class Formulario {
    // Atributos
    private int id;
    private String nombre;
    private LocalDateTime fecha;
    private String descripccion;
    private boolean estado;

    // Constructor
    public Formulario(int id, String nombre,
            LocalDateTime fecha, String descripccion,
            boolean estado) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.descripccion = descripccion;
        this.estado = estado;
    }

    public Formulario(int id, String nombre,
            LocalDateTime fecha, String descripccion) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.descripccion = descripccion;
        this.estado = false;
    }

    // Getters y Setters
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

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getDescripccion() {
        return descripccion;
    }

    public void setDescripccion(String descripccion) {
        this.descripccion = descripccion;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

}
