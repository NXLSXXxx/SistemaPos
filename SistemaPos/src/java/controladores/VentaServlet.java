package controladores;

import bll.ClienteBLL;
import bll.ProductoBLL;
import bll.VentaBLL;
import dto.ClienteDTO;
import dto.DetalleVentaDTO;
import dto.ProductoDTO;
import dto.UsuarioDTO;
import dto.VentaDTO;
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

@WebServlet(name = "VentaServlet", urlPatterns = {"/VentaServlet"})
public class VentaServlet extends HttpServlet {

    private ProductoBLL prodBLL = new ProductoBLL();
    private ClienteBLL clienteBLL = new ClienteBLL();
    private VentaBLL ventaBLL = new VentaBLL();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession sesion = request.getSession();
        UsuarioDTO user = (UsuarioDTO) sesion.getAttribute("usuarioLogueado");
        if (user == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        String accion = request.getParameter("accion");
        if (accion == null) accion = "nueva_venta";

        switch (accion) {
            case "nueva_venta":
                // Limpiar carrito si existe
                sesion.removeAttribute("carritoVenta");
                sesion.removeAttribute("clienteVenta");
                request.getRequestDispatcher("vistas/nueva_venta.jsp").forward(request, response);
                break;
                
            case "buscar_cliente":
                String dni = request.getParameter("dni");
                List<ClienteDTO> clientes = clienteBLL.listar();
                ClienteDTO encontrado = null;
                for (ClienteDTO c : clientes) {
                    if (c.getDni().equals(dni)) {
                        encontrado = c;
                        break;
                    }
                }
                if (encontrado != null) {
                    sesion.setAttribute("clienteVenta", encontrado);
                } else {
                    request.setAttribute("error", "Cliente no encontrado");
                }
                request.getRequestDispatcher("vistas/nueva_venta.jsp").forward(request, response);
                break;
                
            case "agregar_producto":
                String codigo = request.getParameter("codigo");
                int cantidad = Integer.parseInt(request.getParameter("cantidad"));
                
                List<ProductoDTO> productos = prodBLL.listar();
                ProductoDTO prodSelect = null;
                for (ProductoDTO p : productos) {
                    if (p.getCodigo().equals(codigo)) {
                        prodSelect = p;
                        break;
                    }
                }
                
                if (prodSelect != null) {
                    if (prodSelect.getStock() >= cantidad) {
                        List<DetalleVentaDTO> carrito = (List<DetalleVentaDTO>) sesion.getAttribute("carritoVenta");
                        if (carrito == null) carrito = new ArrayList<>();
                        
                        // Crear detalle
                        DetalleVentaDTO d = new DetalleVentaDTO();
                        d.setIdProducto(prodSelect.getIdProducto());
                        d.setCantidad(cantidad);
                        d.setPrecio(prodSelect.getPrecioVenta());
                        // Guardar la descripción en un campo temporal si es posible, o podemos re-buscar en la vista.
                        // Para simplificar, lo pasaremos a la vista sin modificar el DTO (usaremos JSP para cruzar)
                        
                        carrito.add(d);
                        sesion.setAttribute("carritoVenta", carrito);
                    } else {
                        request.setAttribute("error", "Stock insuficiente");
                    }
                } else {
                    request.setAttribute("error", "Producto no encontrado");
                }
                request.getRequestDispatcher("vistas/nueva_venta.jsp").forward(request, response);
                break;
                
            case "procesar_venta":
                List<DetalleVentaDTO> carritoFinal = (List<DetalleVentaDTO>) sesion.getAttribute("carritoVenta");
                ClienteDTO c = (ClienteDTO) sesion.getAttribute("clienteVenta");
                
                if (carritoFinal != null && !carritoFinal.isEmpty() && c != null) {
                    VentaDTO venta = new VentaDTO();
                    venta.setIdCliente(c.getIdCliente());
                    venta.setIdUsuario(user.getIdUsuario());
                    venta.setFecha(new java.sql.Timestamp(new Date().getTime())); // Fecha actual
                    venta.setTipoPago("Efectivo"); // Default
                    // El total lo calcula el DAO/BLL o aquí:
                    double total = 0;
                    for (DetalleVentaDTO d : carritoFinal) {
                        total += d.getCantidad() * d.getPrecio();
                    }
                    venta.setTotal(total);
                    
                    int idVenta = ventaBLL.procesarVenta(venta, carritoFinal);
                    if (idVenta > 0) {
                        sesion.removeAttribute("carritoVenta");
                        sesion.removeAttribute("clienteVenta");
                        request.setAttribute("mensaje", "Venta procesada exitosamente con ID: " + idVenta);
                    } else {
                        request.setAttribute("error", "Ocurrió un error al procesar la venta");
                    }
                } else {
                    request.setAttribute("error", "Faltan productos o cliente");
                }
                request.getRequestDispatcher("vistas/nueva_venta.jsp").forward(request, response);
                break;
                
            default:
                request.getRequestDispatcher("vistas/nueva_venta.jsp").forward(request, response);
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
