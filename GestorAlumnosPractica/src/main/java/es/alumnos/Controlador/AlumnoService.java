package es.alumnos.Controlador;

import java.util.List;

import es.alumnos.Modelo.Alumno;
import es.alumnos.Modelo.AlumnoDAO;

public class AlumnoService{
    private static final String NOMBRE_OBLIGATORIO = ("Nombre obligatorio.");
    private static final String APELLIDOS_OBLIGATORIOS = ("Apellidos obligatorios.");
    private static final String EDAD_NO_NEGATIVA = ("La edad no puede ser negativa.");


    private final AlumnoDAO dao;

    public AlumnoService(AlumnoDAO dao){
        this.dao=dao;
    }

    public void altaAlumno(String nombre, String apellidos, int edad) throws IllegalAccessException {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException(NOMBRE_OBLIGATORIO);
        if (apellidos == null || apellidos.isBlank()) throw new IllegalArgumentException(APELLIDOS_OBLIGATORIOS);
        if (edad < 0) throw new IllegalArgumentException(EDAD_NO_NEGATIVA);
        Alumno a = new Alumno(nombre.trim(), apellidos.trim(), edad);
        dao.insertar(a);
    }

    public List<Alumno> listarAlumnos(){
        return dao.listar();
    }

}