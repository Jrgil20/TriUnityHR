package triunityhr.model;

import java.sql.Time;
//import java.time.Instant;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
//import java.util.Date;
import java.util.Set;

public class Empleado extends Persona {
    // Atributos
    protected String iDdeEmpleado;
    protected ArrayList<String> experienciaLaboral;
    protected String fechaDeContratacion;
    protected Set<Contrato> contratos;
    protected ArrayList<String> habilidades;
    protected String departamento;
    // aun no se define que es beneficios
    protected ArrayList<String> beneficios;
    // aun no se define que es reconocimiento
    protected ArrayList<String> reconocimientos;
    protected String puesto;
    protected String estadoContratacion = "Aplicado";
    protected ArrayList<String> tareas = new ArrayList<>();

    // Constructor
    public Empleado(String nombre, int edad, char sexo, String nacionalidad,
            int identificacion,
            String direccion, String telefono, String correo,
            String estadoCivil, String escolaridad,
            String profesion, String iDdeEmpleado,
            ArrayList<String> experienciaLaboral,
            String fechaDeContratacion,
            ArrayList<String> habilidades,
            String departamento, ArrayList<String> beneficios,
            ArrayList<String> reconocimientos, String puesto) {

        // Llama al constructor de la clase padre Persona
        super(nombre, edad, sexo, nacionalidad, identificacion,
                direccion, telefono, correo,
                estadoCivil, escolaridad, profesion);

        this.iDdeEmpleado = iDdeEmpleado;
        this.experienciaLaboral = experienciaLaboral;
        this.fechaDeContratacion = fechaDeContratacion;
        this.contratos = new HashSet<>();
        this.habilidades = habilidades;
        this.departamento = departamento;
        this.beneficios = beneficios;
        this.reconocimientos = reconocimientos;
        this.puesto = puesto;
    }

    public Empleado(String nombre, int edad, char sexo, String nacionalidad,
            int identificacion,
            String direccion, String telefono, String correo,
            String estadoCivil, String escolaridad,
            String profesion, String iDdeEmpleado,
            ArrayList<String> experienciaLaboral,
            String fechaDeContratacion,
            ArrayList<String> habilidades,
            String departamento, ArrayList<String> beneficios,
            ArrayList<String> reconocimientos, String puesto, String estadoContratacion) {

        // Llama al constructor de la clase padre Persona
        super(nombre, edad, sexo, nacionalidad, identificacion,
                direccion, telefono, correo,
                estadoCivil, escolaridad, profesion);

        this.iDdeEmpleado = iDdeEmpleado;
        this.experienciaLaboral = experienciaLaboral;
        this.fechaDeContratacion = fechaDeContratacion;
        this.contratos = new HashSet<>();
        this.habilidades = habilidades;
        this.departamento = departamento;
        this.beneficios = beneficios;
        this.reconocimientos = reconocimientos;
        this.puesto = puesto;
        this.estadoContratacion = estadoContratacion;
    }

    public Empleado(String nombre, int edad, char sexo, String nacionalidad,
            int identificacion,
            String direccion, String telefono, String correo,
            String estadoCivil, String escolaridad,
            String profesion, String iDdeEmpleado,
            String fechaDeContratacion,
            String departamento,
            String puesto) {

        // Llama al constructor de la clase padre Persona
        super(nombre, edad, sexo, nacionalidad, identificacion,
                direccion, telefono, correo,
                estadoCivil, escolaridad, profesion);

        this.iDdeEmpleado = iDdeEmpleado;
        this.experienciaLaboral = new ArrayList<>(); // Load an empty ArrayList
        this.fechaDeContratacion = fechaDeContratacion;
        this.contratos = new HashSet<>();
        this.habilidades = new ArrayList<>(); // Load an empty ArrayList
        this.departamento = departamento;
        this.beneficios = new ArrayList<>(); // Load an empty ArrayList
        this.reconocimientos = new ArrayList<>(); // Load an empty ArrayList
        this.puesto = puesto;
    }

    public Empleado() {
        super();
    }

    // Getters y Setters de los atributos
    public String getIDdeEmpleado() {
        return iDdeEmpleado;
    }

    public void setIDdeEmpleado(String iDdeEmpleado) {
        this.iDdeEmpleado = iDdeEmpleado;
    }

