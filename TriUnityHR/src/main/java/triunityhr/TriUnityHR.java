package triunityhr;

import com.sun.istack.internal.logging.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import sun.util.logging.PlatformLogger;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import triunityhr.model.Contrato;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;

/**
 *
 * @author Jesus GIl
 * @author Jose Matias
 * @author Luis Martin
 */
public class TriUnityHR extends Application {

    
    public static void main(String[] args) throws SQLException {    
        
        ///////////////////PRUEBAS ARCHIVO XML////////////////////////////
        
        //valores de prueba para ingresar en el archivo xml
        String nomArchivo = "empleados";
        String absolutePath;

        //Esta parte es exclusivamente si ya existe el archivo xml. Se cambia el file.xml por el nombre del archivo
        /*
        URL resourceUrl = Main.class.getResource("/file.xml");
        File file = new File(resourceUrl.toURI());
        absolutePath = file.getAbsolutePath();
        */


        //Se crea una lista con los empleados a agregar al archivo
        List<Empleado> listaEmpleados = new ArrayList<Empleado>();

        //Se agregan empleados a la lista (No tienen valores de momento)
        //Las pruebas solo se estan haciendo con empleados, pero luego se debe adaptar a cada respectiva
        //clase que requiera un archivo xml donde guardar sus datos
        listaEmpleados.add(new Empleado());

        try {
            if (Files.exists(Paths.get(absolutePath))) {
                leerXML();
            } else {            
                crearXML(nomArchivo, listaEmpleados);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        ///////////////////FIN PRUEBAS ARCHIVO XML////////////////////////////


        launch(args);
    }        
    

    ////////////////////////METODOS DE GESTION DE ARCHIVOS XML/////////////////////////////////////////

    public static void crearXML(String nomArchivo, List<Empleado> listaEmpleados) throws ParserConfigurationException, TransformerConfigurationException, TransformerException {
        /*Método que sirve para crear un archivo xml donde se guardarán de manera persitente los datos
        de una clase determinada a manera de objeto (todo esto si el archivo xml no existe)*/


        //Se crea una instancia de la clase DocumentBuilderFactory para crear el documento xml
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        
        //Lo que sigue debe ir siempre en el bloque try catch para evitar posibles excepciones
        try {
            DocumentBuilder builder = factory.newDocumentBuilder();
            DOMImplementation implementation = builder.getDOMImplementation();
            Document document = implementation.createDocument(null, nomArchivo, null);
            document.setXmlVersion("1.0");
            
            //Nodo raiz
            Element raiz = document.getDocumentElement();
            
            for(int i = 0 ; i <listaEmpleados.size() ; i++) {
                Element itemNode = document.createElement("Empleado");
                
                //Sólo se están agregando los datos del ID del empleado mientras se hagan pruebas
                Element idNode = document.createElement("ID");
                Text nodeIdValue =document.createTextNode("" +  listaEmpleados.get(i).getIDdeEmpleado());
                idNode.appendChild(nodeIdValue);                
                
                itemNode.appendChild(idNode);
                
                raiz.appendChild(itemNode);
            }
            
            // GENERA XML
            Source source = new DOMSource(document);
            
            // DONDE SE GUARDARA
            Result result = new StreamResult(new java.io.File(nomArchivo + ".xml"));
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.transform(source, result);
        
        } catch(ParserConfigurationException e) {
            e.printStackTrace();
        }
    }

    public static void leerXML() {
        /*Método que sirve para leer los datos de un archivo xml y luego pasar dichos datos
        a un objeto de la clase en cuestión siempre y cuando el archivo a leer exista*/

        try {
            //el nombre del archivo es provisional para pruebas
            File archivo = new File("empleados.xml");
            
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = factory.newDocumentBuilder();
            Document document = documentBuilder.parse(archivo);
            
            document.getDocumentElement().normalize();
            
            System.out.println("Elemento raiz: " + document.getDocumentElement().getNodeName());
            
            NodeList listaEmpleados = document.getElementsByTagName("USUARIO");
            
            for(int i = 0 ; i < listaEmpleados.getLength() ; i++) {
                Node nodo = listaEmpleados.item(i);
                System.out.println("Elemento: " + nodo.getNodeName());
                
                if(nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) nodo;
                    System.out.println("ID: " + element.getElementsByTagName("ID").item(0).getTextContent());
                    System.out.println("");
                }
            }
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    ////////////////////////FIN DE METODOS DE GESTION DE ARCHIVOS XML//////////////////////////////////////

    @Override
    public void start(Stage stage) throws IOException {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/view/login.fxml")));
            Scene scene = new Scene(root, 800, 500);
            stage.setResizable(false);
            stage.setTitle("TriUnityHR");
            stage.setScene(scene);
            Image icon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/isotipo.png")));
            stage.getIcons().add(icon);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}