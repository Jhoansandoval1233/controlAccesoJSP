package controller;

import java.util.List;
import model.PersonasVehiculos;
import model.dao.PersonasVehiculosDAO;

public class PersonasVehiculosController {
    private final PersonasVehiculosDAO dao;

    public PersonasVehiculosController() {
        dao = new PersonasVehiculosDAO();
    }

    // Listar todas las relaciones persona-vehículo
    public List<PersonasVehiculos> listar() {
        return dao.listar();
    }

    // Insertar una nueva relación persona-vehículo
    public boolean insertar(PersonasVehiculos pv) {
        return dao.insertar(pv);
    }

    // Eliminar una relación específica usando número de documento
    public boolean eliminar(String numeroDocumento, int vehiculoId) {
        return dao.eliminar(numeroDocumento, vehiculoId);
    }

    // Obtener relaciones por número de documento
    public List<PersonasVehiculos> obtenerPorNumeroDocumento(String numeroDocumento) {
        return dao.obtenerPorNumeroDocumento(numeroDocumento);
    }
}