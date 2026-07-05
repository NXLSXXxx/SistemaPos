package controladores;

import bll.VentaBLL;
import bll.ClienteBLL;
import dto.VentaDTO;
import dto.ClienteDTO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ReporteServlet", urlPatterns = {"/ReporteServlet"})
public class ReporteServlet extends HttpServlet {

    private VentaBLL ventaBLL = new VentaBLL();
    private ClienteBLL clienteBLL = new ClienteBLL();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            
        HttpSession sesion = request.getSession();
        if (sesion.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        List<VentaDTO> ventas = ventaBLL.listarVentas();
        request.setAttribute("listaVentas", ventas);
        
        // Calcular total vendido
        double totalVendido = 0;
        if (ventas != null) {
            for (VentaDTO v : ventas) {
                totalVendido += v.getTotal();
            }
        }
        request.setAttribute("totalVendido", totalVendido);
        
        // Enviamos la lista de clientes para poder cruzar el nombre en el JSP
        List<ClienteDTO> clientes = clienteBLL.listar();
        request.setAttribute("listaClientes", clientes);

        request.getRequestDispatcher("vistas/reportes.jsp").forward(request, response);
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
