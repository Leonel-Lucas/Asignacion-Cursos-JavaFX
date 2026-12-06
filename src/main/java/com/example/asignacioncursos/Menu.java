package com.example.asignacioncursos;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Menu {

    @FXML
    private Label lbl_cursos_asignados;

    @FXML
    private Label lbl_cursos_disponibles;

    @FXML
    private Label lbl_opcion;

    @FXML
    private Label lbl_titulo;

    @FXML
    private TextField txt_opcion;

    @FXML
    private Button btn_ingresar;

    @FXML
    private void initialize() {
        // InsertarEstudiante();
        // InsertarAsignado();
    }

    public void AccionIncorrecta() {
        Alert NumeroIncorrecto  = new Alert(Alert.AlertType.ERROR);
        NumeroIncorrecto.setTitle("Ventana de Error.");
        NumeroIncorrecto.setHeaderText("Error");
        NumeroIncorrecto.setContentText("Por Favor ingrese una opcion valida");
        NumeroIncorrecto.showAndWait();
    }

    public boolean ValidarDato() {
        try {
            int Opcion = Integer.parseInt(txt_opcion.getText());
            if (Opcion < 1 || Opcion > 2) {
                AccionIncorrecta();
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            AccionIncorrecta();
            return false;
        }
    }

    // Lo usamos una vez para Insertar el estudiante
    public void InsertarEstudiante() {
        Conexion conexion = new Conexion();
        Integer id = 1000;
        String Nombre = "Estudiante";
        String Apellido = "De Prueba";
        String fechaNac = "2000-01-01";


        try {
            String sql = "INSERT INTO Estudiante(idEstudiante,Nombre,Apellido,FechaNac) VALUES (?,?,?,?);";

            PreparedStatement estudiante = conexion.getConnection().prepareStatement(sql);
            estudiante.setInt(1,id);
            estudiante.setString(2,Nombre);
            estudiante.setString(3,Apellido);
            estudiante.setString(4,fechaNac);
            estudiante.executeUpdate();
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    // Lo usamos una sola vez para insertar asignados
    public void InsertarAsignado() {
        Conexion conexion = new Conexion();

        Integer[] idAsigno = {001,002,003,004,005};
        String[] idCursosAsignados = {"M1A","P1B","F1A","C1A","Q1"};
        String[] FechasAsignacion = {"2026-12-01 08:00:00","2026-12-02 12:30:00","2026-12-02 10:45:00","2026-12-03 15:25:00","2026-12-01 15:15:00"};
        Integer id = 26000148;

        try {
            String sql = "INSERT INTO Asignados(idAsigno,idCurso,Fecha,idEstudiante) VALUES(?,?,?,?);";

            PreparedStatement Asignados = conexion.getConnection().prepareStatement(sql);
            for (int i=0;i<idAsigno.length;i++) {
                Asignados.setInt(1,idAsigno[i]);
                Asignados.setString(2,idCursosAsignados[i]);
                Asignados.setString(3,FechasAsignacion[i]);
                Asignados.setInt(4,id);
                Asignados.executeUpdate();
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.close();
    }


    @FXML
    public void IngresarAccion() throws IOException {
        boolean Valido = ValidarDato();
        if (Valido) {
            Stage stage = (Stage) txt_opcion.getScene().getWindow();
            if (txt_opcion.getText().trim().equals("1")) {
                FXMLLoader loader = new FXMLLoader(Inicio.class.getResource("CursosDisponibles.fxml"));
                Scene Disponibles = new Scene(loader.load());
                stage.setScene(Disponibles);
                stage.setTitle("Disponibles");
            }
            else {
                FXMLLoader loader = new FXMLLoader(Inicio.class.getResource("CursosAsignados.fxml"));
                Scene Asignados = new Scene(loader.load());
                stage.setScene(Asignados);
                stage.setTitle("Asignados");
            }
        }
    }
}
