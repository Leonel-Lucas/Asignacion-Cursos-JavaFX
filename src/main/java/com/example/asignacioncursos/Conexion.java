package com.example.asignacioncursos;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

class Conexion {
    public Connection conexion = null;
    // PARA CREAR UNA CONEXION SE REALIZA DE LA SIGUIENTE MANERA
    // private string url = "jdbc:sqlite:ruta de nuestro archivo .bd"
    private String url = "jdbc:sqlite:src/Base Datos/CursosDB.db";

    // Metodo para abrir la conexion
    public Conexion() {
        if (conexion == null) {
            try {
                Class.forName("org.sqlite.JDBC");
                conexion = (Connection) DriverManager.getConnection(this.url);
            }
            catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
            catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public Connection getConnection(){
        return this.conexion;
    }

    public void close() {
        try {
            conexion.close();
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}