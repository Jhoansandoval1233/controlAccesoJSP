package controller;

import java.util.List;
import model.Personas;
import model.dao.PersonasDAO;

public class PersonasController {

    private final PersonasDAO dao;

    public PersonasController() {
        dao = new PersonasDAO();
    }

    // Listar todas las personas
    public List<Personas> listar() {
        return dao.listar();
    }

    // Obtener persona por número de documento
    public Personas obtenerPorDocumento(String numeroDocumento) {
        return dao.obtenerPorNumeroDocumento(numeroDocumento);
    }

    // Insertar nueva persona
    public boolean insertar(Personas persona) {
        return dao.insertar(persona);
    }

    // Actualizar persona existente por número de documento
    public boolean actualizar(Personas persona) {
        return dao.actualizarPorNumeroDocumento(persona);
    }

    // Eliminar persona por número de documento
    public boolean eliminar(String numeroDocumento) {
        return dao.eliminarPorNumeroDocumento(numeroDocumento);
    }
}