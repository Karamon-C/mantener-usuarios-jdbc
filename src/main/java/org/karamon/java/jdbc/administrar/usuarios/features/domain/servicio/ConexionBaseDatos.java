package org.karamon.java.jdbc.administrar.usuarios.features.domain.servicio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBaseDatos {
    private final static String URL = "jdbc:mysql://localhost:3306/java_curso?serverTimezone=Europe/Madrid";
    private final static String USERNAME = "root";
    private final static String PASSWORD = "Guinea@&_";
    private static Connection connection;

    public static Connection getInstance() throws SQLException {
        if (connection == null){
            connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
        }
        return connection;
    }
}
