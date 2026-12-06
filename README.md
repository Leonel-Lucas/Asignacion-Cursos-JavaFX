# Sistema de Asignación de Cursos

Aplicación de escritorio desarrollada en **JavaFX** con base de datos **SQLite** que permite a un estudiante gestionar la asignación de sus cursos.

## Funcionalidades

- Ver los cursos disponibles con su horario y profesor
- Asignar cursos validando que no haya conflictos de horario
- Ver los cursos asignados y su detalle
- Cambiar de sección o de horario de un curso
- Desasignar cursos (los cursos desasignados quedan bloqueados)
- Persistencia de datos en SQLite

## Tecnologías

- Java
- JavaFX (FXML y Scene Builder)
- SQLite (sqlite-jdbc)
- Maven

## Capturas de pantalla

![Menú](Capturas/Menu.png)
![Cursos disponibles](Capturas/Disponibles.png)
![Cursos asignados](Capturas/Asignados.png)
![Detalle del curso](Capturas/Detalle.png)

## Cómo ejecutarlo

1. Clona el repositorio.
2. Ábrelo en IntelliJ IDEA como proyecto Maven.
3. La base de datos está en `src/Base Datos/CursosDB.db`. Si necesitas crearla desde cero, usa el script `database.sql`.
4. Ejecuta la clase `Inicio`.