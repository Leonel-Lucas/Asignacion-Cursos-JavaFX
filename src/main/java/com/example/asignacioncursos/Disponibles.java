package com.example.asignacioncursos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import static com.example.asignacioncursos.Datos.Asignados;
import static com.example.asignacioncursos.Datos.Disponibles;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Disponibles {

    @FXML
    private Button btn_asignar;

    @FXML
    private Button btn_regresar_disponibles;

    @FXML
    private Label lbl_title_cursosdisponibles;

    @FXML
    private ListView<String> lista_disponibles;

    @FXML
    private void initialize() {
        //InsertarProfesores();
        //InsertarCursos();
        //if (Disponibles.isEmpty() && Asignados.isEmpty()) {
        //    RecorrerCursos();
        //}
        Datos.TraerAsignados();
        Datos.RecorrerCursos();
        MostraDisponibles();
    }

    // Lo usamos una sola vez para Insetar todos los profesores
    public void InsertarProfesores() {
        Integer[] idProfesor = {001, 002, 003, 004, 001, 003, 005, 006, 002, 001, 002, 003};
        String[] Nombres = {"Juan Perez", "Miguel Santos", "David Ramos", "Josue Hernandez", "David Ramos", "David Ramos", "Sandra Ramirez", "Miguel Santos", "Juan Perez", "Miguel Santos", "David Ramos"};
        String[] Apellidos = {"Molina Gutierrez", "Barneond Perez", "Perez Hernandez", "Aston Martinez", "Perez Hernandez", "Perez Hernandez", "Molina Monroy", "Barneond Perez", "Molina Gutierrez", "Barneond Perez", "Perez Hernandez"};

        Conexion conexion = new Conexion();

        String sql = "INSERT INTO Profesores(idProfesor,Nombre,Apellido) VALUES(?,?,?);";

        try {
            PreparedStatement Profesores = conexion.getConnection().prepareStatement(sql);
            for (int i = 0; i < idProfesor.length; i++) {
                Profesores.setInt(1, idProfesor[i]);
                Profesores.setString(2, Nombres[i]);
                Profesores.setString(3, Apellidos[i]);
                Profesores.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.close();
    }

    // Lo usamos una sola vez para Insertar todos los Cursos
    public void InsertarCursos() {
        String[] idCurso = {"M1A", "M1B", "P1A", "P1B", "F1A", "I1A", "C1A", "E1A", "Q1", "L1A", "FA", "REA"};
        String[] Nombre = {"Matemática I", "Matemática I", "Programación I", "Programación I", "Física I", "Inglés I", "Contabilidad", "Estadística", "Química", "Lógica", "Filosofía", "Redacción"};
        String[] Seccion = {"A", "B", "A", "B", "A", "A", "A", "A", "A", "A", "A", "A"};
        String[] Dia = {"Lunes", "Martes", "Lunes", "Miercoles", "Martes", "Miercoles", "Jueves", "Jueves", "Viernes", "Viernes", "Sabado", "Lunes"};
        String[] HoraInicio = {"7:00:00", "7:00:00", "8:00:00", "14:00:00", "8:00:00", "15:00:00", "07:00:00", "10:00:00", "7:00:00", "9:00:00", "8:00:00", "9:00:00"};
        String[] HoraFin = {"09:00:00", "09:00:00", "10:00:00", "16:00:00", "10:00:00", "17:00:00", "09:00:00", "12:00:00", "09:00:00", "11:00:00", "10:30:00", "11:30:00"};
        Integer[] idProfesor = {001, 002, 003, 004, 001, 003, 005, 006, 002, 001, 002, 003};

        Conexion conexion = new Conexion();

        String sql = "INSERT INTO Cursos(idCurso,NombreCurso,Seccion,Dia,HoraInicio,HoraFin,idProfesor) VALUES(?,?,?,?,?,?,?);";

        try {
            PreparedStatement cursos = conexion.getConnection().prepareStatement(sql);
            for (int i = 0; i < idCurso.length; i++) {
                cursos.setString(1, idCurso[i]);
                cursos.setString(2, Nombre[i]);
                cursos.setString(3, Seccion[i]);
                cursos.setString(4, Dia[i]);
                cursos.setString(5, HoraInicio[i]);
                cursos.setString(6, HoraFin[i]);
                cursos.setInt(7, idProfesor[i]);
                cursos.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.close();
    }
    /*
        // Lo comentamos debido a que usaremos recorrercursos en datos.java para poder utilizarlos en otras clases de java
        private void RecorrerCursos() {
            Disponibles.clear();

            Conexion conexion = new Conexion();

            String sql = "SELECT c.idCurso,c.NombreCurso,c.Seccion,c.Dia,c.HoraInicio,c.HoraFin,CONCAT(p.Nombre,' ',p.Apellido) as idProfesor FROM Cursos c INNER JOIN Profesores p ON c.idProfesor=p.idProfesor WHERE idCurso NOT IN (SELECT idCurso FROM Asignados) and idCurso NOT IN (SELECT idCurso FROM Desasignados)";

            try {
                Statement cursos = conexion.getConnection().createStatement();
                ResultSet Resultados = cursos.executeQuery(sql);

                while (Resultados.next()) {
                    Curso cursoactual = new Curso(
                        Resultados.getString("idCurso"),
                        Resultados.getString("NombreCurso"),
                        Resultados.getString("Seccion"),
                        Resultados.getString("Dia"),
                        Resultados.getString("HoraInicio"),
                        Resultados.getString("HoraFin"),
                        Resultados.getString("idProfesor")
                    );
                    Disponibles.add(cursoactual);
                }
                conexion.close();
            }
            catch (SQLException e) {
                throw new RuntimeException(e);
                // System.out.println("Error");
            }

        }
    */
    private void MostraDisponibles() {
        lista_disponibles.getItems().clear();
        for (int i = 0; i < Disponibles.size(); i++) {
            Curso c = Disponibles.get(i);
            lista_disponibles.getItems().add("No." + (i + 1) + ") " + c.nombre + " - Seccion: " + c.Seccion + " - DIA: " + c.Dia + " - Horario: " + c.HoraInicio + " A " + c.HoraFin + " | Profesor " + c.Profesor);
        }
    }
    @FXML
    public void RegresarMenu() throws IOException {
        Stage stage = (Stage) btn_regresar_disponibles.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(Inicio.class.getResource("Menu.fxml"));
        Scene Menu = new Scene(loader.load());
        stage.setScene(Menu);
        stage.setTitle("Asignacion de Cursos");
    }

    public void CursoYaAsignado() {
        Alert Asignadoprevio = new Alert(Alert.AlertType.ERROR);
        Asignadoprevio.setTitle("Ventana de error");
        Asignadoprevio.setHeaderText("Error");
        Asignadoprevio.setContentText("Curso ya se Encuentra Asignado Previamiente, favor de validar.");
        Asignadoprevio.showAndWait();
    }
    public void ConflictoCursos() {
        Alert Conflicto = new Alert(Alert.AlertType.ERROR);
        Conflicto.setTitle("Ventana de error");
        Conflicto.setHeaderText("Error");
        Conflicto.setContentText("Hay un Conflicto en el curso seleccionado");
        Conflicto.showAndWait();
    }
    public void NotifyCursoAgregado() {
        Alert cursoAgregado = new Alert(Alert.AlertType.INFORMATION);
        cursoAgregado.setTitle("Ventana de Informacion");
        cursoAgregado.setHeaderText("Informacion");
        cursoAgregado.setContentText("Se le informa que el curso ha sido agregado exitosamente");
        cursoAgregado.showAndWait();
    }

    public int UltimoIdAsignadoAsignnados() {

        int UltimoidAsignado = 0;

        Conexion conexion = new Conexion();

        String sql = "SELECT idAsigno FROM Asignados ORDER BY idAsigno DESC LIMIT 1;";

        try {
            Statement UltimoId = conexion.getConnection().createStatement();
            ResultSet resultado = UltimoId.executeQuery(sql);
            if (resultado.next()) {
               UltimoidAsignado =  resultado.getInt("idAsigno");
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        conexion.close();
        return UltimoidAsignado;
    }
    /*
       // comentamos este metodo debido a que lo colocamos en datos.java para poder traerlo de manera global tanto en disponibles como en asignados
        public int idEstudiante() {
            int idAlumno =0;

            Conexion conexion = new Conexion();

            String sql = "SELECT idEstudiante FROM Estudiante;";

            try {
                Statement IDEstudiante = conexion.getConnection().createStatement();
                ResultSet resultado = IDEstudiante.executeQuery(sql);
                if (resultado.next()) {
                    idAlumno = resultado.getInt("idEstudiante");
                }
            }
            catch (SQLException e) {
                throw  new RuntimeException(e);
            }

            conexion.close();

            return idAlumno;
        }
    */

    @FXML
    public void AgregarCurso() {
       Conexion conexion = new Conexion();

       int fila = lista_disponibles.getSelectionModel().getSelectedIndex();
       if (fila == -1) {
           Curso.AdvertenciaSinCurso();
           return;
       }
       Curso Elegido = Disponibles.get(fila);

       for(int i = 0; i< Asignados.size(); i++) {
           Curso c = Asignados.get(i);
           if (c.nombre.equals(Elegido.nombre)) {
               CursoYaAsignado();
               return;
           }
           if(c.tieneConflictos(Elegido)) {
               ConflictoCursos();
               return;
           }
       }

       int IdAsigno = UltimoIdAsignadoAsignnados()+1;
       int idEstudiante = Datos.idEstudiante();
       String sql = "INSERT INTO Asignados(idAsigno,idCurso,Fecha,idEstudiante) VALUES(?,?,?,?);";

       DateTimeFormatter FechaFormato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
       String fechaactual = LocalDateTime.now().format(FechaFormato);

       try {
           PreparedStatement AsignarCurso = conexion.getConnection().prepareStatement(sql);
           AsignarCurso.setInt(1,IdAsigno);
           AsignarCurso.setString(2,Elegido.idCurso);
           AsignarCurso.setString(3,fechaactual);
           AsignarCurso.setInt(4,idEstudiante);
           AsignarCurso.executeUpdate();
           System.out.println("Se Agrega el Curso" + Elegido.nombre + " A la Base de Datos");
           Asignados.add(Elegido);
           Disponibles.remove(Elegido);
           MostraDisponibles();
           NotifyCursoAgregado();

       }
       catch (SQLException e) {
           throw new RuntimeException(e);
       }

       conexion.close();
    }
}
