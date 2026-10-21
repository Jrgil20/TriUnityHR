package triunityhr.model;

//import java.sql.Time;
//import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
//import java.util.Date;

public class Gerente extends Empleado {
    // Atributos
    private Set<Permiso> Permisos;
    private List<String> tareasAsignadas = new ArrayList<>();

    // Constructor
    public Gerente(String nombre, int edad, char sexo,
            String nacionalidad, int identificacion,
            String direccion, String telefono, String correo, String estadoCivil,
            String escolaridad, String profesion, String iDdeEmpleado,
            ArrayList<String> experienciaLaboral, String fechaDeContratacion,
            ArrayList<String> habilidades,
            String departamento, ArrayList<String> beneficios,
            ArrayList<String> reconocimientos,
            String puesto ) {

        // Llama al constructor de la clase padre Empleado
        super(nombre, edad, sexo, nacionalidad, identificacion,
                direccion, telefono, correo, estadoCivil, escolaridad,
                profesion, iDdeEmpleado, experienciaLaboral,
                fechaDeContratacion, habilidades, departamento,
                beneficios, reconocimientos, puesto);
        this.Permisos = new HashSet<>();
        this.tareasAsignadas = new ArrayList<>();
    }

    // Getters y Setters
    public Set<Permiso> getPermisos() {
        return Permisos;
    }

    public void setPermisos(Set<Permiso> permisos) {
        Permisos = permisos;
    }

    public List<String> getTareasAsignadas() {
        if (tareasAsignadas == null) {
            tareasAsignadas = new ArrayList<>();
        }
        return tareasAsignadas;
    }

    // Métodos

    // Método para agregar un Permiso
    public void agregarPermiso(Permiso permiso) {
        Permisos.add(permiso);
    }

    // Método para eliminar un Permiso
    public void eliminarPermiso(Permiso permiso) {
        Permisos.remove(permiso);
    }

    // Método para asignar una tarea a un empleado
    public void asignarTarea(Empleado empleado, String tarea) {
        asignarTarea(empleado, tarea, null);
    }

    // Sobrecarga con descripción
    public void asignarTarea(Empleado empleado, String tarea, String descripcion) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado no puede ser nulo");
        }
        if (tarea == null || tarea.trim().isEmpty()) {
            throw new IllegalArgumentException("La tarea no puede ser nula ni vacía");
        }

        String tareaCompleta = tarea.trim() + (descripcion != null && !descripcion.trim().isEmpty() ? " - " + descripcion.trim() : "");
        empleado.agregarTarea(tareaCompleta);

        String registroAsignacion = "[Asignado a: " + empleado.getNombre() + " (ID: " + empleado.getIDdeEmpleado() + ")] " + tareaCompleta;
        if (this.tareasAsignadas == null) {
            this.tareasAsignadas = new ArrayList<>();
        }
        this.tareasAsignadas.add(registroAsignacion);
    }

    // Método para planificar un Evento
    // Evento evento = planificarEvento(encargado, fecha, horaCierre, horaInicio,
    // lugar, nombre);

    // Llama al constructor para crear la encuesta
    // Encuesta encuesta = new Encuesta(titulo, preguntas, opciones);
}
