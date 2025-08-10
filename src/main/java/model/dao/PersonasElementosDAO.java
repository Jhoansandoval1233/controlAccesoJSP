package model.dao;

import model.Elementos;
import utilities.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonasElementosDAO {

    // Asociar un elemento a una persona por numero_documento
    public boolean asociarElementoAPersona(String numeroDocumento, int elementoId) {
        String sql = "INSERT INTO personas_elementos (persona_id, elemento_id, fecha_registro) " +
                     "VALUES ((SELECT id FROM personas WHERE numero_documento = ?), ?, NOW())";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, numeroDocumento);
            stmt.setInt(2, elementoId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Listar todos los elementos asociados a una persona por numero_documento
    public List<Elementos> listarElementosPorNumeroDocumento(String numeroDocumento) {
        List<Elementos> lista = new ArrayList<>();
        String sql = "SELECT e.id, e.tipo_elemento, e.serial, e.observaciones " +
                     "FROM elementos e " +
                     "JOIN personas_elementos pe ON e.id = pe.elemento_id " +
                     "JOIN personas p ON pe.persona_id = p.id " +
                     "WHERE p.numero_documento = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, numeroDocumento);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Elementos e = new Elementos();
                    e.setId(rs.getInt("id"));
                    e.setTipoElemento(rs.getString("tipo_elemento"));
                    e.setSerial(rs.getString("serial"));
                    e.setObservaciones(rs.getString("observaciones"));
                    lista.add(e);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Eliminar relación persona-elemento por número de documento y ID del elemento
    public boolean eliminarRelacion(String numeroDocumento, int elementoId) {
        String sql = "DELETE FROM personas_elementos " +
                     "WHERE persona_id = (SELECT id FROM personas WHERE numero_documento = ?) " +
                     "AND elemento_id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, numeroDocumento);
            stmt.setInt(2, elementoId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}