package model;

import java.sql.Timestamp;

public class PersonasElementos {

    private int persona_id;
    private int elemento_id;
    private Timestamp fecha_registro;

    // Getters y Setters principales (compatibles con DAO)
    public int getPersona_id() {
        return persona_id;
    }

    public void setPersona_id(int persona_id) {
        this.persona_id = persona_id;
    }

    public int getElemento_id() {
        return elemento_id;
    }

    public void setElemento_id(int elemento_id) {
        this.elemento_id = elemento_id;
    }

    public Timestamp getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(Timestamp fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    // Métodos alternativos (por si el DAO los necesita con notación camelCase)
    public int getPersonaId() {
        return persona_id;
    }

    public void setPersonaId(int persona_id) {
        this.persona_id = persona_id;
    }

    public int getElementoId() {
        return elemento_id;
    }

    public void setElementoId(int elemento_id) {
        this.elemento_id = elemento_id;
    }

    public Timestamp getFechaRegistro() {
        return fecha_registro;
    }

    public void setFechaRegistro(Timestamp fecha_registro) {
        this.fecha_registro = fecha_registro;
    }
}