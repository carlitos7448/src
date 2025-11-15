package main.java.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {
    /** ruta y credenciales de nuestras base de datos*/
    private static final String URL = "jdbc:mysql://localhost:3306/MI_FICHA_FAVORITA"; 
    private static final String USER = "root";
    private static final String PASSWORD = "carlitos-24";

    public static Connection getConnection() throws SQLException { 
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }


    }

