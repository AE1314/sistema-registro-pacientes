package clinicaapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexion {

    private static final String URL = "jdbc:postgresql://localhost:5433/clinica";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234";


    public static Connection getConnection() {
    try {
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

        System.out.println("Conectado a la BD correctamente");

        return con;

    } catch (SQLException e) {
        System.out.println("Error de conexión: " + e.getMessage());
        return null;
    }
}

            
        }
    

