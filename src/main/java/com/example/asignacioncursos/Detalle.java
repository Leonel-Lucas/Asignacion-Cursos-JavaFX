package com.example.asignacioncursos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Detalle {

    @FXML
    private Button btn_regresa_cursos_asignados;

    @FXML
    private ComboBox<Curso> cmb_horarios;

    @FXML
    private GridPane grid_detalle;

    @FXML
    private Label lbl_curso;

    @FXML
    private Label lbl_curso_val;

    @FXML
    private Label lbl_dia;

    @FXML
    private Label lbl_dia_val;

    @FXML
    private Label lbl_horario;

    @FXML
    private Label lbl_horario_val;

    @FXML
    private Label lbl_seccion;

    @FXML
    private Label lbl_seccion_val;

    @FXML
    private Label lbl_tittle_detalle_curso;

    @FXML
    private CheckBox toggle_cambiar_horario;

    @FXML
    private CheckBox toggle_desasignar;

    @FXML
    private Button btn_confirmar;

    public void CargarDetalle() {
        Curso cursoSeleccionado = Datos.CursoSeleccionado;
        lbl_curso_val.setText(cursoSeleccionado.nombre);
        lbl_seccion_val.setText(cursoSeleccionado.Seccion);
        lbl_dia_val.setText(cursoSeleccionado.Dia);
        lbl_horario_val.setText(cursoSeleccionado.HoraInicio +  " - " + cursoSeleccionado.HoraFin);
    }

    @FXML
    public void initialize() {
        CargarDetalle();
        Datos.RecorrerCursos();
        cmb_horarios.getItems().clear();
        MostrarHorarios();
        if (cmb_horarios.getItems().isEmpty()) {
            toggle_cambiar_horario.setDisable(true);
        }
    }

    public void MostrarHorarios() {
        for (int i=0;i<Datos.Disponibles.size();i++) {
            Curso CursoActual = Datos.Disponibles.get(i);
            if (CursoActual.nombre.equals(lbl_curso_val.getText())) {
                cmb_horarios.getItems().add(CursoActual);
            }

        }
    }

    @FXML
    public void ActivarCambio() {
        CambiarHorarios();
    }

    public void CambiarHorarios() {
        cmb_horarios.setVisible(toggle_cambiar_horario.isSelected());
    }

    @FXML
    public void RegresarAsignados() throws IOException {
        Stage stage = (Stage) btn_regresa_cursos_asignados.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(Inicio.class.getResource("CursosAsignados.fxml"));
        Scene Asignados = new Scene(loader.load());
        stage.setScene(Asignados);
        stage.setTitle("Asignados");
    }

    public void NoticacionCursoDesasignado() {
        Alert Cursodesasignado = new Alert(Alert.AlertType.INFORMATION);
        Cursodesasignado.setTitle("Ventana de Informacion");
        Cursodesasignado.setHeaderText("Informacion");
        Cursodesasignado.setContentText("Ha sido Desasignado el Curso Correctamente");
        Cursodesasignado.showAndWait();
    }

    public int UltimoIdDesasigno() {

        int UltimoId = 0;

        Conexion conexion = new Conexion();

        String sql = "SELECT idDesasigno FROM Desasignados ORDER BY idDesasigno DESC LIMIT 1;";

        try {
            Statement Instruccion = conexion.getConnection().createStatement();
            ResultSet Resultado = Instruccion.executeQuery(sql);

            if (Resultado.next()) {
                UltimoId = Resultado.getInt("idDesasigno");
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.close();
        return UltimoId;
    }

    public void SacarCursoAsignados(Curso CursoSeleccionado) {
        Conexion conexion = new Conexion();

        String sql = "DELETE FROM Asignados WHERE idCurso=?;";

        try {
            PreparedStatement Instruccion = conexion.getConnection().prepareStatement(sql);
            Instruccion.setString(1,CursoSeleccionado.idCurso);
            Instruccion.executeUpdate();
            System.out.printf("Eliminamos el Curso " + CursoSeleccionado.nombre + " de Cursos Asignados");
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.close();
    }

    public void RemoverCursoDesasignados(Curso CursoSeleccionado) {
        Conexion conexion = new Conexion();

        String sql = "INSERT INTO Desasignados(idDesasigno,idCurso,Fecha,idEstudiante) VALUES(?,?,?,?);";

        int id = UltimoIdDesasigno() + 1;
        int idEstudiante = Datos.idEstudiante();
        DateTimeFormatter Fechaformato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fechaActual = LocalDateTime.now().format(Fechaformato);

        try {
            PreparedStatement Instruccion = conexion.getConnection().prepareStatement(sql);
            Instruccion.setInt(1,id);
            Instruccion.setString(2,CursoSeleccionado.idCurso);
            Instruccion.setString(3,fechaActual);
            Instruccion.setInt(4,idEstudiante);
            Instruccion.executeUpdate();
            System.out.println("Agregamos el Curso " + CursoSeleccionado.nombre + " en Cursos Desasignados");
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        conexion.close();

    }

    @FXML
    public void DesasignarCurso() throws IOException {
        if (toggle_desasignar.isSelected() == true) {
            Datos.Asignados.remove(Datos.CursoSeleccionado);
            SacarCursoAsignados(Datos.CursoSeleccionado);
            RemoverCursoDesasignados(Datos.CursoSeleccionado);
            Datos.Bloqueados.add(Datos.CursoSeleccionado);
            NoticacionCursoDesasignado();
            Datos.TraerAsignados();
        }
    }

    public void SinCambios() {
        Alert SinNingunCambio = new Alert(Alert.AlertType.WARNING);
        SinNingunCambio.setTitle("Ventana de precaucion");
        SinNingunCambio.setHeaderText("Precaucion");
        SinNingunCambio.setContentText("No Selecciono Ningun Cambio");
        SinNingunCambio.showAndWait();
    }

    public void InferenciasAmbosProcesos() {
        Alert Inferencia = new Alert(Alert.AlertType.ERROR);
        Inferencia.setTitle("Ventana de error");
        Inferencia.setHeaderText("Error");
        Inferencia.setContentText("Seleccione una Opcion, no se puede realizar el cambio de horario si se estara desasignado el curso");
        Inferencia.showAndWait();
    }

    public void SinHorario() {
        Alert SinNingunCambio = new Alert(Alert.AlertType.WARNING);
        SinNingunCambio.setTitle("Ventana de precaucion");
        SinNingunCambio.setHeaderText("Precaucion");
        SinNingunCambio.setContentText("Seleccione el Nuevo Horario en la Lista");
        SinNingunCambio.showAndWait();
    }

    public void ConflictoHorario() {
        Alert Conflicto = new Alert(Alert.AlertType.ERROR);
        Conflicto.setTitle("Ventana de error");
        Conflicto.setHeaderText("Error");
        Conflicto.setContentText("El nuevo horario tiene conflicto");
        Conflicto.showAndWait();
    }

    public void CambiosCorrectos() {
        Alert Realizado = new Alert(Alert.AlertType.INFORMATION);
        Realizado.setTitle("Ventana de informacion");
        Realizado.setHeaderText("Informacion");
        Realizado.setContentText("Horario cambiado correctamente");
        Realizado.showAndWait();
    }

    public void CambiarHorario(Curso CursoNuevc, int IdCambiar) {
        Conexion conexion = new Conexion();

        String sql = "UPDATE Asignados SET idCurso=?,Fecha=? WHERE idAsigno=?";

        DateTimeFormatter FechaFormato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String FechaActual = LocalDateTime.now().format(FechaFormato);

        try {
            PreparedStatement Instruccion = conexion.getConnection().prepareStatement(sql);
            Instruccion.setString(1,CursoNuevc.idCurso);
            Instruccion.setString(2,FechaActual);
            Instruccion.setInt(3,IdCambiar);
            Instruccion.executeUpdate();
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.close();
    }

    public int DevolverIdSeleccionado(Curso CursoADevolver) {

        Conexion conexion = new Conexion();

        String sql = "SELECT idAsigno FROM Asignados WHERE idCurso=?;";

        int idAsignado = 0;

        try {
            PreparedStatement Instruccion = conexion.getConnection().prepareStatement(sql);
            Instruccion.setString(1,CursoADevolver.idCurso);
            ResultSet resultado = Instruccion.executeQuery();
            if (resultado.next()) {
                idAsignado = resultado.getInt("idAsigno");
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.close();

        return idAsignado;
    }

    public boolean CambiarSeccion() {
        Curso actual = Datos.CursoSeleccionado;
        Curso nuevo = cmb_horarios.getValue();

        if (nuevo == null) {
            SinHorario();
            return false;
        }
        for (int i = 0; i < Datos.Asignados.size(); i++) {
            Curso c = Datos.Asignados.get(i);
            if (c == actual) {
                continue;
            }
            if (c.tieneConflictos(nuevo)) {
                ConflictoHorario();
                return false;
            }
        }
        int id = DevolverIdSeleccionado(actual);
        Datos.Asignados.remove(actual);
        Datos.Disponibles.add(actual);
        Datos.Disponibles.remove(nuevo);
        CambiarHorario(nuevo,id);
        Datos.Asignados.add(nuevo);
        Datos.CursoSeleccionado = nuevo;
        CambiosCorrectos();
        return true;
    }

    @FXML
    public void GuardarCambios() throws IOException {
        boolean desasignar = toggle_desasignar.isSelected();
        boolean cambiar = toggle_cambiar_horario.isSelected();

        if (!desasignar && !cambiar) {
            SinCambios();
            return;
        }
        if (desasignar && cambiar) {
            InferenciasAmbosProcesos();
            return;
        }
        if (desasignar) {
            DesasignarCurso();
        } else {
            boolean cambioHecho = CambiarSeccion();
            if (!cambioHecho) {
                return;
            }
        }
        RegresarAsignados();
    }

}
