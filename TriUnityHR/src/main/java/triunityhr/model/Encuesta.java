package triunityhr.model;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Encuesta extends Formulario {
    // Atributos
    private ArrayList<String> preguntas;
    private ArrayList<String> respuestas;
    private Departamento departamento;

    // Constructor
    public Encuesta(int id, String nombre, LocalDateTime fecha,
            String descripccion, boolean estado, ArrayList<String> preguntas,
            ArrayList<String> repsuestas, Departamento departamento) {

        // Llamada a la clase padre Formulario
        super(id, nombre, fecha, descripccion, estado);
        this.preguntas = preguntas;
        // this.respuestas = respuestas;
        this.departamento = departamento;
    }

    // Getters y Setters
    public ArrayList<String> getPreguntas() {
        return preguntas;
    }

    public void setPreguntas(ArrayList<String> preguntas) {
        this.preguntas = preguntas;
    }

    public ArrayList<String> getRespuestas() {
        return respuestas;
    }

    public void setRespuestas(ArrayList<String> respuestas) {
        this.respuestas = respuestas;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    // Métodos

    // Método para agregar una pregunta
    public void agregarPregunta(String pregunta) {
        this.preguntas.add(pregunta);
    }

    // Método para eliminar una pregunta
    public void eliminarPregunta(String pregunta) {
        this.preguntas.remove(pregunta);
    }

    // Método para modificar una pregunta
    public void modificarPregunta(String preguntaAModificar,
            String preguntaModificada) {
        for (int i = 0; i < this.preguntas.size(); i++) {
            if (this.preguntas.get(i).equals(preguntaAModificar))
                this.preguntas.set(i, preguntaModificada);
        }
    }

    // Método para agregar una pregunta
    public void agregarRespuesta(String respuesta) {
        this.respuestas.add(respuesta);
    }

    // Método para eliminar una pregunta
    public void eliminarRespuesta(String respuesta) {
        this.respuestas.remove(respuesta);
    }

    // Método para modificar una pregunta
    public void modificarRespuesta(String respuestaAModificar,
            String respuestaModificada) {
        for (int i = 0; i < this.respuestas.size(); i++) {
            if (this.respuestas.get(i).equals(respuestaAModificar))
                this.respuestas.set(i, respuestaModificada);
        }
    }
}
