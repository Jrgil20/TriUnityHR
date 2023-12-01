package triunityhr.model;

import java.sql.Time;
import java.util.Date;

public class Evento {
    // Atributos
    private String nombre;
    private Time horaInicio;
    private Time horaCierre;
    private Empleado encargado;
    private Date fecha;
    private String lugar;

    // Constructor
    public Evento(String nombre, Time horaInicio, Time horaCierre, Empleado encargado, Date fecha, String lugar) {
        this.nombre = nombre;
        this.horaInicio = horaInicio;
        this.horaCierre = horaCierre;
        this.encargado = encargado;
        this.fecha = fecha;
        this.lugar = lugar;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Time getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Time horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Time getHoraCierre() {
        return horaCierre;
    }

    public void setHoraCierre(Time horaCierre) {
        this.horaCierre = horaCierre;
    }

    public Empleado getEncargado() {
        return encargado;
    }

    public void setEncargado(Empleado encargado) {
        this.encargado = encargado;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    // Métodos
    public String toString() {
        return "Evento{" +
                "nombre='" + nombre + '\'' +
                ", horaInicio=" + horaInicio +
                ", horaCierre=" + horaCierre +
                ", encargado=" + encargado +
                ", fecha=" + fecha +
                ", lugar='" + lugar + '\'' +
                '}';
    }
    
    // Método para designar el encargado
    public void designarEncargado(Empleado nuevoEncargado) {
        this.encargado = nuevoEncargado;
    }
}