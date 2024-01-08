package triunityhr.model;

import java.time.LocalDateTime;
//import java.util.Date;

public class Evaluacion extends Formulario {
    // Atributos
    private String resultado;
    private String comentarios;
    private int calificacion;
    private String[] criterios;
    private String areaEvaluada;

    // Constructor
    public Evaluacion(String resultado, String comentarios, int calificacion,
            String[] criterios, String areaEvaluada, int id, String nombre,
            LocalDateTime fecha, String descripccion, boolean estado) {

        // Llamada a la clase padre Formulario
        super(id, nombre, fecha, descripccion, estado);

        this.resultado = resultado;
        this.comentarios = comentarios;
        this.calificacion = calificacion;
        this.criterios = criterios;
        this.areaEvaluada = areaEvaluada;
    }

        public Evaluacion(String resultado, String comentarios, int calificacion,
            String[] criterios, String areaEvaluada, int id, String nombre,
            LocalDateTime fecha, String descripccion) {

        // Llamada a la clase padre Formulario
        super(id, nombre, fecha, descripccion);

        this.resultado = resultado;
        this.comentarios = comentarios;
        this.calificacion = calificacion;
        this.criterios = criterios;
        this.areaEvaluada = areaEvaluada;
    }
    // Getters y Setters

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