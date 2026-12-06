package com.example.asignacioncursos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import java.io.IOException;
import static com.example.asignacioncursos.Datos.Asignados;


public class Asignados {

    @FXML
    private Label lbl_title_asignados;

    @FXML
    private Button btn_detalle;

    @FXML
    private Button btn_regresar_disponibles;

    @FXML
    private ListView<String> lista_asignados;

    @FXML
    public void initialize() {
        Datos.TraerAsignados();
        MostrarAsignados();
    }

    @FXML
    public void RegresarMenu() throws IOException {
        Stage stage = (Stage) btn_regresar_disponibles.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(Inicio.class.getResource("Menu.fxml"));
        Scene Menu = new Scene(loader.load());
        stage.setScene(Menu);
        stage.setTitle("Asignacion de Cursos");
    }

    /*
        // Comentamos este metodo debido a que lo colocamos en Datos.java para poder traerlo en los .java sin depender de volver a construir el metodo nuevamente
        public void TraerAsignados() {
            Asignados.clear();
            Conexion conexion = new Conexion();

            String sql = "SELECT C.idCurso,C.NombreCurso,C.Seccion,C.Dia,C.HoraInicio,C.HoraFin,CONCAT(P.Nombre,' ',P.Apellido) as idProfesor FROM Asignados A INNER JOIN Cursos C ON A.idCurso=C.idCurso INNER JOIN Profesores P ON C.idProfesor=P.idProfesor";

            try {
                PreparedStatement CursosAsignados = conexion.getConnection().prepareStatement(sql);
                ResultSet resultados = CursosAsignados.executeQuery();

                while (resultados.next()) {
                    Curso cursoasignadoactual = new Curso(
                           resultados.getString("idCurso"),
                           resultados.getString("NombreCurso"),
                           resultados.getString("Seccion"),
                           resultados.getString("Dia"),
                           resultados.getString("HoraInicio"),
                           resultados.getString("HoraFin"),
                           resultados.getString("idProfesor")
                    );
                    Asignados.add(cursoasignadoactual);
                }
                conexion.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    */
    public void MostrarAsignados() {
        lista_asignados.getItems().clear();
        for (int i=0;i<Asignados.size();i++) {
            Curso c = Asignados.get(i);
            lista_asignados.getItems().addAll(("No." + (i + 1) + ") " + c.nombre + " - Seccion: " + c.Seccion + " - DIA: " + c.Dia + " - Horario: " + c.HoraInicio + " A " + c.HoraFin + " | Profesor " + c.Profesor));
        }
    }

    public void IrDetalleCurso() throws IOException {
        Stage stage = (Stage) btn_detalle.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(Inicio.class.getResource("DetalleCurso.fxml"));
        Scene Detalle = new Scene(loader.load());
        stage.setScene(Detalle);
        stage.setTitle("Detalle del Curso");
    }

    @FXML
    void VerDetalleCurso() throws IOException {
        int fila = lista_asignados.getSelectionModel().getSelectedIndex();
        if (fila==-1) {
            Curso.AdvertenciaSinCurso();
            return;
        }
        Curso Elegido = Asignados.get(fila);
        Datos.CursoSeleccionado = Elegido;
        IrDetalleCurso();
    }

}
