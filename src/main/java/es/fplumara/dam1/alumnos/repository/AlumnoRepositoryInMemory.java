package es.fplumara.dam1.alumnos.repository;
import es.fplumara.dam1.alumnos.model.Alumno;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AlumnoRepositoryInMemory implements AlumnoRepository {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3309/dam1",
                "dam1",
                "dam1"
        );
    }

    @Override
    public void initSchema() {

        String sql = """
                CREATE TABLE IF NOT EXISTS alumno(
                id INT AUTO_INCREMENT PRIMARY KEY,
                nombre VARCHAR(100),
                apellidos VARCHAR(100),
                anio_nacimiento INT
                )
                """;

        try(Connection con = getConnection();
            Statement st = con.createStatement()){

            st.execute(sql);

        } catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public Optional<Alumno> findById(Integer id) {

        String sql = "SELECT * FROM alumno WHERE id=?";

        try(Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Alumno alumno = new Alumno(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getInt("anio_nacimiento")
                );

                return Optional.of(alumno);
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public List<Alumno> findAll() {

        List<Alumno> lista = new ArrayList<>();

        String sql = "SELECT * FROM alumno";

        try(Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                lista.add(new Alumno(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getInt("anio_nacimiento")
                ));

            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public Alumno insert(Alumno alumno) {

        String sql = "INSERT INTO alumno(nombre,apellidos,anio_nacimiento) VALUES (?,?,?)";

        try(Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            ps.setString(1, alumno.getNombre());
            ps.setString(2, alumno.getApellidos());
            ps.setInt(3, alumno.getAnioNacimiento());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if(rs.next()){
                alumno.setId(rs.getInt(1));
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return alumno;
    }

    @Override
    public Alumno update(Alumno alumno) {

        String sql = """
                UPDATE alumno
                SET nombre=?, apellidos=?, anio_nacimiento=?
                WHERE id=?
                """;

        try(Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, alumno.getNombre());
            ps.setString(2, alumno.getApellidos());
            ps.setInt(3, alumno.getAnioNacimiento());
            ps.setInt(4, alumno.getId());

            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }

        return alumno;
    }
}