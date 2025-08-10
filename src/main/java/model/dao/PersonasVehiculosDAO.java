package model.dao;

import model.Vehiculos;
import utilities.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.PersonasVehiculos;

public class PersonasVehiculosDAO {

    // Asociar un vehículo a una persona usando su número de documento
    public boolean asociarVehiculoAPersona(String numeroDocumento, int vehiculoId) {
        String sql = "INSERT INTO personas_vehiculos (persona_id, vehiculo_id, fecha_registro) " +
                     "VALUES ((SELECT id FROM personas WHERE numero_documento = ?), ?, NOW())";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, numeroDocumento);
            stmt.setInt(2, vehiculoId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Obtener los vehículos asociados a una persona por su número de documento
    public List<Vehiculos> listarVehiculosPorNumeroDocumento(String numeroDocumento) {
        List<Vehiculos> lista = new ArrayList<>();
        String sql = "SELECT v.* FROM vehiculos v " +
                     "INNER JOIN personas_vehiculos pv ON v.id = pv.vehiculo_id " +
                     "INNER JOIN personas p ON pv.persona_id = p.id " +
                     "WHERE p.numero_documento = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, numeroDocumento);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Vehiculos v = new Vehiculos();
                    v.setId(rs.getInt("id"));
                    v.setPlaca(rs.getString("placa"));
                    v.setTipoVehiculo(rs.getString("tipo_vehiculo"));
                    v.setPersonaId(rs.getInt("persona_id"));  // Este campo está en la tabla vehiculos
                    lista.add(v);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Eliminar una relación entre una persona y un vehículo
    public boolean eliminarRelacion(String numeroDocumento, int vehiculoId) {
        String sql = "DELETE FROM personas_vehiculos " +
                     "WHERE persona_id = (SELECT id FROM personas WHERE numero_documento = ?) " +
                     "AND vehiculo_id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, numeroDocumento);
            stmt.setInt(2, vehiculoId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

public List<PersonasVehiculos> listar() {
    List<PersonasVehiculos> lista = new ArrayList<>();
    String sql = "SELECT pv.persona_id, pv.vehiculo_id, pv.fecha_registro, p.numero_documento " +
    "FROM personas_vehiculos pv " +
    "JOIN personas p ON pv.persona_id = p.id";
    
    try (Connection conn = Conexion.obtenerConexion();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            PersonasVehiculos pv = new PersonasVehiculos();
            pv.setPersona_id(rs.getInt("persona_id"));
            pv.setVehiculo_id(rs.getInt("vehiculo_id"));
            pv.setFecha_registro(rs.getTimestamp("fecha_registro"));
            pv.setNumero_documento(rs.getString("numero_documento")); 
            lista.add(pv);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
}

public boolean insertar(PersonasVehiculos pv) {
    String sql =
         "INSERT INTO personas_vehiculos (persona_id, vehiculo_id, fecha_registro) " +
    "VALUES ( " +
    "(SELECT id FROM personas WHERE numero_documento = ?), " +
    "?, ? " +
    ")";

    try (Connection conn = Conexion.obtenerConexion();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, pv.getNumero_documento());
        stmt.setInt(2, pv.getVehiculo_id());
        stmt.setTimestamp(3, pv.getFecha_registro());

        return stmt.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean eliminar(String numeroDocumento, int vehiculoId) {
    String sql = 
        "DELETE FROM personas_vehiculos " +
        "WHERE persona_id = (SELECT id FROM personas WHERE numero_documento = ?) " +
        "AND vehiculo_id = ?";
    try (Connection conn = Conexion.obtenerConexion();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, numeroDocumento);
        stmt.setInt(2, vehiculoId);
        return stmt.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public List<PersonasVehiculos> obtenerPorNumeroDocumento(String numeroDocumento) {
    List<PersonasVehiculos> lista = new ArrayList<>();
    String sql = 
        "SELECT pv.persona_id, pv.vehiculo_id, pv.fecha_registro, p.numero_documento " +
        "FROM personas_vehiculos pv " +
        "JOIN personas p ON pv.persona_id = p.id " +
        "WHERE p.numero_documento = ?";
    try (Connection conn = Conexion.obtenerConexion();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, numeroDocumento);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            PersonasVehiculos pv = new PersonasVehiculos();
            pv.setPersona_id(rs.getInt("persona_id"));
            pv.setVehiculo_id(rs.getInt("vehiculo_id"));
            pv.setFecha_registro(rs.getTimestamp("fecha_registro"));
            pv.setNumero_documento(rs.getString("numero_documento")); 
            lista.add(pv);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
}
}