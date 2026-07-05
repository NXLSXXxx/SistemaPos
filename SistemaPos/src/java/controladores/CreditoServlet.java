package controladores;

import bll.CreditoBLL;
import dto.CreditoDTO;
import dto.PagoCreditoDTO;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "CreditoServlet", urlPatterns = {"/CreditoServlet"})
public class CreditoServlet extends HttpServlet {

    private CreditoBLL creditoBLL = new CreditoBLL();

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
                List<CreditoDTO> creditos = creditoBLL.listarCreditos();
                request.setAttribute("listaCreditos", creditos);
                request.getRequestDispatcher("vistas/creditos.jsp").forward(request, response);
                break;
                
            case "preparar_pago":
                int idCredito = Integer.parseInt(request.getParameter("id"));
                double saldoActual = Double.parseDouble(request.getParameter("saldo"));
                request.setAttribute("idCredito", idCredito);
                request.setAttribute("saldoActual", saldoActual);
                request.getRequestDispatcher("vistas/credito_pago.jsp").forward(request, response);
                break;
                
            case "procesar_pago":
                int idCred = Integer.parseInt(request.getParameter("idCredito"));
                double saldoAct = Double.parseDouble(request.getParameter("saldoActual"));
                double montoAbono = Double.parseDouble(request.getParameter("montoAbono"));
                
                if (montoAbono > 0 && montoAbono <= saldoAct) {
                    PagoCreditoDTO pago = new PagoCreditoDTO();
                    pago.setIdCredito(idCred);
                    pago.setMonto(montoAbono);
                    pago.setFecha(new java.sql.Date(new Date().getTime()));
                    
                    if (creditoBLL.pagarCredito(pago)) {
                        request.setAttribute("mensaje", "Abono registrado correctamente.");
                    } else {
                        request.setAttribute("error", "Error al registrar el abono.");
                    }
                } else {
                    request.setAttribute("error", "Monto inválido. No puede ser mayor al saldo pendiente ni menor o igual a cero.");
                }
                
                // Volver a listar
                request.setAttribute("listaCreditos", creditoBLL.listarCreditos());
                request.getRequestDispatcher("vistas/creditos.jsp").forward(request, response);
                break;
                
            default:
                response.sendRedirect("CreditoServlet?accion=listar");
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
