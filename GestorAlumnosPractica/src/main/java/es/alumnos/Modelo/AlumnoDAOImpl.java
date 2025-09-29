package es.alumnos.Modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AlumnoDAOImpl implements AlumnoDAO{
    private static final String NO_NULL = ("Alumno no puede ser null.");

    private final List<Alumno> storage = new ArrayList<>();

    @Override
    public void insertar(Alumno alumno) {
        if(alumno == null) throw new IllegalArgumentException(NO_NULL);
        storage.add(alumno);
    }

    @Override
    public List<Alumno> listar(){
        return Collections.unmodifiableList(storage);

    }

    @Override
    public void limpiar(){
        storage.clear();
    }

}
