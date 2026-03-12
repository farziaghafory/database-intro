package es.fplumara.dam1.alumnos;

import es.fplumara.dam1.alumnos.controller.AlumnoController;
import es.fplumara.dam1.alumnos.model.Alumno;
import es.fplumara.dam1.alumnos.repository.AlumnoRepository;
import es.fplumara.dam1.alumnos.repository.AlumnoRepositoryInMemory;
import es.fplumara.dam1.alumnos.service.AlumnoService;
import es.fplumara.dam1.alumnos.service.AlumnoServiceImpl;

public class Main {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080),0);

        // ALUMNOS
        AlumnoRepository alumnoRepo = new AlumnoRepositoryMySQL();
        alumnoRepo.initSchema();

        AlumnoService alumnoService = new AlumnoServiceImpl(alumnoRepo);

        AlumnoController alumnoController = new AlumnoController(alumnoService);

        server.createContext("/alumnos", alumnoController::listadoAlumnos);


        // CURSOS
        CursoRepository cursoRepo = new CursoRepositoryMySQL();

        CursoService cursoService = new CursoServiceImpl(cursoRepo);

        CursoController cursoController = new CursoController(cursoService);

        server.createContext("/cursos", cursoController::listarCursosActivos);


        server.start();

        System.out.println("Servidor iniciado en http://localhost:8080");
    }
}

/* public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080),0);

        // ALUMNOS
        AlumnoRepository alumnoRepo = new AlumnoRepositoryMySQL();
        alumnoRepo.initSchema();

        AlumnoService alumnoService = new AlumnoServiceImpl(alumnoRepo);

        AlumnoController alumnoController = new AlumnoController(alumnoService);

        server.createContext("/alumnos", alumnoController::listadoAlumnos);


        // CURSOS
        CursoRepository cursoRepo = new CursoRepositoryMySQL();

        CursoService cursoService = new CursoServiceImpl(cursoRepo);

        CursoController cursoController = new CursoController(cursoService);

        server.createContext("/cursos", cursoController::listarCursosActivos);


        server.start();

        System.out.println("Servidor iniciado en http://localhost:8080");
    }