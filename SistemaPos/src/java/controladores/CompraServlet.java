package controladores;

import bll.ProveedorBLL;
import bll.ProductoBLL;
import bll.CompraBLL;
import dto.ProveedorDTO;
import dto.DetalleCompraDTO;
import dto.ProductoDTO;
import dto.UsuarioDTO;
import dto.CompraDTO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "CompraServlet", urlPatterns = {"/CompraServlet"})
public class CompraServlet extends HttpServlet {

    private ProductoBLL prodBLL = new ProductoBLL();
    private ProveedorBLL provBLL = new ProveedorBLL();
    private CompraBLL compraBLL = new CompraBLL();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession sesion = request.getSession();
        UsuarioDTO user = (UsuarioDTO) sesion.getAttribute("usuarioLogueado");
        if (user == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        String accion = request.getParameter("accion");
        if (accion == null) accion = "nueva_compra";

        switch (accion) {
            case "nueva_compra":
                sesion.removeAttribute("carritoCompra");
                sesion.removeAttribute("proveedorCompra");
                request.getRequestDispatcher("vistas/nueva_compra.jsp").forward(request, response);
                break;
                
            case "buscar_proveedor":
                String ruc = request.getParameter("ruc");
                List<ProveedorDTO> proveedores = provBLL.listar();
                ProveedorDTO encontrado = null;
                for (ProveedorDTO p : proveedores) {
                    if (p.getRuc().equals(ruc)) {
                        encontrado = p;
                        break;
                    }
                }
                if (encontrado != null) {
                    sesion.setAttribute("proveedorCompra", encontrado);
                } else {
                    request.setAttribute("error", "Proveedor no encontrado");
                }
                request.getRequestDispatcher("vistas/nueva_compra.jsp").forward(request, response);
                break;
                
            case "agregar_producto":
                String codigo = request.getParameter("codigo");
                int cantidad = Integer.parseInt(request.getParameter("cantidad"));
                double costo = Double.parseDouble(request.getParameter("costo"));
                
                List<ProductoDTO> productos = prodBLL.listar();
                ProductoDTO prodSelect = null;
                for (ProductoDTO p : productos) {
                    if (p.getCodigo().equals(codigo)) {
                        prodSelect = p;
                        break;
                    }
                }
                
                if (prodSelect != null) {
                    List<DetalleCompraDTO> carrito = (List<DetalleCompraDTO>) sesion.getAttribute("carritoCompra");
                    if (carrito == null) carrito = new ArrayList<>();
                    
                    DetalleCompraDTO d = new DetalleCompraDTO();
                    d.setIdProducto(prodSelect.getIdProducto());
                    d.setCantidad(cantidad);
                    d.setPrecio(costo); // Costo de compra
                    
                    carrito.add(d);
                    sesion.setAttribute("carritoCompra", carrito);
                } else {
                    request.setAttribute("error", "Producto no encontrado");
                }
                request.getRequestDispatcher("vistas/nueva_compra.jsp").forward(request, response);
                break;
                
            case "procesar_compra":
                List<DetalleCompraDTO> carritoFinal = (List<DetalleCompraDTO>) sesion.getAttribute("carritoCompra");
                ProveedorDTO p = (ProveedorDTO) sesion.getAttribute("proveedorCompra");
                String numFactura = request.getParameter("numeroFactura");
                
                if (carritoFinal != null && !carritoFinal.isEmpty() && p != null) {
                    CompraDTO compra = new CompraDTO();
                    compra.setIdProveedor(p.getIdProveedor());
                    compra.setIdUsuario(user.getIdUsuario());
                    compra.setFecha(new java.sql.Timestamp(new Date().getTime()));
                    
                    double total = 0;
                    for (DetalleCompraDTO d : carritoFinal) {
                        total += d.getCantidad() * d.getPrecio();
                    }
                    compra.setTotal(total);
                    
                    int idCompra = compraBLL.procesarCompra(compra, carritoFinal);
                    if (idCompra > 0) {
                        sesion.removeAttribute("carritoCompra");
                        sesion.removeAttribute("proveedorCompra");
                        request.setAttribute("mensaje", "Compra registrada. Stock actualizado. ID Interno: " + idCompra);
                    } else {
                        request.setAttribute("error", "Error al procesar la compra");
                    }
                } else {
                    request.setAttribute("error", "Faltan productos o proveedor");
                }
                request.getRequestDispatcher("vistas/nueva_compra.jsp").forward(request, response);
                break;
                
            default:
                request.getRequestDispatcher("vistas/nueva_compra.jsp").forward(request, response);
        }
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
