package com.example.asignacioncursos;

import javafx.scene.control.Alert;

import java.time.LocalTime;

public class Curso {

    protected String idCurso;
    protected String nombre;
    protected String Seccion;
    protected String Dia;
    protected String HoraInicio;
    protected String HoraFin;
    protected String Profesor;

    public Curso(String id,String n, String s, String d, String hi, String hf, String Pf) {
        this.idCurso=id;
        this.nombre=n;
        this.Dia=d;
        this.Seccion=s;
        this.HoraInicio=hi;
        this.HoraFin=hf;
        this.Profesor=Pf;
    }

    @Override
    public String toString() {
        return nombre + " - Sección: " + Seccion + " - Dia:  " + Dia + " - HoraInicio: " + HoraInicio + ":00 a HoraFin:" + HoraFin + ":00";
    }

    public boolean tieneConflictos(Curso OtroCurso) {
        if(!this.Dia.equals(OtroCurso.Dia)) {
            return false;
        }
        LocalTime HoraInicio = LocalTime.parse(OtroCurso.HoraInicio);
        LocalTime HoraFin = LocalTime.parse(OtroCurso.HoraFin);
        LocalTime CursosActualHoraInicio = LocalTime.parse(this.HoraInicio);
        LocalTime CursoActualFin = LocalTime.parse(this.HoraFin);

        if (HoraInicio.isBefore(CursoActualFin) && CursosActualHoraInicio.isBefore(HoraFin)) {
            return true;
        }
        else {
            return false;

        }
    }

    public static void AdvertenciaSinCurso() {
        Alert SinCurso  = new Alert(Alert.AlertType.WARNING);
        SinCurso.setTitle("Ventana de precaucion");
        SinCurso.setHeaderText("Advertencia");
        SinCurso.setContentText("Por Favor Seleccione un Curso");
        SinCurso.showAndWait();
    }
}