    public ArrayList<String> getExperienciaLaboral() {
        return experienciaLaboral;
    }

    public void setExperienciaLaboral(ArrayList<String> experienciaLaboral) {
        this.experienciaLaboral = experienciaLaboral;
    }

    public String getFechaDeContratacion() {
        return fechaDeContratacion;
    }

    public void setFechaDeContratacion(String fechaDeContratacion) {
        this.fechaDeContratacion = fechaDeContratacion;
    }

    public Set<Contrato> getContratos() {
        return contratos;
    }

    public void setContratos(Set<Contrato> contratos) {
        this.contratos = contratos;
    }

    public ArrayList<String> getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(ArrayList<String> habilidades) {
        this.habilidades = habilidades;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public ArrayList<String> getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(ArrayList<String> beneficios) {
        this.beneficios = beneficios;
    }

    public ArrayList<String> getReconocimientos() {
        return reconocimientos;
    }

    public void setReconocimientos(ArrayList<String> reconocimientos) {
        this.reconocimientos = reconocimientos;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getEstadoContratacion() {
        return estadoContratacion;
    }

    public void setEstadoContratacion(String estadoContratacion) {
        this.estadoContratacion = estadoContratacion;
    }

    // Metodos
    public void agregarExperienciaLaboral(String experienciaLaboral) {
        this.experienciaLaboral.add(experienciaLaboral);
    }

    public void eliminarExperienciaLaboral(String experienciaLaboral) {
        this.experienciaLaboral.remove(experienciaLaboral);
    }

    public void agregarHabilidad(String habilidad) {
        this.habilidades.add(habilidad);
    }

    public void eliminarHabilidad(String habilidad) {
        this.habilidades.remove(habilidad);
    }

    public void agregarBeneficio(String beneficio) {
        this.beneficios.add(beneficio);
    }

    public void eliminarBeneficio(String beneficio) {
        this.beneficios.remove(beneficio);
    }

    public void agregarReconocimiento(String reconocimiento) {
        this.reconocimientos.add(reconocimiento);
    }

    public void eliminarReconocimiento(String reconocimiento) {
        this.reconocimientos.remove(reconocimiento);
    }

    public void agregarContrato(Contrato contrato) {
        this.contratos.add(contrato);
    }

    public void eliminarContrato(Contrato contrato) {
        this.contratos.remove(contrato);
    }

    public ArrayList<String> getTareas() {
        if (this.tareas == null) {
            this.tareas = new ArrayList<>();
        }
        return tareas;
    }

    public void setTareas(ArrayList<String> tareas) {
        this.tareas = tareas != null ? tareas : new ArrayList<>();
    }

    public void agregarTarea(String tarea) {
        if (this.tareas == null) {
            this.tareas = new ArrayList<>();
        }
        this.tareas.add(tarea);
    }

    public void eliminarTarea(String tarea) {
        if (this.tareas != null) {
            this.tareas.remove(tarea);
        }
    }

    // Métodos

    // Método para registrar la entrada o salida de un empleado con la hora del sistema
    public void registrarEntradaSalida(boolean esEntrada) {
        registrarEntradaSalida(esEntrada, new Time(System.currentTimeMillis()));
    }

    // Sobrecarga para registrar entrada o salida con una hora específica
    public void registrarEntradaSalida(boolean esEntrada, Time hora) {
        if (contratos == null || contratos.isEmpty() || hora == null) {
            return;
        }

        for (Contrato contrato : contratos) {
            if (contrato != null && contrato.getHorarioLaboral() != null) {
                HorarioLaboral horario = contrato.getHorarioLaboral();
                if (esEntrada) {
                    horario.setEntrada(hora);
                } else {
                    horario.setSalida(hora);
                    if (horario.getEntrada() != null) {
                        horario.registrarHorasExtra();
                    }
                }
            }
        }
    }

    public void registrarEntrada() {
        registrarEntradaSalida(true);
    }

    public void registrarEntrada(Time hora) {
        registrarEntradaSalida(true, hora);
    }

    public void registrarSalida() {
        registrarEntradaSalida(false);
    }

    public void registrarSalida(Time hora) {
        registrarEntradaSalida(false, hora);
    }

}
