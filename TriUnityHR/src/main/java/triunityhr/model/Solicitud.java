package triunityhr.model;

import java.util.Date;

public class Solicitud {
    // Atributos
    private int id;
    private String tipo;
    private Date fecha;
    private String estado;
    private String motivo;
    
    // Constructor
    public Solicitud(int id, String tipo, Date fecha, String estado, String motivo) {
        this.id = id;
        this.tipo = tipo;
        this.fecha = fecha;
        this.estado = estado;
        this.motivo = motivo;
    }

    public Solicitud(int id, String tipo, Date fecha, String motivo) {
        this.id = id;
        this.tipo = tipo;
        this.fecha = fecha;
        this.estado = null;
        this.motivo = motivo;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
    
    // Métodos
    
    //Método para marcar el estado de la solicitud
    public void marcarEstado(String estado, String motivo) {
        if (estado.equals("aprobado")) {
            this.estado = estado;
            this.motivo = null;
        } else if (estado.equals("negado")) {
            this.estado = estado;
            this.motivo = motivo;
        }
    }

}