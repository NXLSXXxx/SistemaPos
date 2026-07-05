package controladores;

import bll.ProductoBLL;
import dto.ProductoDTO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ProductoServlet", urlPatterns = {"/ProductoServlet"})
public class ProductoServlet extends HttpServlet {

    private ProductoBLL bll = new ProductoBLL();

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
                request.setAttribute("producto", new ProductoDTO());
                // Podrías cargar las categorías aquí desde CategoriaBLL para el combobox
                request.getRequestDispatcher("vistas/producto_form.jsp").forward(request, response);
                break;
            case "editar":
                int idEdit = Integer.parseInt(request.getParameter("id"));
                ProductoDTO pEdit = bll.buscar(idEdit);
                request.setAttribute("producto", pEdit);
                request.getRequestDispatcher("vistas/producto_form.jsp").forward(request, response);
                break;
            case "guardar":
                guardar(request, response);
                break;
            case "eliminar":
                int idDel = Integer.parseInt(request.getParameter("id"));
                bll.eliminar(idDel);
                response.sendRedirect("ProductoServlet?accion=listar");
                break;
            default:
                listar(request, response);
        }
    }

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<ProductoDTO> lista = bll.listar();
        request.setAttribute("listaProductos", lista);
        request.getRequestDispatcher("vistas/productos.jsp").forward(request, response);
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int idProducto = 0;
        if (request.getParameter("idProducto") != null && !request.getParameter("idProducto").isEmpty()) {
            idProducto = Integer.parseInt(request.getParameter("idProducto"));
        }
        
        int idCategoria = Integer.parseInt(request.getParameter("idCategoria"));
        String codigo = request.getParameter("codigo");
        String descripcion = request.getParameter("descripcion");
        double precioCompra = Double.parseDouble(request.getParameter("precioCompra"));
        double precioVenta = Double.parseDouble(request.getParameter("precioVenta"));
        int stock = Integer.parseInt(request.getParameter("stock"));
        boolean estado = request.getParameter("estado") != null;

        ProductoDTO p = new ProductoDTO(idProducto, idCategoria, codigo, descripcion, precioCompra, precioVenta, stock, estado);

        if (idProducto == 0) {
            bll.insertar(p);
        } else {
            bll.actualizar(p);
        }

        response.sendRedirect("ProductoServlet?accion=listar");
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
