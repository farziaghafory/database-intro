package es.fplumara.dam1.alumnos.model;
public class Curso {

    private Integer id;

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    private Boolean activo;
    private String nombre;

    public Curso(Integer id, Boolean activo, String nombre) {
        this.id = id;
        this.activo = activo;
        this.nombre = nombre;
    }

    public Integer getId() { return id; }
    public Boolean getActivo() { return activo; }
    public String getNombre() { return nombre; }

    public void setId(Integer id) { this.id = id; }


}
