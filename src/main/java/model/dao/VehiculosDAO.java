package model.dao;

import model.Vehiculos;
import utilities.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculosDAO {

    // Obtener todos los vehículos
    public List<Vehiculos> listar() {
        List<Vehiculos> lista = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapVehiculo(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Obtener vehículo por ID
    public Vehiculos obtenerPorId(int id) {
        Vehiculos vehiculo = null;
        String sql = "SELECT * FROM vehiculos WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    vehiculo = mapVehiculo(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vehiculo;
    }

    // Insertar un nuevo vehículo (por número de documento)
    public boolean insertar(Vehiculos v, String numeroDocumento) {
        String sql = "INSERT INTO vehiculos (placa, tipo_vehiculo, persona_id) VALUES (?, ?, (SELECT id FROM personas WHERE numero_documento = ?))";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, v.getPlaca());
            stmt.setString(2, v.getTipoVehiculo());
            stmt.setString(3, numeroDocumento);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Actualizar vehículo existente (por número de documento)
    public boolean actualizar(Vehiculos v, String numeroDocumento) {
        String sql = "UPDATE vehiculos SET placa = ?, tipo_vehiculo = ?, persona_id = (SELECT id FROM personas WHERE numero_documento = ?) WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, v.getPlaca());
            stmt.setString(2, v.getTipoVehiculo());
            stmt.setString(3, numeroDocumento);
            stmt.setInt(4, v.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar vehículo por ID
    public boolean eliminar(int id) {
        String sql = "DELETE FROM vehiculos WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Mapeo del ResultSet a objeto Vehiculos
    private Vehiculos mapVehiculo(ResultSet rs) throws SQLException {
        Vehiculos v = new Vehiculos();
        v.setId(rs.getInt("id"));
        v.setPlaca(rs.getString("placa"));
        v.setTipoVehiculo(rs.getString("tipo_vehiculo"));
        v.setPersonaId(rs.getInt("persona_id"));
        return v;
    }
}