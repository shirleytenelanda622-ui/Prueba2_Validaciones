package org.example.prueba;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:postgresql://localhost:5432/hoja_vida_db";
    private static final String USUARIO = "postgres";
    private static final String PASSWORD = "1234";

    private Connection conexion;


    public void conectar() {
        try {
            Class.forName("org.postgresql.Driver");
            this.conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexión a la base de datos establecida correctamente.");
        } catch (ClassNotFoundException e) {
            System.err.println("No se encontró el driver de PostgreSQL: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
        }
    }
    public Connection getConexion(){
        return conexion;
    }
}
