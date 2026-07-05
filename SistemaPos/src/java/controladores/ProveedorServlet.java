package controladores;

import bll.ProveedorBLL;
import dto.ProveedorDTO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ProveedorServlet", urlPatterns = {"/ProveedorServlet"})
public class ProveedorServlet extends HttpServlet {

    private ProveedorBLL bll = new ProveedorBLL();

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
                request.setAttribute("proveedor", new ProveedorDTO());
                request.getRequestDispatcher("vistas/proveedor_form.jsp").forward(request, response);
                break;
            case "editar":
                int idEdit = Integer.parseInt(request.getParameter("id"));
                ProveedorDTO pEdit = bll.buscar(idEdit);
                request.setAttribute("proveedor", pEdit);
                request.getRequestDispatcher("vistas/proveedor_form.jsp").forward(request, response);
                break;
            case "guardar":
                guardar(request, response);
                break;
            case "eliminar":
                int idDel = Integer.parseInt(request.getParameter("id"));
                bll.eliminar(idDel);
                response.sendRedirect("ProveedorServlet?accion=listar");
                break;
            default:
                listar(request, response);
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<ProveedorDTO> lista = bll.listar();
        request.setAttribute("listaProveedores", lista);
        request.getRequestDispatcher("vistas/proveedores.jsp").forward(request, response);
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int idProveedor = 0;
        if (request.getParameter("idProveedor") != null && !request.getParameter("idProveedor").isEmpty()) {
            idProveedor = Integer.parseInt(request.getParameter("idProveedor"));
        }
        
        String ruc = request.getParameter("ruc");
        String nombre = request.getParameter("nombre");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");

        ProveedorDTO p = new ProveedorDTO(idProveedor, ruc, nombre, telefono, direccion);

        if (idProveedor == 0) {
            bll.insertar(p);
        } else {
            bll.actualizar(p);
        }

        response.sendRedirect("ProveedorServlet?accion=listar");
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
