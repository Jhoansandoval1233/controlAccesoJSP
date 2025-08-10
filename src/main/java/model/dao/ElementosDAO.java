package model.dao;

import model.Elementos;
import utilities.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ElementosDAO {

    // Insertar un nuevo elemento
    public int insertar(Elementos e) {
        String sql = "INSERT INTO elementos (tipo_elemento, serial, observaciones) VALUES (?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, e.getTipoElemento());
            stmt.setString(2, e.getSerial());
            stmt.setString(3, e.getObservaciones());
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1); // Devuelve el ID del nuevo elemento
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return -1;
    }

    // Listar todos los elementos
    public List<Elementos> listar() {
        List<Elementos> lista = new ArrayList<>();
        String sql = "SELECT * FROM elementos";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapElemento(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    // Obtener un elemento por ID
    public Elementos obtenerPorId(int id) {
        Elementos elemento = null;
        String sql = "SELECT * FROM elementos WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    elemento = mapElemento(rs);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return elemento;
    }

    // Actualizar un elemento
    public boolean actualizar(Elementos e) {
        String sql = "UPDATE elementos SET tipo_elemento = ?, serial = ?, observaciones = ? WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getTipoElemento());
            stmt.setString(2, e.getSerial());
            stmt.setString(3, e.getObservaciones());
            stmt.setInt(4, e.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // Eliminar un elemento por ID
    public boolean eliminar(int id) {
        String sql = "DELETE FROM elementos WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // Mapeo del ResultSet a objeto Elementos
    private Elementos mapElemento(ResultSet rs) throws SQLException {
        Elementos e = new Elementos();
        e.setId(rs.getInt("id"));
        e.setTipoElemento(rs.getString("tipo_elemento"));
        e.setSerial(rs.getString("serial"));
        e.setObservaciones(rs.getString("observaciones"));
        return e;
    }
}