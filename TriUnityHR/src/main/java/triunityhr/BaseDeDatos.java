package triunityhr;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
//import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;

import triunityhr.model.Bono;
import triunityhr.model.Contrato;
import triunityhr.model.Deduccion;
import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
import triunityhr.model.Empresa;
import triunityhr.model.Gerente;
import triunityhr.model.HorarioLaboral;
import triunityhr.model.Permiso;
import triunityhr.model.Salario;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class BaseDeDatos {

    private Connection connection;

    public BaseDeDatos(String host, String dbName, String user, String password, int port) {
        this.conectarBD(host, dbName, user, password, port);
        this.crearTablaEmpleados();
        this.crearTablaContratos();
        this.crearTablaSalario();
        this.crearTablaBonos();
        this.crearTablaDeducciones();
        this.crearTablaHorariosLaborales();
        this.crearTablaDepartamentos();
        this.crearTablaGerentes();
        this.crearTablaPermisos();
        this.crearTablaEmpresas();
    }

    public Connection getConnection() {
        return connection;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public void ejecutarArchivoSQL(String rutaArchivo) {
        try {
            // Crea un objeto File
            File archivoSQL = new File(rutaArchivo);

            // Crea un objeto Scanner para leer el archivo
            Scanner lector = new Scanner(archivoSQL);

            // Usa un delimitador de punto y coma para separar las sentencias SQL
            lector.useDelimiter(";");

            // Crea un objeto Statement
            Statement stmt = connection.createStatement();

            // Mientras haya otra sentencia SQL en el archivo...
            while (lector.hasNext()) {
                // Lee la sentencia SQL
                String sentenciaSQL = lector.next();

                // Ejecuta la sentencia SQL
                stmt.execute(sentenciaSQL);
            }

            // Cierra el lector
            lector.close();
        } catch (FileNotFoundException e) {
            System.out.println("El archivo no fue encontrado");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error al ejecutar la sentencia SQL");
            e.printStackTrace();
        }
    }

    public void crearBackupBaseDeDatos(String dbName, String dbUser, String dbPass) {
        // Metodo que sirve para crear un resguardo del estado actual de la base de
        // datos

        try {
            String executeCmd = "mysqldump -u" + dbUser + " -p" + dbPass + " " + dbName + " -r test.sql";

            Process runtimeProcess = Runtime.getRuntime().exec(executeCmd);
            int processComplete = runtimeProcess.waitFor();

            if (processComplete == 0) {
                System.out.println("Backup creado exitosamente");
            } else {
                System.out.println("No se pudo crear el backup backup");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void eliminarBackupBaseDeDatos(String pathname) {

        File file = new File(pathname);

        if (file.delete()) {
            System.out.println("Backup eliminado exitosamente");
        } else {
            System.out.println("El archivo backup no se pudo eliminar");
        }
    }

    //////////////////////// METODOS RELATIVOS A LA
    //////////////////////// BD////////////////////////////////////////////
    public ArrayList<String> stringToArrayList(String joinedString) {
        String[] splitArray = joinedString.split(",");
        ArrayList<String> splitList = new ArrayList<>(Arrays.asList(splitArray));
        return splitList;
    }

    public void conectarBD(String host, String dbName, String user, String password, int port) {
        // Metodo para conectar la base de datos con el programa
        try {
            connection = obtenerConexion(host, dbName, user, password, port);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Driver cargado correctamente: " + connection); // Este mensaje solo es una prueba para saber
                                                                           // si se conectó o no la bd
    }

    public Connection obtenerConexion(String host, String dbName, String user, String password, int port)
            throws SQLException {
        // Metodo que sirve para obtener la conexion con la base de datos
        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = String.format("jdbc:mysql://%s:%d/%s", host, port, dbName);
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado a la base de datos.");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver no encontrado.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Conexion fallida.");
            e.printStackTrace();
        }
        return conn;
    }

    public void crearDB(String dbName) {

        // Verificar si ya existe una base de datos con el nombre indicado
        if (databaseExists(dbName)) {
            System.out.println("La base de datos ya existe");
            return;
        }

        // Establecer la conexión con la base de datos
        try {
            // Crear un objeto Statement para ejecutar sentencias SQL
            Statement stmt = connection.createStatement();
            // Crear la base de datos
            String sql = "CREATE DATABASE " + dbName;
            stmt.executeUpdate(sql);
            // Mostrar un mensaje de éxito
            System.out.println("Base de datos creada con éxito");
        } catch (SQLException e) {
            // Mostrar un mensaje de error
            System.out.println("Error al crear la base de datos: " + e.getMessage());
        }
    }

    public boolean databaseExists(String dbName) {
        // Metodo que verifica si existe una base de datos con el nombre indicado

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SHOW DATABASES");
            while (rs.next()) {
                // Verifica el nombre de todas las bases de datos que existen
                if (rs.getString(1).equals(dbName)) {
                    // Retorna verdadero si al menos una base de datos coincide con el nombre
                    // indicado
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar la existencia de la base de datos: " + e.getMessage());
        }
        // Retorna false si ninguna base de datos coincide con el nombre indicado
        return false;
    }

    public void agruparTabla(String groupBy, String columnName, String tableName) {
        // Metodo que sirve para agrupar la tabla según sea conveniente con el parámetro
        // groupBy
        // Devuelve una consulta de la BD agrupando sus datos SIN REPETIDOS
        try (PreparedStatement stmt = connection
                .prepareStatement("SELECT " + columnName + " FROM " + tableName + " GROUP BY " + groupBy)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                // Procesa cada fila aquí.
                // Valores de ejemplo
                System.out.println("Profesion: " + rs.getString("Profesion"));
                // Agregar más campos según sea necesario...
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Tabla agrupada en " + groupBy + " de manera exitosa");
    }

    public void ordenarTabla(String tableName, String columnName, String orderBy) {
        // Metodo que sirve para ordenar la tabla según sea conveniente con el parámetro
        // orderBy
        // Este método no ordena la BD de forma permanente, solo devuelve una consulta
        // de la BD en ese orden
        try (PreparedStatement stmt = connection
                .prepareStatement("SELECT * FROM " + tableName + " ORDER BY " + columnName + " " + orderBy)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                // Procesa cada fila aquí.
                // Valores de ejemplo
                System.out.println("Nombre: " + rs.getString("Nombre") + ", Edad: " + rs.getString("Edad"));
                // Agregar más campos según sea necesario...
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Tabla ordenada en " + orderBy + " de manera exitosa");
    }

    public boolean existeDatoEnTabla(String tableName, String columnName, String searchValue) {
        // Metodo que valida si un valor existe o no en una tabla de la BD

        boolean res = true;

        try (PreparedStatement stmt = connection.prepareStatement(
                "SELECT COUNT(*) AS total FROM " + tableName + " WHERE " + columnName + " = " + searchValue)) {
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int total = rs.getInt("total");
                    if (total == 0) {
                        // Si no existe el usuario retorna falso
                        res = false;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }

    public void darBajaDeUnaTabla(String tableName, String columnName, String deleteValue) {
        // Metodo para eliminar una fila en la tabla de la BD

        try (PreparedStatement stmt = connection
                .prepareStatement("DELETE FROM " + tableName + " WHERE " + columnName + " = " + deleteValue)) {
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Dato eliminado exitosamente");
    }

    ////////////////////////////// METODOS ESPECIFICOS PARA
    ////////////////////////////// EMPLEADOS//////////////////////////////
    public Empleado obtenerEmpleado(String idEmpleado) {
        // Metodo que sirve para obtener un Empleado de una tabla de la BD

        if (!existeDatoEnTabla("Empleados", "ID_Empleado", idEmpleado)) {
            System.out.print("Error, el Empleado con ID_Empleado " + idEmpleado + " no existe\n");
            return null;
        }

        Empleado empleado = new Empleado();

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Empleados WHERE ID_Empleado = " + idEmpleado);

            while (rs.next()) {
                ArrayList<String> lista = new ArrayList<>();
                String joinedString;

                empleado.setNombre(rs.getString("Nombre"));
                empleado.setEdad(Integer.parseInt(rs.getString("Edad")));
                empleado.setSexo(rs.getString("Sexo").charAt(0));
                empleado.setNacionalidad(rs.getString("Nacionalidad"));
                empleado.setIdentificacion(Integer.parseInt(rs.getString("Identificacion")));
                empleado.setDireccion(rs.getString("Direccion"));
                empleado.setTelefono(rs.getString("Telefono"));
                empleado.setCorreo(rs.getString("Correo"));
                empleado.setEstadoCivil(rs.getString("Estado_civil"));
                empleado.setEscolaridad(rs.getString("Escolaridad"));
                empleado.setProfesion(rs.getString("Profesion"));
                empleado.setIDdeEmpleado(rs.getString("ID_Empleado"));
                joinedString = rs.getString("Experiencia_Laboral");
                lista = stringToArrayList(joinedString);
                empleado.setExperienciaLaboral(lista);
                empleado.setFechaDeContratacion(rs.getString("Fecha"));
                empleado.setContratos(this.obtenerSetContratos(idEmpleado));
                joinedString = rs.getString("Habilidades");
                lista = stringToArrayList(joinedString);
                empleado.setHabilidades(lista);
                empleado.setDepartamento(rs.getString("Departamento"));
                joinedString = rs.getString("Beneficios");
                lista = stringToArrayList(joinedString);
                empleado.setBeneficios(lista);
                joinedString = rs.getString("Reconocimientos");
                lista = stringToArrayList(joinedString);
                empleado.setReconocimientos(lista);
                empleado.setPuesto(rs.getString("Puesto"));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener los empleados: " + e.getMessage());
        }

        return empleado;
    }

    public void crearTablaEmpleados() {
        // Metodo que sirve para crear una tabla de Empleados en la BD

        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS Empleados (" +
                    "Nombre VARCHAR(50), " +
                    "Edad INT, " +
                    "Sexo CHAR(1), " +
                    "Nacionalidad VARCHAR(50), " +
                    "Identificacion INT, " +
                    "Direccion VARCHAR(150), " +
                    "Telefono VARCHAR(50), " +
                    "Correo VARCHAR(50), " +
                    "Estado_Civil VARCHAR(50), " +
                    "Escolaridad VARCHAR(50), " +
                    "Profesion VARCHAR(50), " +
                    "ID_Empleado TINYTEXT UNIQUE, " +
                    "Experiencia_Laboral LONGTEXT, " +
                    "Fecha TINYTEXT, " +
                    "Contratos LONGTEXT, " +
                    "Habilidades LONGTEXT, " +
                    "Departamento VARCHAR(50), " +
                    "Beneficios LONGTEXT, " +
                    "Reconocimientos LONGTEXT, " +
                    "Puesto VARCHAR(50)" +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla usuarios: " + e.getMessage());
        }
    }

    public void darAltaEmpleado(String nombre, String edad,
            char sexo, String Nacionalidad, String Identificacion,
            String direccion, String telefono, String correo, String estadoCivil,
            String escolaridad, String profesion, String iDdeEmpleado,
            ArrayList<String> experienciaLaboral, String fechaDeContratacion,
            Set<Contrato> contratos, ArrayList<String> habilidades,
            String departamento, ArrayList<String> beneficios,
            ArrayList<String> reconocimientos, String puesto) {
        // Metodo que sirve para agregar a un Empleado a una tabla de la BD

        try (PreparedStatement insertStmt = connection.prepareStatement(
                "INSERT INTO Empleados (Nombre, Edad, Sexo, Nacionalidad, Identificacion, Direccion, Telefono, Correo, Estado_Civil, Escolaridad, Profesion, ID_Empleado, Experiencia_Laboral, Fecha, Contratos, Habilidades, Departamento, Beneficios, Reconocimientos, Puesto) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")) {
            String listaOSet;
            insertStmt.setString(1, nombre);
            insertStmt.setString(2, edad);
            insertStmt.setString(3, String.valueOf(sexo));
            insertStmt.setString(4, Nacionalidad);
            insertStmt.setString(5, Identificacion);
            insertStmt.setString(6, direccion);
            insertStmt.setString(7, telefono);
            insertStmt.setString(8, correo);
            insertStmt.setString(9, estadoCivil);
            insertStmt.setString(10, escolaridad);
            insertStmt.setString(11, profesion);
            insertStmt.setString(12, iDdeEmpleado);
            listaOSet = String.join(",", experienciaLaboral);
            insertStmt.setString(13, listaOSet);
            insertStmt.setString(14, fechaDeContratacion);

            if (contratos != null) {
                String idsContratos = contratos.stream()
                        .map(Contrato::getIdContrato)
                        .collect(Collectors.joining(", "));
                insertStmt.setString(15, idsContratos);
            } else
                insertStmt.setString(15, null);

            listaOSet = String.join(",", habilidades);
            insertStmt.setString(16, listaOSet);
            insertStmt.setString(17, departamento);
            listaOSet = String.join(",", beneficios);
            insertStmt.setString(18, listaOSet);
            listaOSet = String.join(",", reconocimientos);
            insertStmt.setString(19, listaOSet);
            insertStmt.setString(20, puesto);
            insertStmt.executeUpdate();

            // modificar tabla departamento para agregar el id del nuevo empleado
            Departamento dep = obtenerDepartamento(departamento);
            String listaIdEmpleados = dep.empleadosAString() + iDdeEmpleado;
            modificarDepartamento("ID_Empleados", departamento, listaIdEmpleados);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Empleado agregado a la base de datos exitosamente");
    }

    public void modificarEmpleado(String columnName, String Identificacion) {
        // Metodo para modificar los datos de un Empleado en la tabla de la BD

        try (PreparedStatement stmt = connection
                .prepareStatement("UPDATE Empleados set  = ? WHERE " + columnName + " = " + Identificacion)) {
            stmt.setString(1, "Pepito Grillo"); // De acuerdo a lo que se seleccione, el indice
                                                // del setString cambia. Ejemplo: Si es la columna Nombre el indice es
                                                // 1,
                                                // si es la columna Edad el indice es 2 y asi sucesivamente
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Datos modificados exitosamente");
    }

    ////////////////////////////// FIN DE METODOS ESPECIFICOS PARA
    ////////////////////////////// EMPLEADOS//////////////////////////////

    ////////////////////////////// METODOS ESPECIFICOS PARA
    ////////////////////////////// CONTRATOS//////////////////////////////

    public Contrato obtenerContrato(String idContrato, String idEmpleado) {
        // Metodo que sirve para obtener un Contrato de una tabla de la BD

        if (!existeDatoEnTabla("Contratos", "ID_Contrato", idContrato) ||
                !existeDatoEnTabla("Contratos", "ID_Empleado", idEmpleado)) {
            System.out.print("Error, el contrato con identificacion " + idContrato + " no existe");
            return null;
        }

        Contrato contrato = new Contrato("", "", null, null, null, 0, null);

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Contratos WHERE ID_Contrato = " + idContrato);

            while (rs.next()) {
                contrato.setIdContrato(rs.getString("ID_Contrato"));
                contrato.setTipoContrato(rs.getString("Tipo_Contrato"));
                contrato.setFechaDeInicio(rs.getDate("Fecha_Inicio"));
                contrato.setFechaFinal(rs.getDate("Fecha_Final"));
                contrato.setSalario(obtenerSalario(idEmpleado));
                contrato.setTiempoLibre(Integer.parseInt(rs.getString("Tiempo_Libre")));
                contrato.setHorarioLaboral(obtenerHorario(idEmpleado));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener los contratos: " + e.getMessage());
        }

        return contrato;
    }

    public Set<Contrato> obtenerSetContratos(String idEmpleado) {
        // Metodo que sirve para obtener un Set de Contratos de una tabla de la BD

        if (!existeDatoEnTabla("Contratos", "ID_Empleado", idEmpleado)) {
            System.out.print("Error, el contrato con identificacion " + idEmpleado + " no existe");
            return null;
        }

        Set<Contrato> contratos = new HashSet<>();
        Contrato contrato = new Contrato("", "", null, null, null, 0, null);

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Contratos WHERE ID_Empleado = " + idEmpleado);

            while (rs.next()) {
                contrato.setIdContrato(rs.getString("ID_Contrato"));
                contrato.setTipoContrato(rs.getString("Tipo_Contrato"));
                contrato.setFechaDeInicio(rs.getDate("Fecha_Inicio"));
                contrato.setFechaFinal(rs.getDate("Fecha_Final"));
                contrato.setSalario(obtenerSalario(idEmpleado));
                contrato.setTiempoLibre(Integer.parseInt(rs.getString("Tiempo_Libre")));
                contrato.setHorarioLaboral(obtenerHorario(idEmpleado));
                contratos.add(contrato);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener los contratos: " + e.getMessage());
        }

        return contratos;
    }

    public void crearTablaContratos() {
        // Metodo que sirve para crear una tabla de Contratos en la BD

        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS Contratos (" +
                    "ID_Contrato VARCHAR(50), " +
                    "Tipo_Contrato VARCHAR(50), " +
                    "Fecha_Inicio DATE, " +
                    "Fecha_Final DATE, " +
                    "Salario LONGTEXT, " +
                    "Tiempo_Libre INT, " +
                    "Horario_Laboral LONGTEXT, " +
                    "ID_Empleado VARCHAR(250) UNIQUE" +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla contratos: " + e.getMessage());
        }
    }

    public void darAltaContrato(String idContrato, String tipoContrato, Date fechaInicio,
            Date fechaFin, String idEmpleado, int tiempoLibre) {
        // Metodo que sirve para agregar a un Contrato a una tabla de la BD

        try (PreparedStatement stmt = connection.prepareStatement(
                "INSERT INTO contratos (ID_Contrato, Tipo_Contrato, Fecha_Inicio, Fecha_Final, Salario, Tiempo_Libre, Horario_Laboral, ID_Empleado) VALUES (?, ?, ?, ?, ?, ?, ?, ?)")) {

            stmt.setString(1, idContrato);
            stmt.setString(2, tipoContrato);
            stmt.setDate(3, new java.sql.Date(fechaInicio.getTime()));
            stmt.setDate(4, new java.sql.Date(fechaFin.getTime()));
            stmt.setString(5, idEmpleado);
            stmt.setInt(6, tiempoLibre);
            stmt.setString(7, idEmpleado);
            stmt.setString(8, idEmpleado);

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al dar de alta el contrato: " + e.getMessage());
        }
    }

    ////////////////////////////// FIN DE METODOS ESPECIFICOS PARA
    ////////////////////////////// CONTRATOS//////////////////////////////

    ////////////////////////////// METODOS ESPECIFICOS PARA
    ////////////////////////////// SALARIO//////////////////////////////

    public Salario obtenerSalario(String ID_Empleado) {
        // Metodo que sirve para obtener un Salario de una tabla de la BD

        if (!existeDatoEnTabla("Salarios", "ID_Empleado", ID_Empleado)) {
            System.out.print("Error, el salario con identificacion " + ID_Empleado + " no existe");
            return null;
        }

        Salario salario = new Salario(2005);

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Salarios WHERE ID_Empleado = " + ID_Empleado);

            while (rs.next()) {
                Set<Bono> bonos = new HashSet<>();

                Set<Deduccion> deducciones = new HashSet<>();

                salario.setSalarioBase(rs.getDouble("Salario_Basico"));

                String lista = rs.getString("Bonificaciones");
                if (lista != null) {
                    List<String> arrayList = new ArrayList<>(Arrays.asList(lista.split(",")));
                    int i = 0;
                    while (i < arrayList.size()) {
                        bonos.add(obtenerBono(ID_Empleado, "'" + arrayList.get(i) + "'"));
                        i++;
                    }
                } else {
                    bonos = null;
                }
                salario.setBonos(bonos);

                lista = rs.getString("Deducciones");
                if (lista != null) {
                    List<String> arrayList = new ArrayList<>(Arrays.asList(lista.split(",")));
                    int i = 0;
                    while (i < arrayList.size()) {
                        deducciones.add(obtenerDeduccion(ID_Empleado, "'" + arrayList.get(i) + "'"));
                        i++;
                    }
                } else {
                    deducciones = null;
                }
                salario.setDeducciones(deducciones);
                salario.setSalarioNeto(rs.getDouble("Salario_Neto"));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener el salario: " + e.getMessage());
        }

        return salario;
    }

    public void crearTablaSalario() {
        // Metodo que sirve para crear una tabla de Salarios en la BD

        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS Salarios (" +
                    "ID_Empleado VARCHAR(255) UNIQUE, " +
                    "Salario_Basico DOUBLE, " +
                    "Bonificaciones VARCHAR(255), " +
                    "Deducciones VARCHAR(255), " +
                    "Salario_Neto DOUBLE" +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla salario: " + e.getMessage());
        }
    }

    public void darAltaSalario(String idEmpleado, double salarioBasico, Set<Bono> bonificaciones,
            Set<Deduccion> deducciones, double salarioNeto) {
        // Metodo que sirve para agregar a un Salario a una tabla de la BD

        try (PreparedStatement stmt = connection.prepareStatement(
                "INSERT INTO Salarios (ID_Empleado, Salario_Basico, Bonificaciones, Deducciones, Salario_Neto) VALUES (?, ?, ?, ?, ?)")) {

            stmt.setString(1, idEmpleado);
            stmt.setDouble(2, salarioBasico);
            if (bonificaciones != null) {
                String nombresBonos = bonificaciones.stream()
                        .map(Bono::getNombre)
                        .collect(Collectors.joining(", "));
                stmt.setString(3, nombresBonos);
            } else
                stmt.setString(3, null);

            if (deducciones != null) {
                String nombresDeducciones = deducciones.stream()
                        .map(Deduccion::getNombre)
                        .collect(Collectors.joining(", "));
                stmt.setString(4, nombresDeducciones);
            } else
                stmt.setString(4, null);
            stmt.setDouble(5, salarioNeto);

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al dar de alta el salario: " + e.getMessage());
        }
    }

    public void modificarSalario(String columnName, String idEmpleado, String newValue) {
        // Metodo para modificar los datos del salario en la tabla de la BD

        int parameterIndex;

        try (PreparedStatement stmt = connection
                .prepareStatement("UPDATE Salarios set " + columnName + " = ? WHERE ID_Empleado = " + idEmpleado)) {
            switch (columnName) {
                case "ID_Empleado":
                    parameterIndex = 1;
                    break;
                case "Salario_Basico":
                    parameterIndex = 2;
                    break;
                case "Bonificaciones":
                    parameterIndex = 3;
                    break;
                case "Deducciones":
                    parameterIndex = 4;
                    break;
                case "Salario_Neto":
                    parameterIndex = 5;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid column name: " + columnName);
            }

            if (parameterIndex == 1 || parameterIndex == 3 || parameterIndex == 4)
                stmt.setString(1, newValue);
            else
                stmt.setDouble(1, Double.parseDouble(newValue));
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Datos modificados exitosamente");
    }

    ////////////////////////////// FIN DE METODOS ESPECIFICOS PARA
    ////////////////////////////// SALARIOS//////////////////////////////

    ////////////////////////////// METODOS ESPECIFICOS PARA
    ////////////////////////////// BONOS//////////////////////////////

    public Bono obtenerBono(String ID_Empleado, String nombreBono) {
        // Metodo que sirve para obtener un Bono de una tabla de la BD

        if (!existeDatoEnTabla("Bonos", "ID_Empleado", ID_Empleado) ||
                !existeDatoEnTabla("Bonos", "Nombre", nombreBono)) {
            System.out.print("Error, el bono con identificacion " + ID_Empleado + " no existe");
            return null;
        }

        Bono bono = new Bono("", 0, "", false);

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Bonos WHERE ID_Empleado = " + ID_Empleado);

            while (rs.next()) {
                bono.setNombre(rs.getString("Nombre"));
                bono.setMonto(rs.getDouble("Monto"));
                bono.setFechaDeEntrega(rs.getString("Fecha_De_Entrega"));
                bono.setRecurrente(rs.getBoolean("Recurrente"));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener las bonificaciones: " + e.getMessage());
        }

        return bono;
    }

    public void crearTablaBonos() {
        // Metodo que sirve para crear una tabla de Bonos en la BD

        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS Bonos (" +
                    "ID_Empleado VARCHAR(255) UNIQUE, " +
                    "Nombre VARCHAR(255), " +
                    "Monto DOUBLE, " +
                    "Fecha_De_Entrega VARCHAR(255), " +
                    "Recurrente BOOLEAN" +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla Bonos: " + e.getMessage());
        }
    }

    public void darAltaBono(String idEmpleado, String nombre, double monto, String fechaDeEntrega, boolean recurrente) {
        String sql = "INSERT INTO Bonos (ID_Empleado, Nombre, Monto, Fecha_De_Entrega, Recurrente) VALUES (?, ?, ?, ?, ?)";
        // Metodo que sirve para agregar a un Bono a una tabla de la BD

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, idEmpleado);
            stmt.setString(2, nombre);
            stmt.setDouble(3, monto);
            stmt.setString(4, fechaDeEntrega);
            stmt.setBoolean(5, recurrente);

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al dar de alta el bono: " + e.getMessage());
        }
    }

    public void modificarBono(String columnName, String idEmpleado, String newValue) {
        // Metodo para modificar los datos del bono en la tabla de la BD

        int parameterIndex;

        try (PreparedStatement stmt = connection
                .prepareStatement("UPDATE Bonos set " + columnName + " = ? WHERE ID_Empleado = " + idEmpleado)) {
            switch (columnName) {
                case "ID_Empleado":
                    parameterIndex = 1;
                    break;
                case "Nombre":
                    parameterIndex = 2;
                    break;
                case "Monto":
                    parameterIndex = 3;
                    break;
                case "Fecha_De_Entrega":
                    parameterIndex = 4;
                    break;
                case "Recurrente":
                    parameterIndex = 5;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid column name: " + columnName);
            }

            if (parameterIndex == 1 || parameterIndex == 2 || parameterIndex == 4)
                stmt.setString(1, newValue);
            else if (parameterIndex == 3)
                stmt.setDouble(1, Double.parseDouble(newValue));
            else if (newValue == "f")
                stmt.setBoolean(1, false);
            else
                stmt.setBoolean(1, true);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Datos modificados exitosamente");
    }

    ////////////////////////////// FIN DE METODOS ESPECIFICOS PARA
    ////////////////////////////// BONOS//////////////////////////////

    ////////////////////////////// METODOS ESPECIFICOS PARA
    ////////////////////////////// DEDUCCIONES//////////////////////////////
    public Deduccion obtenerDeduccion(String ID_Empleado, String nombreDeduccion) {
        // Metodo que sirve para obtener una Deduccion de una tabla de la BD

        if (!existeDatoEnTabla("Deducciones", "ID_Empleado", ID_Empleado) ||
                !existeDatoEnTabla("Deducciones", "Nombre", nombreDeduccion)) {
            System.out.print("Error, la deduccion con identificacion " + ID_Empleado + " no existe");
            return null;
        }

        Deduccion deduccion = new Deduccion("", "", 0, 0);

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Deducciones WHERE ID_Empleado = " + ID_Empleado);

            while (rs.next()) {
                deduccion.setNombre(rs.getString("Nombre"));
                deduccion.setTipo(rs.getString("Tipo"));
                deduccion.setPorcentaje(rs.getInt("Porcentaje"));
                deduccion.setMontoFijo(rs.getDouble("Monto_Fijo"));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener las deducciones: " + e.getMessage());
        }

        return deduccion;
    }

    public void crearTablaDeducciones() {
        // Metodo que sirve para crear una tabla de Deducciones en la BD

        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS Deducciones (" +
                    "ID_Empleado VARCHAR(255) UNIQUE, " +
                    "Nombre VARCHAR(255), " +
                    "Tipo VARCHAR(255), " +
                    "Porcentaje INT, " +
                    "Monto_Fijo DOUBLE" +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla Deducciones: " + e.getMessage());
        }
    }

    public void darAltaDeduccion(String idEmpleado, String nombre, String tipo, int porcentaje, double montoFijo) {
        String sql = "INSERT INTO Deducciones (ID_Empleado, Nombre, Tipo, Porcentaje, Monto_Fijo) VALUES (?, ?, ?, ?, ?)";
        // Metodo que sirve para agregar a una Deduccion a una tabla de la BD

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, idEmpleado);
            stmt.setString(2, nombre);
            stmt.setString(3, tipo);
            stmt.setInt(4, porcentaje);
            stmt.setDouble(5, montoFijo);

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al dar de alta la deduccion: " + e.getMessage());
        }
    }

    public void modificarDeduccion(String columnName, String idEmpleado, String newValue) {
        // Metodo para modificar los datos del bono en la tabla de la BD

        int parameterIndex;

        try (PreparedStatement stmt = connection
                .prepareStatement("UPDATE Deducciones set " + columnName + " = ? WHERE ID_Empleado = " + idEmpleado)) {
            switch (columnName) {
                case "ID_Empleado":
                    parameterIndex = 1;
                    break;
                case "Nombre":
                    parameterIndex = 2;
                    break;
                case "Tipo":
                    parameterIndex = 3;
                    break;
                case "Porcentaje":
                    parameterIndex = 4;
                    break;
                case "Monto_Fijo":
                    parameterIndex = 5;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid column name: " + columnName);
            }

            if (parameterIndex == 1 || parameterIndex == 2 || parameterIndex == 3)
                stmt.setString(1, newValue);
            else if (parameterIndex == 4)
                stmt.setInt(1, Integer.parseInt(newValue));
            else {
                stmt.setDouble(1, Double.parseDouble(newValue));
            }
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Datos modificados exitosamente");
    }

    ////////////////////////////// FIN DE METODOS ESPECIFICOS PARA
    ////////////////////////////// DEDUCCIONES//////////////////////////////

    ////////////////////////////// METODOS ESPECIFICOS PARA HORARIO
    ////////////////////////////// LABORAL//////////////////////////////

    public HorarioLaboral obtenerHorario(String ID_Empleado) {
        // Metodo que sirve para obtener un HorarioLaboral de una tabla de la BD

        if (!existeDatoEnTabla("Horarios_Laborales", "ID_Empleado", ID_Empleado)) {
            System.out.print("Error, la deduccion con identificacion " + ID_Empleado + " no existe");
            return null;
        }

        HorarioLaboral horario = new HorarioLaboral(null, null, null, null, 0);

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Horarios_Laborales WHERE ID_Empleado = " + ID_Empleado);

            while (rs.next()) {
                horario.setInicio(rs.getTime("Inicio"));
                horario.setFin(rs.getTime("Fin"));
                horario.setEntrada(rs.getTime("Entrada"));
                horario.setSalida(rs.getTime("Salida"));
                horario.setHorasExtra(rs.getInt("Horas_Extra"));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener los horarios: " + e.getMessage());
        }

        return horario;
    }

    public void crearTablaHorariosLaborales() {
        // Metodo que sirve para crear una tabla de Horarios Laborales en la BD

        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS Horarios_laborales (" +
                    "ID_Empleado VARCHAR(255) UNIQUE, " +
                    "Inicio TIME, " +
                    "Fin TIME, " +
                    "Entrada TIME, " +
                    "Salida TIME, " +
                    "Horas_Extra INT" +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla Horarios_Laborales: " + e.getMessage());
        }
    }

    public void darAltaHorarioLaboral(String idEmpleado, Time inicio, Time fin, Time entrada, Time salida,
            int horasExtra) {
        String sql = "INSERT INTO Horarios_Laborales (ID_Empleado, Inicio, Fin, Entrada, Salida, Horas_Extra) VALUES (?, ?, ?, ?, ?, ?)";
        // Metodo que sirve para agregar a un HorarioLaboral a una tabla de la BD

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, idEmpleado);
            stmt.setTime(2, inicio);
            stmt.setTime(3, fin);
            stmt.setTime(4, entrada);
            stmt.setTime(5, salida);
            stmt.setInt(6, horasExtra);

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al dar de alta el horario laboral: " + e.getMessage());
        }
    }

    public void modificarHorarioLaboral(String columnName, String idEmpleado, String newValue) {
        // Metodo para modificar los datos del bono en la tabla de la BD

        int parameterIndex;

        try (PreparedStatement stmt = connection.prepareStatement(
                "UPDATE Horarios_Laborales set " + columnName + " = ? WHERE ID_Empleado = " + idEmpleado)) {
            switch (columnName) {
                case "ID_Empleado":
                    parameterIndex = 1;
                    break;
                case "Inicio":
                    parameterIndex = 2;
                    break;
                case "Fin":
                    parameterIndex = 3;
                    break;
                case "Salida":
                    parameterIndex = 4;
                    break;
                case "Horas_Extra":
                    parameterIndex = 5;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid column name: " + columnName);
            }

            if (parameterIndex >= 2 || parameterIndex <= 4)
                stmt.setTime(1, Time.valueOf(newValue));
            else if (parameterIndex == 1)
                stmt.setString(1, newValue);
            else {
                stmt.setInt(1, Integer.parseInt(newValue));
            }
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Datos modificados exitosamente");
    }

    ////////////////////////////// FIN DE METODOS ESPECIFICOS PARA HORARIO
    ////////////////////////////// LABORAL//////////////////////////////

    ////////////////////////////// METODOS ESPECIFICOS PARA
    ////////////////////////////// DEPARTAMENTO//////////////////////////////

    public Set<Departamento> obtenerTodosLosDepartamentos(String idEmpresa) {
        // Metodo que sirve para obtener todos los departamentos asociados a una empresa
        // con un ID particular

        if (existeDatoEnTabla("Empresas", "Identificador", idEmpresa) == false) {
            return null;
        }

        Set<Departamento> departamentos = new HashSet<>();

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Empresas WHERE Identificador = " + idEmpresa);
            rs.next();
            String[] listaDepartamentos = rs.getString("Departamentos").split(",");
            int i = 0;
            while (i < listaDepartamentos.length) {
                Departamento departamento = obtenerDepartamento(listaDepartamentos[i]);
                departamentos.add(departamento);
                i++;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return departamentos;
    }

    public Departamento obtenerDepartamento(String idDepartamento) {
        // Metodo que sirve para obtener un Departamento de una tabla de la BD

        if (!existeDatoEnTabla("Departamentos", "ID_Departamento", idDepartamento)) {
            System.out.print("Error, el departamento con ID " + idDepartamento + " no existe");
            return null;
        }

        Departamento departamento = new Departamento(null, null, null, null, null);

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Departamentos WHERE ID_Departamento = " + idDepartamento);

            while (rs.next()) {
                ArrayList<String> lista = new ArrayList<>();
                String joinedString;

                departamento.setNombreDepartamento(rs.getString("Nombre"));
                if ((rs.getString("Dependencia_Departamento") == null)
                        && (obtenerDepartamento(rs.getString("Dependencia_Departamento")) == null))
                    departamento.setDependeDe(null);
                else
                    departamento.setDependeDe(obtenerDepartamento(rs.getString("Dependencia_Departamento")));

                departamento.setIdDepartamento(rs.getString("ID_Departamento"));

                String[] contactos = rs.getString("Contacto").split(",");
                departamento.setContacto(contactos);

                joinedString = rs.getString("ID_Empleados");
                lista = stringToArrayList(joinedString);
                Set<Empleado> setEmpleados = new HashSet<>();
                if (lista != null) {
                    for (String idEmpleado : lista) {
                        setEmpleados.add(obtenerEmpleado(idEmpleado));
                    }
                    departamento.setListaEmpleados(setEmpleados);
                } else {
                    departamento.setListaEmpleados(null);
                }
                departamento.setJefeDepartamento(obtenerGerente(rs.getString("Gerente")));

            }
        } catch (SQLException e) {
            System.out.println("Error al obtener los departamentos: " + e.getMessage());
        }

        return departamento;
    }

    public void crearTablaDepartamentos() {
        // Metodo que sirve para crear una tabla de Departamentos en la BD

        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS Departamentos (" +
                    "Nombre VARCHAR(255), " +
                    "Dependencia_Departamento VARCHAR(255), " +
                    "ID_Departamento VARCHAR(255) UNIQUE, " +
                    "Contacto VARCHAR(255), " +
                    "ID_Empleados VARCHAR(255), " +
                    "Gerente VARCHAR(255) UNIQUE" +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla Departamentos: " + e.getMessage());
        }
    }

    public void darAltaDepartamento(String nombre, String dependenciaDepartamento, String idDepartamento,
            String[] contactos, String idsEmpleados, String idGerente) {
        // Metodo que sirve para agregar a un Departamento a una tabla de la BD

        try (PreparedStatement stmt = connection.prepareStatement(
                "INSERT INTO Departamentos (Nombre, Dependencia_Departamento, ID_Departamento, Contacto, ID_Empleados, Gerente) VALUES (?, ?, ?, ?, ?, ?)")) {

            stmt.setString(1, nombre);
            stmt.setString(2, dependenciaDepartamento);
            stmt.setString(3, idDepartamento);

            String con = String.join(",", contactos);
            stmt.setString(4, con);

            if (idsEmpleados != null) {
                String listaEmpleados = String.join(",", idsEmpleados);
                stmt.setString(5, listaEmpleados);
            } else
                stmt.setString(5, null);

            stmt.setString(6, idGerente);

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al dar de alta el departamento: " + e.getMessage());
        }
    }

    public void modificarDepartamento(String columnName, String idDepartamento, String newValue) {
        // Metodo para modificar los datos del departamento en la tabla de la BD

        try (PreparedStatement stmt = connection.prepareStatement(
                "UPDATE Departamentos set " + columnName + " = ? WHERE ID_Departamento = " + idDepartamento)) {

            stmt.setString(1, newValue);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Datos modificados exitosamente");
    }

    ////////////////////////////// FIN METODOS ESPECIFICOS PARA
    ////////////////////////////// DEPARTAMENTO//////////////////////////////

    ////////////////////////////// METODOS ESPECIFICOS PARA
    ////////////////////////////// GERENTE//////////////////////////////

    public Gerente obtenerGerente(String idGerente) {
        // Metodo que sirve para obtener un Gerente de una tabla de la BD

        if (!existeDatoEnTabla("Gerentes", "ID_Gerente", idGerente)) {
            System.out.print("Error, el gerente con identificacion " + idGerente + " no existe");
            return null;
        }

        Gerente gerente = new Gerente(null, 0, 'M', null, 0, null, null, null, null, null, null, null, null, null, null,
                null, null, null, null);

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Gerentes WHERE ID_Gerente = " + idGerente);

            while (rs.next()) {
                Set<Permiso> permisos = new HashSet<>();
                String joinedString;

                Empleado datosGerente = obtenerEmpleado(idGerente);
                gerente.setNombre(datosGerente.getNombre());
                gerente.setEdad(datosGerente.getEdad());
                gerente.setSexo(datosGerente.getSexo());
                gerente.setNacionalidad(datosGerente.getNacionalidad());
                gerente.setIdentificacion(datosGerente.getIdentificacion());
                gerente.setDireccion(datosGerente.getDireccion());
                gerente.setTelefono(datosGerente.getTelefono());
                gerente.setCorreo(datosGerente.getCorreo());
                gerente.setEstadoCivil(datosGerente.getEstadoCivil());
                gerente.setEscolaridad(datosGerente.getEscolaridad());
                gerente.setProfesion(datosGerente.getProfesion());
                gerente.setIDdeEmpleado(datosGerente.getIDdeEmpleado());
                gerente.setExperienciaLaboral(datosGerente.getExperienciaLaboral());
                gerente.setFechaDeContratacion(datosGerente.getFechaDeContratacion());
                gerente.setContratos(datosGerente.getContratos());
                gerente.setHabilidades(datosGerente.getHabilidades());
                gerente.setDepartamento(datosGerente.getDepartamento());
                gerente.setBeneficios(datosGerente.getBeneficios());
                gerente.setReconocimientos(datosGerente.getReconocimientos());
                gerente.setPuesto(datosGerente.getPuesto());
                gerente.setPermisos(obtenerPermisos(idGerente));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener los gerentes: " + e.getMessage());
        }

        return gerente;
    }

    public void crearTablaGerentes() {
        // Metodo que sirve para crear una tabla de Gerentes en la BD

        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS Gerentes (" +
                    "ID_Gerente VARCHAR(255) UNIQUE, " +
                    "Departamento_A_Cargo VARCHAR(255), " +
                    "Permisos VARCHAR(255) " +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla Gerentes: " + e.getMessage());
        }
    }

    public void darAltaGerente(String idGerente, String nombreDepartamentoACargo, Set<Permiso> permisos) {
        // Metodo que sirve para agregar a un Gerente a una tabla de la BD

        try (PreparedStatement stmt = connection.prepareStatement(
                "INSERT INTO Gerentes (ID_Gerente, Departamento_A_Cargo, Permisos) VALUES (?, ?, ?)")) {

            stmt.setString(1, idGerente);
            stmt.setString(2, nombreDepartamentoACargo);
            if (permisos != null) {
                String listaPermisos = permisos.stream()
                        .map(Permiso::getNombre)
                        .collect(Collectors.joining(", "));
                stmt.setString(3, listaPermisos);
            } else
                stmt.setString(3, null);

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al dar de alta el gerente: " + e.getMessage());
        }
    }

    public void modificarGerente(String columnName, String idGerente, String newValue) {
        // Metodo para modificar los datos del gerente en la tabla de la BD

        try (PreparedStatement stmt = connection
                .prepareStatement("UPDATE Gerentes set " + columnName + " = ? WHERE ID_Gerente = " + idGerente)) {

            stmt.setString(1, newValue);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Datos modificados exitosamente");
    }

    ////////////////////////////// FIN METODOS ESPECIFICOS PARA
    ////////////////////////////// GERENTE//////////////////////////////

    ////////////////////////////// METODOS ESPECIFICOS PARA
    ////////////////////////////// PERMISO//////////////////////////////

    public Set<Permiso> obtenerPermisos(String idEmpleado) {

        if (!existeDatoEnTabla("Permisos", "Identificador", idEmpleado)) {
            System.out.print("Error, el permiso con identificacion " + idEmpleado + "\nno esta asociado " +
                    "al empleado");
            return null;
        }

        Set<Permiso> permisos = new HashSet<>();

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Permisos WHERE Identificador = " + idEmpleado);
            while (rs.next()) {
                Permiso permiso = new Permiso("", "");
                permiso.setNombre(rs.getString("Nombre"));
                permiso.setIdentificador(rs.getString("Identificador"));
                permisos.add(permiso);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener los permisos del empleado: " + e.getMessage());
        }

        return permisos;
    }

    public void crearTablaPermisos() {
        // Metodo que sirve para crear una tabla de Permisos en la BD

        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS Permisos (" +
                    "Nombre VARCHAR(255), " +
                    "Identificador VARCHAR(255)" +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla Permisos: " + e.getMessage());
        }
    }

    public void darAltaPermiso(String nombrePermiso, String idEmpleadoConPermiso) {
        // Metodo que sirve para agregar un Permiso a una tabla de la BD

        try (PreparedStatement stmt = connection.prepareStatement(
                "INSERT INTO Permisos (Nombre, Identificador) VALUES (?, ?)")) {

            stmt.setString(1, nombrePermiso);
            stmt.setString(2, idEmpleadoConPermiso);

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al dar de alta el permiso: " + e.getMessage());
        }
    }

    public void modificarPermiso(String columnName, String idEmpleado, String newValue) {
        // Metodo para modificar los datos de un permiso en la tabla de la BD

        try (PreparedStatement stmt = connection
                .prepareStatement("UPDATE Permisos set " + columnName + " = ? WHERE Identificador = " + idEmpleado)) {

            stmt.setString(1, newValue);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Datos del permiso modificados exitosamente");
    }

    ////////////////////////////// FIN METODOS ESPECIFICOS PARA
    ////////////////////////////// PERMISO//////////////////////////////

    ////////////////////////////// METODOS ESPECIFICOS PARA
    ////////////////////////////// EMPRESA//////////////////////////////

    public Empresa obtenerEmpresa(String idEmpresa) {

        if (!existeDatoEnTabla("Empresas", "Identificador", idEmpresa)) {
            System.out.print("Error, la empresa con identificador" + idEmpresa + " no existe");
            return null;
        }

        Empresa empresa = new Empresa(0, null, null);

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Empresas WHERE Identificador = " + idEmpresa);
            while (rs.next()) {
                empresa.setNombre(rs.getString("Nombre"));
                empresa.setId(Integer.parseInt(rs.getString("Identificador")));
                empresa.setDireccion(rs.getString("Direccion"));
                empresa.setListaDepartamentos(obtenerTodosLosDepartamentos(rs.getString("Identificador")));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener los permisos del empleado: " + e.getMessage());
        }

        return empresa;
    }

    public void crearTablaEmpresas() {
        // Metodo que sirve para crear una tabla de Empresas en la BD

        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS Empresas (" +
                    "Nombre VARCHAR(255), " +
                    "Direccion VARCHAR(255), " +
                    "Departamentos VARCHAR(255), " +
                    "Identificador VARCHAR(255) UNIQUE" +
                    ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla Empresas: " + e.getMessage());
        }
    }

    public void darAltaEmpresa(String nombre, String direccion, String identificador, Set<Departamento> departamentos) {
        // Metodo que sirve para agregar a una Empresa a una tabla de la BD

        try (PreparedStatement stmt = connection.prepareStatement(
                "INSERT INTO Empresas (Nombre, Direccion, Identificador, Departamentos) VALUES (?, ?, ?, ?)")) {

            stmt.setString(1, nombre);
            stmt.setString(2, direccion);
            stmt.setString(3, identificador);

            if (!departamentos.isEmpty()) {
                String idsDepartamentos = departamentos.stream()
                        .map(Departamento::getIdDepartamento)
                        .collect(Collectors.joining(", "));
                stmt.setString(4, idsDepartamentos);
            } else {
                stmt.setString(4, null);
            }
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al dar de alta la Empresa: " + e.getMessage());
        }
    }

    public void modificarEmpresa(String columnName, String idEmpresa, String newValue) {
        // Metodo para modificar los datos de una Empresa en la tabla de la BD

        try (PreparedStatement stmt = connection
                .prepareStatement("UPDATE Empresas set " + columnName + " = ? WHERE Identificador = " + idEmpresa)) {

            stmt.setString(1, newValue);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Datos de la empresa modificados exitosamente");
    }

    ////////////////////////////// FIN METODOS ESPECIFICOS PARA
    ////////////////////////////// EMPRESA//////////////////////////////

    //////////////////////// FIN DE METODOS RELATIVOS A LA
    //////////////////////// BD/////////////////////////////////////////

}