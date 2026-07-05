package controladores;

import bll.CategoriaBLL;
import dto.CategoriaDTO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "CategoriaServlet", urlPatterns = {"/CategoriaServlet"})
public class CategoriaServlet extends HttpServlet {

    private CategoriaBLL bll = new CategoriaBLL();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            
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
                request.setAttribute("categoria", new CategoriaDTO());
                request.getRequestDispatcher("vistas/categoria_form.jsp").forward(request, response);
                break;
            case "editar":
                int idEdit = Integer.parseInt(request.getParameter("id"));
                CategoriaDTO catEdit = bll.buscar(idEdit);
                request.setAttribute("categoria", catEdit);
                request.getRequestDispatcher("vistas/categoria_form.jsp").forward(request, response);
                break;
            case "guardar":
                guardar(request, response);
                break;
            case "eliminar":
                int idDel = Integer.parseInt(request.getParameter("id"));
                bll.eliminar(idDel);
                response.sendRedirect("CategoriaServlet?accion=listar");
                break;
            default:
                listar(request, response);
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<CategoriaDTO> lista = bll.listar();
        request.setAttribute("listaCategorias", lista);
        request.getRequestDispatcher("vistas/categorias.jsp").forward(request, response);
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int idCategoria = 0;
        if (request.getParameter("idCategoria") != null && !request.getParameter("idCategoria").isEmpty()) {
            idCategoria = Integer.parseInt(request.getParameter("idCategoria"));
        }
        
        String nombre = request.getParameter("nombre");

        CategoriaDTO cat = new CategoriaDTO(idCategoria, nombre);

        if (idCategoria == 0) {
            bll.insertar(cat);
        } else {
            bll.actualizar(cat);
        }

        response.sendRedirect("CategoriaServlet?accion=listar");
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
