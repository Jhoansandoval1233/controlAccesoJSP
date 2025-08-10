package model;

import java.sql.Timestamp;

public class Registros {
    private int id;
    private String numero_documento; 
    private int vehiculo_id;
    private int elemento_id;
    private Timestamp fecha_hora_ingreso;
    private Timestamp fecha_hora_salida;
    private String observaciones;

    // Constructor vacío
    public Registros() {}

    // Constructor completo
    public Registros(int id, String numero_documento, int vehiculo_id, int elemento_id, Timestamp fecha_hora_ingreso, Timestamp fecha_hora_salida, String observaciones) {
        this.id = id;
        this.numero_documento = numero_documento;
        this.vehiculo_id = vehiculo_id;
        this.elemento_id = elemento_id;
        this.fecha_hora_ingreso = fecha_hora_ingreso;
        this.fecha_hora_salida = fecha_hora_salida;
        this.observaciones = observaciones;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public int getElemento_id() {
        return elemento_id;
    }

    public void setElemento_id(int elemento_id) {
        this.elemento_id = elemento_id;
    }

    public Timestamp getFecha_hora_ingreso() {
        return fecha_hora_ingreso;
    }

    public void setFecha_hora_ingreso(Timestamp fecha_hora_ingreso) {
        this.fecha_hora_ingreso = fecha_hora_ingreso;
    }

    public Timestamp getFecha_hora_salida() {
        return fecha_hora_salida;
    }

    public void setFecha_hora_salida(Timestamp fecha_hora_salida) {
        this.fecha_hora_salida = fecha_hora_salida;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

}