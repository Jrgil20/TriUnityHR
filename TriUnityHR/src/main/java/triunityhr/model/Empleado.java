package triunityhr.model;


//import java.time.LocalDateTime;
import java.util.ArrayList;


public class Empleado extends Persona {
    //Atributos
    protected String iDdeEmpleado;
    protected ArrayList<String> experienciaLaboral;
    protected String fechaDeContratacion;
    protected ArrayList<Contrato> contratos;
    protected ArrayList<String> habilidades;
    protected String departamento;
    // aun no se define que es beneficios
    protected ArrayList<String> beneficios;
    // aun no se define que es reconocimiento
    protected ArrayList<String> reconocimientos;
    protected String puesto;

    // Constructor
    public Empleado(String nombre,int edad, char sexo, String Nacionalidad, int Identificacion,
            String direccion, String telefono, String correo, String estadoCivil, String escolaridad, 
            String profesion, String iDdeEmpleado, ArrayList<String> experienciaLaboral, 
            String fechaDeContratacion, ArrayList<Contrato> contratos, ArrayList<String> habilidades, 
            String departamento, ArrayList<String> beneficios, ArrayList<String> reconocimientos, String puesto) {
        super( nombre, edad, sexo, Nacionalidad, Identificacion, direccion, telefono, correo, estadoCivil, escolaridad, profesion); 
            // Explicitly invoke the constructor of the superclass Persona
        this.iDdeEmpleado = iDdeEmpleado;
        this.experienciaLaboral = experienciaLaboral;
        this.fechaDeContratacion = fechaDeContratacion;
        this.contratos = contratos;
        this.habilidades = habilidades;
        this.departamento = departamento;
        this.beneficios = beneficios;
        this.reconocimientos = reconocimientos;
        this.puesto = puesto;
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

    public ArrayList<Contrato> getContratos() {
        return contratos;
    }

    public void setContratos(ArrayList<Contrato> contratos) {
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
        
    // Metodos
    public void registrarEntradaSalida(boolean esEntrada) {
        //LocalDateTime horaActual = LocalDateTime.now();
        if (esEntrada) {
            // Lógica adicional para registrar la entrada del empleado
        } else {
            // Lógica adicional para registrar la salida del empleado
        }
    }
    
    public void cancelarContrato(int indexContrato){
        //Estado momentaneo para pruebas
        contratos.get(indexContrato).setTipoContrato(
                contratos.get(indexContrato).getTipoContrato()
                        +"\tCANCELADO");              
    }
  
}
