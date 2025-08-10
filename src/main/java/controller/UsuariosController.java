package controller;

import model.Usuarios;
import model.dao.UsuariosDAO;
import java.util.List;

public class UsuariosController {
    private UsuariosDAO usuariosDAO;

    public UsuariosController() {
        usuariosDAO = new UsuariosDAO();
    }

    // Login
    public Usuarios login(String email, String password) {
        return usuariosDAO.login(email, password);
    }

    // Registrar nuevo usuario
    public boolean registrarUsuario(Usuarios usuario) {
        return usuariosDAO.insertar(usuario);
    }

    // Actualizar usuario por ID
    public boolean actualizarUsuario(Usuarios usuario) {
        return usuariosDAO.actualizar(usuario);
    }

    // Actualizar por número de documento
    public boolean actualizarPorDocumento(String documento, Usuarios usuario) {
        return usuariosDAO.actualizarPorDocumento(documento, usuario);
    }

    // Eliminar usuario por ID
    public boolean eliminarUsuario(int id) {
        return usuariosDAO.eliminar(id);
    }

    // Eliminar por documento
    public boolean eliminarPorDocumento(String documento) {
        return usuariosDAO.eliminarPorDocumento(documento);
    }

    // Obtener todos los usuarios
    public List<Usuarios> listarUsuarios() {
        return usuariosDAO.listar();
    }

    // Obtener usuario por ID
    public Usuarios obtenerPorId(int id) {
        return usuariosDAO.obtenerPorId(id);
    }

    // Obtener usuario por documento
    public Usuarios obtenerPorDocumento(String documento) {
        return usuariosDAO.obtenerPorDocumento(documento);
    }
}