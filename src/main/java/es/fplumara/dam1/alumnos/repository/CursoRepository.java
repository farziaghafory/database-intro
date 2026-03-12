package es.fplumara.dam1.alumnos.repository;

import es.fplumara.dam1.alumnos.model.Curso;

import java.util.List;
import java.sql.SQLException;

public interface CursoRepository {

    Curso crearCurso(Curso curso) throws SQLException;

    void activar(Integer id) throws SQLException;

    void eliminarSiNombreContiene(String texto) throws SQLException;

    List<Curso> listarPorEstado(boolean estado) throws SQLException;

    List<Curso> listarOrdenadoPor(String campo, String tipo) throws SQLException;
}

