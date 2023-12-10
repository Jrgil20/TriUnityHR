package triunityhr.model;

//import java.sql.Time;
//import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Set;
//import java.util.Date;

public class Gerente extends Empleado {
    // Atributos
    private Set<Permiso> Permisos;

    // Constructor
    public Gerente(String nombre, int edad, char sexo,
            String nacionalidad, int identificacion,
            String direccion, String telefono, String correo, String estadoCivil,
            String escolaridad, String profesion, String iDdeEmpleado,
            ArrayList<String> experienciaLaboral, String fechaDeContratacion,
            Set<Contrato> contratos, ArrayList<String> habilidades,
            String departamento, ArrayList<String> beneficios,
            ArrayList<String> reconocimientos,
            String puesto, Set<Permiso> Permisos) {

        // Llama al constructor de la clase padre Empleado
        super(nombre, edad, sexo, nacionalidad, identificacion,
                direccion, telefono, correo, estadoCivil, escolaridad,
                profesion, iDdeEmpleado, experienciaLaboral,
                fechaDeContratacion, contratos, habilidades, departamento,
                beneficios, reconocimientos, puesto);
        this.Permisos = Permisos;
    }

    // Getters y Setters
    public Set<Permiso> getPermisos() {
        return Permisos;
    }

    public void setPermisos(Set<Permiso> permisos) {
        Permisos = permisos;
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

    // Método para planificar un Evento
    // Evento evento = planificarEvento(encargado, fecha, horaCierre, horaInicio,
    // lugar, nombre);

    // Llama al constructor para crear la encuesta
    // Encuesta encuesta = new Encuesta(titulo, preguntas, opciones);
}
