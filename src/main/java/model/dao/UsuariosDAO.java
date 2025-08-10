package model.dao;

import model.Usuarios;
import utilities.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;

public class UsuariosDAO {

    //  Login con actualización del último acceso
    public Usuarios login(String email, String password) {
        Usuarios usuario = null;
        String sql = "SELECT * FROM usuarios WHERE email = ? AND activo = 1";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String hashedPassword = rs.getString("password");
                    if (BCrypt.checkpw(password, hashedPassword)) {
                        usuario = mapUsuario(rs);

                        // Actualizar fecha de último acceso
                        String updateSql = "UPDATE usuarios SET ultimo_acceso = CURRENT_TIMESTAMP WHERE id = ?";
                        try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                            updateStmt.setInt(1, usuario.getId());
                            updateStmt.executeUpdate();
                        }
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }

    // Listar todos los usuarios
    public List<Usuarios> listar() {
        List<Usuarios> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapUsuario(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Obtener usuario por ID
    public Usuarios obtenerPorId(int id) {
        Usuarios usuario = null;
        String sql = "SELECT * FROM usuarios WHERE id = ?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = mapUsuario(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }

    // Obtener usuario por número de documento
    public Usuarios obtenerPorDocumento(String numeroDocumento) {
        Usuarios usuario = null;
        String sql = "SELECT * FROM usuarios WHERE numero_documento = ?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, numeroDocumento);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = mapUsuario(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }

    // Insertar nuevo usuario
    public boolean insertar(Usuarios u) {
        String sql = "INSERT INTO usuarios(email, password, rol, fecha_creacion, ultimo_acceso, nombre, apellido, telefono, numero_documento, activo) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, u.getEmail());
            stmt.setString(2, u.getPassword());
            stmt.setString(3, u.getRol());
            stmt.setTimestamp(4, u.getFechaCreacion());
            stmt.setTimestamp(5, u.getUltimoAcceso());
            stmt.setString(6, u.getNombre());
            stmt.setString(7, u.getApellido());
            stmt.setString(8, u.getTelefono());
            stmt.setString(9, u.getNumeroDocumento());
            stmt.setBoolean(10, u.isActivo());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Actualizar usuario por número de documento
    public boolean actualizarPorDocumento(String numeroDocumento, Usuarios u) {
        String sql = "UPDATE usuarios SET email=?, password=?, rol=?, ultimo_acceso=?, nombre=?, apellido=?, telefono=?, activo=? WHERE numero_documento=?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, u.getEmail());
            stmt.setString(2, u.getPassword());
            stmt.setString(3, u.getRol());
            stmt.setTimestamp(4, u.getUltimoAcceso());
            stmt.setString(5, u.getNombre());
            stmt.setString(6, u.getApellido());
            stmt.setString(7, u.getTelefono());
            stmt.setBoolean(8, u.isActivo());
            stmt.setString(9, numeroDocumento);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Actualizar usuario por ID (ya existente)
    public boolean actualizar(Usuarios u) {
        String sql = "UPDATE usuarios SET email=?, password=?, rol=?, ultimo_acceso=?, nombre=?, apellido=?, telefono=?, numero_documento=?, activo=? WHERE id=?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, u.getEmail());
            stmt.setString(2, u.getPassword());
            stmt.setString(3, u.getRol());
            stmt.setTimestamp(4, u.getUltimoAcceso());
            stmt.setString(5, u.getNombre());
            stmt.setString(6, u.getApellido());
            stmt.setString(7, u.getTelefono());
            stmt.setString(8, u.getNumeroDocumento());
            stmt.setBoolean(9, u.isActivo());
            stmt.setInt(10, u.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar usuario por ID
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id=?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔍 Eliminar usuario por número de documento
    public boolean eliminarPorDocumento(String numeroDocumento) {
        String sql = "DELETE FROM usuarios WHERE numero_documento=?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, numeroDocumento);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Mapear ResultSet a objeto Usuarios
    private Usuarios mapUsuario(ResultSet rs) throws SQLException {
        Usuarios u = new Usuarios();
        u.setId(rs.getInt("id"));
        u.setEmail(rs.getString("email"));
        u.setPassword(rs.getString("password"));
        u.setRol(rs.getString("rol"));
        u.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        u.setUltimoAcceso(rs.getTimestamp("ultimo_acceso"));
        u.setNombre(rs.getString("nombre"));
        u.setApellido(rs.getString("apellido"));
        u.setTelefono(rs.getString("telefono"));
        u.setNumeroDocumento(rs.getString("numero_documento"));
        u.setActivo(rs.getBoolean("activo"));
        return u;
    }
   
}
