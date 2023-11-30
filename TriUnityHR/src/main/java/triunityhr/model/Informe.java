package triunityhr.model;

import java.util.Date;
import com.google.gson.Gson;
import java.io.FileWriter;
import java.io.IOException;

public class Informe {
    //Atributos
    private int id;
    private Date fecha;
    private String datos;
    private String analisis;

    //Constructor
    public Informe(int id, Date fecha, String datos, String analisis) {
        this.id = id;
        this.fecha = fecha;
        this.datos = datos;
        this.analisis = analisis;
    }

    //Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getDatos() {
        return datos;
    }

    public void setDatos(String datos) {
        this.datos = datos;
    }

    public String getAnalisis() {
        return analisis;
    }

    public void setAnalisis(String analisis) {
        this.analisis = analisis;
    }

    //Métodos
    
    // Método para exportar el informe en formato JSON, TXT, PDF o DOC
    public void exportarInforme(String formato) {
        if (formato.equalsIgnoreCase("json")) {
            Gson gson = new Gson();
            String informeJson = gson.toJson(this);

            try (FileWriter fileWriter = new FileWriter("informe.json")) {
                fileWriter.write(informeJson);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (formato.equalsIgnoreCase("txt")) {
            String informeTxt = "ID: " + id + "\n" +
                                "Fecha: " + fecha.toString() + "\n" +
                                "Datos: " + datos + "\n" +
                                "Análisis: " + analisis;

            try (FileWriter fileWriter = new FileWriter("informe.txt")) {
                fileWriter.write(informeTxt);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (formato.equalsIgnoreCase("pdf")) {
            // Código para exportar el informe en formato PDF
            // ...
        } else if (formato.equalsIgnoreCase("doc")) {
            // Código para exportar el informe en formato DOC
            // ...
        } else {
            System.out.println("Formato no válido. Por favor, elija 'json', 'txt', 'pdf' o 'doc'.");
        }
    }
}
    

