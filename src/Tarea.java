public class Tarea {
    private int id_tareas;
    private int id_usuario;
    private String descripcion;
    private String estado;
    private String fecha_creacion; // luego se puede usar java.time.LocalDate

    // Constructor vacío
    public Tarea() {}

    // Constructor sin id (para insertar)
    public Tarea(int idUsuario, String descripcion, String estado, String fechaCreacion) {
        this.id_usuario = idUsuario;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fecha_creacion = fechaCreacion;
    }

    // Getters y setters...
        public int getIdTareas() {
        return id_tareas;
    }

    public void setIdTareas(int idTareas) {
        this.id_tareas = idTareas;
    }

    public int getIdUsuario() {
        return id_usuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.id_usuario = idUsuario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaCreacion() {
        return fecha_creacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fecha_creacion = fechaCreacion;
    }

}
