package es.fplumara.dam1.alumnos.service;

import es.fplumara.dam1.alumnos.model.Curso;
import es.fplumara.dam1.alumnos.repository.CursoRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;

    public CursoServiceImpl(CursoRepository cursoRepository) {
        this.cursoRepository = Objects.requireNonNull(cursoRepository, "cursoRepository no puede ser null");
    }

    @Override
    public Curso crearCurso(Curso curso) throws SQLException {

        if (curso == null) {
            throw new IllegalArgumentException("El curso no puede ser null");
        }

        if (curso.getNombre() == null || curso.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        }

        return cursoRepository.crearCurso(curso);
    }

    @Override
    public void activarCurso(Integer id) throws SQLException {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El id debe ser positivo");
        }

        cursoRepository.activar(id);
    }

    @Override
    public void eliminarCursosPorNombre(String texto) throws SQLException {

        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío");
        }

        cursoRepository.eliminarSiNombreContiene(texto);
    }

    @Override
    public List<Curso> listarCursosPorEstado(boolean estado) throws SQLException {

        return cursoRepository.listarPorEstado(estado);
    }

    @Override
    public List<Curso> listarCursosOrdenados(String campo, String tipo) throws SQLException {

        return cursoRepository.listarOrdenadoPor(campo, tipo);
    }
}