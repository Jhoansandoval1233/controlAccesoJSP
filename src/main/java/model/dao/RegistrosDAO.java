package model.dao;

import model.Registros;
import model.Personas;
import utilities.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistrosDAO {
    private final PersonasDAO personasDAO = new PersonasDAO();

    // Listar todos los registros
    public List<Registros> listar() {
        List<Registros> lista = new ArrayList<>();
        String sql = "SELECT * FROM registros";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapRegistro(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Obtener un registro por ID
    public Registros obtenerPorId(int id) {
        Registros registro = null;
        String sql = "SELECT * FROM registros WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    registro = mapRegistro(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return registro;
    }

    // Obtener todos los registros por número de documento
    public List<Registros> obtenerPorDocumento(String numeroDocumento) {
        List<Registros> lista = new ArrayList<>();
        Personas persona = personasDAO.obtenerPorDocumento(numeroDocumento);
        if (persona == null) return lista;

        String sql = "SELECT * FROM registros WHERE persona_id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, persona.getId());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapRegistro(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Insertar nuevo registro por número de documento
    public boolean insertar(String numeroDocumento, Registros r) {
        Personas persona = personasDAO.obtenerPorDocumento(numeroDocumento);
        if (persona == null) return false;

        String sql = "INSERT INTO registros (persona_id, vehiculo_id, elemento_id, fecha_hora_ingreso, fecha_hora_salida, observaciones) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, persona.getId());
            stmt.setInt(2, r.getVehiculo_id());
            stmt.setInt(3, r.getElemento_id());
            stmt.setTimestamp(4, r.getFecha_hora_ingreso());
            stmt.setTimestamp(5, r.getFecha_hora_salida());
            stmt.setString(6, r.getObservaciones());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Actualizar un registro por número de documento
    public boolean actualizar(String numeroDocumento, Registros r) {
        Personas persona = personasDAO.obtenerPorDocumento(numeroDocumento);
        if (persona == null) return false;

        String sql = "UPDATE registros SET persona_id=?, vehiculo_id=?, elemento_id=?, fecha_hora_ingreso=?, fecha_hora_salida=?, observaciones=? WHERE id=?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, persona.getId());
            stmt.setInt(2, r.getVehiculo_id());
            stmt.setInt(3, r.getElemento_id());
            stmt.setTimestamp(4, r.getFecha_hora_ingreso());
            stmt.setTimestamp(5, r.getFecha_hora_salida());
            stmt.setString(6, r.getObservaciones());
            stmt.setInt(7, r.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar un registro por ID
    public boolean eliminar(int id) {
        String sql = "DELETE FROM registros WHERE id=?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Mapear datos desde ResultSet al modelo Registros
    private Registros mapRegistro(ResultSet rs) throws SQLException {
        Registros r = new Registros();
        r.setId(rs.getInt("id"));
        r.setVehiculo_id(rs.getInt("vehiculo_id"));
        r.setElemento_id(rs.getInt("elemento_id"));
        r.setFecha_hora_ingreso(rs.getTimestamp("fecha_hora_ingreso"));
        r.setFecha_hora_salida(rs.getTimestamp("fecha_hora_salida"));
        r.setObservaciones(rs.getString("observaciones"));
        // El número de documento se puede obtener después si es necesario desde el modelo Personas
        return r;
    }

    // Métodos no soportados eliminados o lanzan excepción
    public boolean insertar(Registros registro) {
        throw new UnsupportedOperationException("Usa insertar(String numeroDocumento, Registros r)");
    }

    public boolean actualizar(Registros registro) {
        throw new UnsupportedOperationException("Usa actualizar(String numeroDocumento, Registros r)");
    }
}