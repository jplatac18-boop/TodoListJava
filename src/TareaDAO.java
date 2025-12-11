import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TareaDAO {

    // INSERT
    public void insertar(Tarea tarea) throws SQLException {
        String sql = "INSERT INTO tareas (id_usuario, descripcion, estado, fecha_creacion) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, tarea.getIdUsuario());
            stmt.setString(2, tarea.getDescripcion());
            stmt.setString(3, tarea.getEstado());
            stmt.setString(4, tarea.getFechaCreacion());
            stmt.executeUpdate();
        }
    }

    // SELECT
    public List<Tarea> listar() throws SQLException {
        List<Tarea> lista = new ArrayList<>();
        String sql = "SELECT * FROM tareas";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Tarea t = new Tarea();
                t.setIdTareas(rs.getInt("id_tareas"));
                t.setIdUsuario(rs.getInt("id_usuario"));
                t.setDescripcion(rs.getString("descripcion"));
                t.setEstado(rs.getString("estado"));
                t.setFechaCreacion(rs.getString("fecha_creacion"));
                lista.add(t);
            }
        }
        return lista;
    }

    // UPDATE
    public void actualizar(Tarea tarea) throws SQLException {
        String sql = "UPDATE tareas SET descripcion = ?, estado = ?, fecha_creacion = ? WHERE id_tareas = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, tarea.getDescripcion());
            stmt.setString(2, tarea.getEstado());
            stmt.setString(3, tarea.getFechaCreacion());
            stmt.setInt(4, tarea.getIdTareas());
            stmt.executeUpdate();
        }
    }

    // DELETE
    public void eliminar(int idTareas) throws SQLException {
        String sql = "DELETE FROM tareas WHERE id_tareas = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idTareas);
            stmt.executeUpdate();
        }
    }
}
