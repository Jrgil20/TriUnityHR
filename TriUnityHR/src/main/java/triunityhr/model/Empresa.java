package triunityhr.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class Empresa {
    // Atributos
    private int id;
    private String nombre;
    private String direccion;

    // se usa set en vez de list para que no se repitan los departamentos
    private Set<Departamento> listaDepartamentos;

    /*
     * Crea la empresa vacia
     */
    public Empresa(int id, String nombre, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.listaDepartamentos = new HashSet<>();
    }

    public Empresa(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = null;
        this.listaDepartamentos = new HashSet<>();
    }

    /*
     * Inicializa la empresa con datos preCargados
     */
    public Empresa() {
        // Create an instance of the Empresa class
        this.id = 0;
        this.nombre = "triunityhr.TriUnityHR";
        this.direccion = "com.triunityhr";

        // create an instance of the Departamento class
        String nombreDepartamento = "Departamento de Pruebas";
        Departamento dependeDe = null;
        String idDepartamento = "D001";
        String[] contacto = { "" };
        Departamento departamento = new Departamento(nombreDepartamento, dependeDe, idDepartamento, contacto, null);

        this.listaDepartamentos = new HashSet<>();
        agregarDepartamento(departamento);

        // create an instance of the Gerente class
        Gerente jefeDepartamento = new Gerente("John Doe", 30, 'M', "extranjero", 123456789, "123 Main St", "555-1234",
                "john.doe@example.com",
                "Soltero", "Universidad", "Ingeniero", "E001", new ArrayList<>(), "2022-01-01",
                new ArrayList<>(), "Ventas", new ArrayList<>(), new ArrayList<>(), "Jefe de Departamento");

        departamento.setJefeDepartamento(jefeDepartamento);

        // create an instance of the Empleado class
        Empleado empleado = new Empleado("Jane Doe", 25, 'F', "extranjero", 987654321, "123 Main St", "555-4321",
                "jane.doe@example.com", "Soltera", "Universidad", "Licenciada", "E002", new ArrayList<>(), "2022-01-01",
                null, nombreDepartamento, null, null, idDepartamento);

        departamento.agregarEmpleado(empleado);
    }

    // Getters y Setters de los atributos
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    // Getter y Setter para listaDepartamentos
    public Set<Departamento> getListaDepartamentos() {
        return listaDepartamentos;
    }

    public void setListaDepartamentos(Set<Departamento> listaDepartamentos) {
        this.listaDepartamentos = listaDepartamentos;
    }

    // Métodos

    // Método para agregar un departamento
    public void agregarDepartamento(Departamento departamento) {
        this.listaDepartamentos.add(departamento);
    }

    // Método para eliminar un departamento
    public void eliminarDepartamento(Departamento departamento) {
        this.listaDepartamentos.remove(departamento);
    }

    public Informe generarInforme(int id, Date fecha,
            String datos, String analisis) {
        return new Informe(id, fecha, datos, analisis);
    }

    /**
     * Busca un departamento por su nombre
     *
     * @param nombreDepartamento
     * @return Departamento
     */
    public Departamento buscarDepartamento(String nombreDepartamento) {
        for (Departamento departamento : listaDepartamentos) {
            if (departamento.getNombreDepartamento().equals(nombreDepartamento)) {
                return departamento;
            }
        }
        return null;
    }

}