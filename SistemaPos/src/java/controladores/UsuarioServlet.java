package controladores;

import bll.UsuarioBLL;
import dto.UsuarioDTO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "UsuarioServlet", urlPatterns = {"/UsuarioServlet"})
public class UsuarioServlet extends HttpServlet {

    private UsuarioBLL bll = new UsuarioBLL();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            
        // Validar sesión
        HttpSession sesion = request.getSession();
        if (sesion.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "listar":
                listar(request, response);
                break;
            case "nuevo":
                request.setAttribute("usuario", new UsuarioDTO());
                request.getRequestDispatcher("vistas/usuario_form.jsp").forward(request, response);
                break;
            case "editar":
                int idEdit = Integer.parseInt(request.getParameter("id"));
                UsuarioDTO uEdit = bll.buscar(idEdit);
                request.setAttribute("usuario", uEdit);
                request.getRequestDispatcher("vistas/usuario_form.jsp").forward(request, response);
                break;
            case "guardar":
                guardar(request, response);
                break;
            case "eliminar":
                int idDel = Integer.parseInt(request.getParameter("id"));
                bll.eliminar(idDel);
                response.sendRedirect("UsuarioServlet?accion=listar");
                break;
            default:
                listar(request, response);
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<UsuarioDTO> lista = bll.listar();
        request.setAttribute("listaUsuarios", lista);
        request.getRequestDispatcher("vistas/usuarios.jsp").forward(request, response);
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int idUsuario = 0;
        if (request.getParameter("idUsuario") != null && !request.getParameter("idUsuario").isEmpty()) {
            idUsuario = Integer.parseInt(request.getParameter("idUsuario"));
        }
        
        int idRol = Integer.parseInt(request.getParameter("idRol"));
        String nombre = request.getParameter("nombre");
        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");
        boolean estado = request.getParameter("estado") != null; // Si el checkbox viene marcado

        UsuarioDTO u = new UsuarioDTO(idUsuario, idRol, nombre, usuario, password, estado);

        if (idUsuario == 0) {
            bll.insertar(u);
        } else {
            bll.actualizar(u);
        }

        response.sendRedirect("UsuarioServlet?accion=listar");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
