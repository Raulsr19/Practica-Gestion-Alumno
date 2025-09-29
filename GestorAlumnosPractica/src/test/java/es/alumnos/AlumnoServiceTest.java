package es.alumnos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import es.alumnos.Controlador.AlumnoService;
import es.alumnos.Modelo.Alumno;
import es.alumnos.Modelo.AlumnoDAO;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

class AlumnoServiceTest {

    private AlumnoDAO dao;
    private AlumnoService service;

    @BeforeEach
    void setUp() {
        dao = Mockito.mock(AlumnoDAO.class);
        service = new AlumnoService(dao);
    }

    @Test
    void altaAlumnoValidoInvocaDAO() throws Throwable {
        service.altaAlumno("Luis","Pérez",18);
        verify(dao, times(1)).insertar(argThat(a -> a.getNombre().equals("Luis") && a.getEdad()==18));
    }

    @Test
    void altaAlumnoConNombreVacioLanza() {
        assertThrows(IllegalArgumentException.class, () -> service.altaAlumno("  ","Pérez",18));
    }

    @Test
    void listarDelegaraAlDAO() {
        when(dao.listar()).thenReturn(List.of(new Alumno("A","B",10)));
        List<Alumno> res = service.listarAlumnos();
        assertEquals(1, res.size());
        verify(dao, times(1)).listar();
    }
}