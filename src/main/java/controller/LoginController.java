package controller;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import model.dao.UsuariosDAO;
import model.Usuarios;

@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String contrasena = request.getParameter("contrasena");
        UsuariosDAO usuariosDAO = new UsuariosDAO();
        Usuarios user = usuariosDAO.login(email, contrasena);
        if (user != null) {
            // Login exitoso
            HttpSession session = request.getSession();
            session.setAttribute("usuario", user);
            response.sendRedirect("view/registros.jsp");
        } else {
            // Login fallido
            request.setAttribute("errorLogin", "Correo o contraseña incorrectos");
            RequestDispatcher rd = request.getRequestDispatcher("view/login.jsp");
            rd.forward(request, response);
        }
    }
}