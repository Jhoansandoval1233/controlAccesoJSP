/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controller;

import model.Registros;
import model.dao.RegistrosDAO;

import java.util.List;

public class RegistrosController {
    
    private RegistrosDAO registrosDAO;

    public RegistrosController() {
        this.registrosDAO = new RegistrosDAO();
    }

    public List<Registros> obtenerTodos() {
        return registrosDAO.listar();
    }

    public Registros obtenerPorId(int id) {
        return registrosDAO.obtenerPorId(id);
    }

    public boolean crearRegistro(Registros registro) {
        return registrosDAO.insertar(registro);
    }

    public boolean actualizarRegistro(Registros registro) {
        return registrosDAO.actualizar(registro);
    }

    public boolean eliminarRegistro(int id) {
        return registrosDAO.eliminar(id);
    }
}

