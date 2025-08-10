
package model.dao;

import model.Personas;
import utilities.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonasDAO {

    // Listar todas las personas
    public List<Personas> listar() {
        List<Personas> lista = new ArrayList<>();
        String sql = "SELECT * FROM personas";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapPersona(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Obtener persona por número de documento
    public Personas obtenerPorDocumento(String numeroDocumento) {
        Personas persona = null;
        String sql = "SELECT * FROM personas WHERE numero_documento = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, numeroDocumento);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    persona = mapPersona(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return persona;
    }

    // Insertar persona
    public boolean insertar(Personas p) {
        String sql = "INSERT INTO personas (nombre, apellido, tipo_documento, numero_documento, telefono, correo, tipo_rol, fecha_registro, activo) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNombre());
            stmt.setString(2, p.getApellido());
            stmt.setString(3, p.getTipo_documento());
            stmt.setString(4, p.getNumero_documento());
            stmt.setString(5, p.getTelefono());
            stmt.setString(6, p.getCorreo());
            stmt.setString(7, p.getTipo_rol());
            stmt.setTimestamp(8, p.getFecha_registro());
            stmt.setBoolean(9, p.isActivo());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Actualizar persona (por número_documento)
    public boolean actualizar(Personas p) {
        String sql = "UPDATE personas SET nombre = ?, apellido = ?, tipo_documento = ?, telefono = ?, correo = ?, tipo_rol = ?, activo = ? " +
                     "WHERE numero_documento = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNombre());
            stmt.setString(2, p.getApellido());
            stmt.setString(3, p.getTipo_documento());
            stmt.setString(4, p.getTelefono());
            stmt.setString(5, p.getCorreo());
            stmt.setString(6, p.getTipo_rol());
            stmt.setBoolean(7, p.isActivo());
            stmt.setString(8, p.getNumero_documento());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar persona por número de documento
    public boolean eliminarPorDocumento(String numeroDocumento) {
        String sql = "DELETE FROM personas WHERE numero_documento = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, numeroDocumento);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Mapeo de ResultSet a objeto Personas
    private Personas mapPersona(ResultSet rs) throws SQLException {
        Personas p = new Personas();
        p.setId(rs.getInt("id"));
        p.setNombre(rs.getString("nombre"));
        p.setApellido(rs.getString("apellido"));
        p.setTipo_documento(rs.getString("tipo_documento"));
        p.setNumero_documento(rs.getString("numero_documento"));
        p.setTelefono(rs.getString("telefono"));
        p.setCorreo(rs.getString("correo"));
        p.setTipo_rol(rs.getString("tipo_rol"));
        p.setFecha_registro(rs.getTimestamp("fecha_registro"));
        p.setActivo(rs.getBoolean("activo"));
        return p;
    }

public Personas obtenerPorNumeroDocumento(String numeroDocumento) {
    Personas persona = null;
    String sql = "SELECT * FROM personas WHERE numero_documento = ?";

    try (Connection conn = Conexion.obtenerConexion();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, numeroDocumento);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            persona = new Personas();
            persona.setId(rs.getInt("id"));
            persona.setNombre(rs.getString("nombre"));
            persona.setApellido(rs.getString("apellido"));
            persona.setTelefono(rs.getString("telefono"));
            persona.setNumero_documento(rs.getString("numero_documento"));
            persona.setActivo(rs.getBoolean("activo"));
        }

    } catch (SQLException e) {
        e.printStackTrace(); // Puedes usar logging si prefieres
    }

    return persona;
}

public boolean actualizarPorNumeroDocumento(Personas persona) {
    String sql = "UPDATE personas SET nombre = ?, apellido = ?, telefono = ?, activo = ? WHERE numero_documento = ?";

    try (Connection conn = Conexion.obtenerConexion();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, persona.getNombre());
        stmt.setString(2, persona.getApellido());
        stmt.setString(3, persona.getTelefono());
        stmt.setBoolean(4, persona.isActivo());
        stmt.setString(5, persona.getNumero_documento());

        return stmt.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean eliminarPorNumeroDocumento(String numeroDocumento) {
    String sql = "DELETE FROM personas WHERE numero_documento = ?";

    try (Connection conn = Conexion.obtenerConexion();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, numeroDocumento);
        return stmt.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
}