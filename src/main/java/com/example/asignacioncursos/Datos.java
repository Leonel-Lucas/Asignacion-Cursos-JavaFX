package com.example.asignacioncursos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Datos {

    public static ArrayList<Curso> Asignados = new ArrayList<>();
    public static ArrayList<Curso> Disponibles = new ArrayList<>();
    public static ArrayList<Curso> Bloqueados = new ArrayList<>();
    public static Curso CursoSeleccionado;

    public static void TraerAsignados() {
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

        conexion.close();
    }

    public static int idEstudiante() {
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

    public static void RecorrerCursos() {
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
}
