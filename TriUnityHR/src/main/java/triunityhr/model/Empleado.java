package triunityhr.model;

import java.time.LocalDateTime;

public class Empleado extends Persona {
    //Atributos
    private String iDdeEmpleado;
    private ArrayList<String> experienciaLaboral;
    private String fechaDeContratacion;
    private ArrayList<String> contratos;
    private ArrayList<String> habilidades;
    private String departamento;
    // aun no se define que es beneficios
    private ArrayList<String> beneficios;
    // aun no se define que es reconocimiento
    private ArrayList<String> reconocimientos;
    private String puesto;

    // Constructor
    public Empleado(String iDdeEmpleado, ArrayList<String> experienciaLaboral, String fechaDeContratacion, ArrayList<String> contratos, ArrayList<String> habilidades, String departamento, ArrayList<String> beneficios, ArrayList<String> reconocimientos, String puesto) {
        super(); // Explicitly invoke the constructor of the superclass Persona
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

    public ArrayList<String> getContratos() {
        return contratos;
    }

    public void setContratos(ArrayList<String> contratos) {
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
        LocalDateTime horaActual = LocalDateTime.now();
        if (esEntrada) {
            System.out.println("Registro de entrada: " + horaActual);
            // Lógica adicional para registrar la entrada del empleado
        } else {
            System.out.println("Registro de salida: " + horaActual);
            // Lógica adicional para registrar la salida del empleado
        }
    }
}
