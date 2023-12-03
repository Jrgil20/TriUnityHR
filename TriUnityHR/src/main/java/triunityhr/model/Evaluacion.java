package triunityhr.model;

import java.util.Date;

public class Evaluacion {
    // Atributos
    private int idEvaluacion;
    private Date fechaDeEvaluacion;
    private String resultado;
    private String comentarios;
    private int calificacion;
    private String[] criterios;
    private String areaEvaluada;
    
    // Constructor
    public Evaluacion(int idEvaluacion, Date fechaDeEvaluacion, 
    String resultado, String comentarios, int calificacion, 
    String[] criterios, String areaEvaluada) {
        this.idEvaluacion = idEvaluacion;
        this.fechaDeEvaluacion = fechaDeEvaluacion;
        this.resultado = resultado;
        this.comentarios = comentarios;
        this.calificacion = calificacion;
        this.criterios = criterios;
        this.areaEvaluada = areaEvaluada;
    }

    // Getters y Setters
    public int getIdEvaluacion() {
        return idEvaluacion;
    }

    public void setIdEvaluacion(int idEvaluacion) {
        this.idEvaluacion = idEvaluacion;
    }

    public Date getFechaDeEvaluacion() {
        return fechaDeEvaluacion;
    }

    public void setFechaDeEvaluacion(Date fechaDeEvaluacion) {
        this.fechaDeEvaluacion = fechaDeEvaluacion;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public String[] getCriterios() {
        return criterios;
    }

    public void setCriterios(String[] criterios) {
        this.criterios = criterios;
    }

    public String getAreaEvaluada() {
        return areaEvaluada;
    }

    public void setAreaEvaluada(String areaEvaluada) {
        this.areaEvaluada = areaEvaluada;
    }

    // Métodos
    
}