package es.alumnos.Modelo;

import java.util.List;

public interface AlumnoDAO {
    
    void insertar(Alumno alumno) throws IllegalAccessException;
    List<Alumno> listar();
    void limpiar();
}