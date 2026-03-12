package es.fplumara.dam1.alumnos.service;

import es.fplumara.dam1.alumnos.model.Curso;

import java.sql.SQLException;
import java.util.List;

public interface CursoService {

    Curso crearCurso(Curso curso) throws SQLException;

    void activarCurso(Integer id) throws SQLException;

    void eliminarCursosPorNombre(String texto) throws SQLException;

    List<Curso> listarCursosPorEstado(boolean estado) throws SQLException;

    List<Curso> listarCursosOrdenados(String campo, String tipo) throws SQLException;
}
