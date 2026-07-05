package controladores;

import bll.UsuarioBLL;
import dto.UsuarioDTO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    private UsuarioBLL bll = new UsuarioBLL();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String usuario = request.getParameter("usuario");
        String clave = request.getParameter("password");
        
        UsuarioDTO user = bll.login(usuario, clave);
        
        if (user != null) {
            // Login exitoso
            HttpSession sesion = request.getSession();
            sesion.setAttribute("usuarioLogueado", user);
            response.sendRedirect("dashboard.jsp");
        } else {
            // Login fallido
            request.setAttribute("error", "Usuario o contraseña incorrectos, o usuario inactivo.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.jsp");
    }
}
