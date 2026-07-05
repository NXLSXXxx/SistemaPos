package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String SERVIDOR = "localhost";
    private static final String PUERTO = "1433";
    private static final String BD = "miguelsoft_pos";
    private static final String USUARIO = "NELSON";
    private static final String PASSWORD = "ADMIN";

    private static final String URL =
            "jdbc:sqlserver://" + SERVIDOR +
            ":" + PUERTO +
            ";databaseName=" + BD +
            ";encrypt=false;trustServerCertificate=true";

    public static Connection getConexion() {

        try {
            // Es obligatorio cargar el driver explícitamente en aplicaciones web (Tomcat)
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection cn = DriverManager.getConnection(URL, USUARIO, PASSWORD);

            System.out.println("Conexion Exitosa");

            return cn;

        } catch (ClassNotFoundException e) {
            
            System.out.println("Error cargando Driver: " + e.getMessage());
            return null;

        } catch (SQLException e) {

            System.out.println("Error SQL: " + e.getMessage());
            return null;

        }

    }

}