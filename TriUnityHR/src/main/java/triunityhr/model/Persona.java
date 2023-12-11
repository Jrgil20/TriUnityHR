package triunityhr.model;

public class Persona {

    // Atributos
    protected String nombre;
    protected int edad;
    protected char sexo;
    protected String Nacionalidad;
    protected int Identificacion;
    protected String direccion;
    protected String telefono;
    protected String correo;
    protected String estadoCivil;
    protected String escolaridad;
    protected String profesion;

    // Constructor
    public Persona(String nombre, int edad, char sexo,
            String nacionalidad, int identificacion,
            String direccion, String telefono,
            String correo, String estadoCivil,
            String escolaridad, String profesion) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.Nacionalidad = nacionalidad;
        this.Identificacion = identificacion;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.estadoCivil = estadoCivil;
        this.escolaridad = escolaridad;
        this.profesion = profesion;
    }

    public Persona() {

    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getNacionalidad() {
        return Nacionalidad;
    }

    public void setNacionalidad(String Nacionalidad) {
        this.Nacionalidad = Nacionalidad;
    }

    public int getIdentificacion() {
        return Identificacion;
    }

    public void setIdentificacion(int Identificacion) {
        this.Identificacion = Identificacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getEscolaridad() {
        return escolaridad;
    }

    public void setEscolaridad(String escolaridad) {
        this.escolaridad = escolaridad;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }
}

// FILEPATH:
// /workspaces/triunityhr.TriUnityHR/triunityhr.TriUnityHR/src/main/java/triunityhr/model/Persona.java
