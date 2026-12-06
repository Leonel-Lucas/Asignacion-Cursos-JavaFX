--
-- Archivo generado con Letos v4.0.4 el Sat Dec 5 22:35:46 2026
--
-- Codificación de texto usada: UTF-8
--
PRAGMA foreign_keys = off;
BEGIN TRANSACTION;

-- Tabla: Asignados
CREATE TABLE IF NOT EXISTS "Asignados" (idAsigno INTEGER PRIMARY KEY NOT NULL, idCurso TEXT (5) REFERENCES Cursos (idCurso) ON DELETE SET NULL ON UPDATE SET NULL NOT NULL, Fecha DATETIME NOT NULL, idEstudiante INTEGER REFERENCES Estudiante (idEstudiante) ON DELETE SET NULL ON UPDATE SET NULL NOT NULL);
INSERT INTO Asignados (idAsigno, idCurso, Fecha, idEstudiante) VALUES (1, 'P1B', '2026-12-05 22:13:01', 1000);
INSERT INTO Asignados (idAsigno, idCurso, Fecha, idEstudiante) VALUES (2, 'F1A', '2026-12-02 10:45:00', 1000);
INSERT INTO Asignados (idAsigno, idCurso, Fecha, idEstudiante) VALUES (3, 'C1A', '2026-12-03 15:25:00', 1000);
INSERT INTO Asignados (idAsigno, idCurso, Fecha, idEstudiante) VALUES (4, 'L1A', '2026-12-05 21:47:01', 1000);
INSERT INTO Asignados (idAsigno, idCurso, Fecha, idEstudiante) VALUES (5, 'M1A', '2026-12-05 22:13:08', 1000);

-- Tabla: Cursos
CREATE TABLE IF NOT EXISTS "Cursos" (idCurso TEXT (5) PRIMARY KEY NOT NULL, NombreCurso TEXT (50) NOT NULL, Seccion TEXT (1) NOT NULL, Dia TEXT (10) NOT NULL, HoraInicio TIME NOT NULL, HoraFin TIME NOT NULL, idProfesor INTEGER REFERENCES Profesores (idProfesor) ON DELETE NO ACTION ON UPDATE CASCADE NOT NULL);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('M1A', 'Matemática I', 'A', 'Lunes', '07:00:00', '09:00:00', 1);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('M1B', 'Matemática I', 'B', 'Martes', '07:00:00', '09:00:00', 2);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('P1A', 'Programación I', 'A', 'Lunes', '08:00:00', '10:00:00', 3);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('P1B', 'Programación I', 'B', 'Miercoles', '14:00:00', '16:00:00', 4);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('F1A', 'Física I', 'A', 'Martes', '08:00:00', '10:00:00', 1);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('I1A', 'Inglés I', 'A', 'Miercoles', '15:00:00', '17:00:00', 3);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('C1A', 'Contabilidad', 'A', 'Jueves', '07:00:00', '09:00:00', 4);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('E1A', 'Estadística', 'A', 'Jueves', '10:00:00', '12:00:00', 3);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('Q1', 'Química', 'A', 'Viernes', '07:00:00', '09:00:00', 2);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('L1A', 'Lógica', 'A', 'Viernes', '09:00:00', '11:00:00', 1);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('FA', 'Filosofía', 'A', 'Sabado', '08:00:00', '10:30:00', 2);
INSERT INTO Cursos (idCurso, NombreCurso, Seccion, Dia, HoraInicio, HoraFin, idProfesor) VALUES ('REA', 'Redacción', 'A', 'Lunes', '09:00:00', '11:30:00', 3);

-- Tabla: Desasignados
CREATE TABLE IF NOT EXISTS Desasignados (idDesasigno INTEGER PRIMARY KEY NOT NULL, idCurso TEXT (5) REFERENCES Cursos (idCurso) ON DELETE SET NULL ON UPDATE SET NULL NOT NULL, Fecha DATATIME NOT NULL, idEstudiante INTEGER REFERENCES Estudiante (idEstudiante) ON DELETE SET NULL ON UPDATE SET NULL NOT NULL);

-- Tabla: Estudiante
CREATE TABLE IF NOT EXISTS Estudiante (idEstudiante INTEGER PRIMARY KEY NOT NULL, Nombre TEXT (45) NOT NULL, Apellido TEXT (45) NOT NULL, FechaNac DATE NOT NULL);
INSERT INTO Estudiante (idEstudiante, Nombre, Apellido, FechaNac) VALUES (1000, 'Estudiante', 'De Prueba', '2000-01-01');

-- Tabla: Profesores
CREATE TABLE IF NOT EXISTS Profesores (idProfesor INTEGER PRIMARY KEY NOT NULL, Nombre TEXT (30) NOT NULL, Apellido TEXT (30) NOT NULL);
INSERT INTO Profesores (idProfesor, Nombre, Apellido) VALUES (1, 'Juan Perez', 'Molina Gutierrez');
INSERT INTO Profesores (idProfesor, Nombre, Apellido) VALUES (2, 'Miguel Santos', 'Barneond Perez');
INSERT INTO Profesores (idProfesor, Nombre, Apellido) VALUES (3, 'David Ramos', 'Perez Hernandez');
INSERT INTO Profesores (idProfesor, Nombre, Apellido) VALUES (4, 'Josue Hernandez', 'Aston Martinez');

COMMIT TRANSACTION;
PRAGMA foreign_keys = on;
