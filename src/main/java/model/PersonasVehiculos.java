package model;

import java.sql.Timestamp;

public class PersonasVehiculos {
    private String numero_documento; // ✅ Reemplaza persona_id
    private int vehiculo_id;
    private Timestamp fecha_registro;

    // Getters y Setters
    public String getNumero_documento() {
        return numero_documento;
    }

    public void setNumero_documento(String numero_documento) {
        this.numero_documento = numero_documento;
    }

    public int getVehiculo_id() {
        return vehiculo_id;
    }

    public void setVehiculo_id(int vehiculo_id) {
        this.vehiculo_id = vehiculo_id;
    }

    public Timestamp getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(Timestamp fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    // Getters/Setters alternos si tu IDE o DAO los requiere
    public String getNumeroDocumento() {
        return numero_documento;
    }

    public void setNumeroDocumento(String numero_documento) {
        this.numero_documento = numero_documento;
    }

    public int getVehiculoId() {
        return vehiculo_id;
    }

    public void setVehiculoId(int vehiculo_id) {
        this.vehiculo_id = vehiculo_id;
    }

    public Timestamp getFechaRegistro() {
        return fecha_registro;
    }

    public void setFechaRegistro(Timestamp fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public void setPersona_id(int aInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}