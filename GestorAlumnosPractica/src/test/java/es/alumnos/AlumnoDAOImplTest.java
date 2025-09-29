package es.alumnos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.alumnos.Modelo.Alumno;
import es.alumnos.Modelo.AlumnoDAOImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlumnoDAOImplTest{

    private AlumnoDAOImpl dao;

    @BeforeEach
    void setUp(){
        dao = new AlumnoDAOImpl();
    }

    @Test
    void insertarYListar(){
        dao.limpiar();
        Alumno a = new Alumno("Ana", "Garcia", 20);
        dao.insertar(a);
        List<Alumno> lista = dao.listar();
        assertEquals(1, lista.size());
        assertEquals("Ana", lista.get(0).getNombre());
    }

    @Test 
    void insertarNullLanza(){
        dao.limpiar();
        assertThrows(IllegalArgumentException.class, ()-> dao.insertar(null));
    }
}