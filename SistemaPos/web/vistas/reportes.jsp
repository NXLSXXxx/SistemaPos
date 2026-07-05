<%@page import="dto.ClienteDTO"%>
<%@page import="java.util.List"%>
<%@page import="dto.VentaDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sesion = request.getSession();
    dto.UsuarioDTO usuarioLogueado = (dto.UsuarioDTO) sesion.getAttribute("usuarioLogueado");
    if (usuarioLogueado == null) {
        response.sendRedirect("../index.jsp");
        return;
    }
    List<VentaDTO> listaVentas = (List<VentaDTO>) request.getAttribute("listaVentas");
    List<ClienteDTO> listaClientes = (List<ClienteDTO>) request.getAttribute("listaClientes");
    Double totalVendido = (Double) request.getAttribute("totalVendido");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Reportes - MiguelSoft POS</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
    <div class="app-container">
        <!-- Sidebar -->
        <aside class="sidebar">
            <div class="sidebar-header">
                <h2>MiguelSoft POS</h2>
            </div>
            <nav class="sidebar-nav">
                <a href="dashboard.jsp" class="nav-item">
                    <i class="fas fa-home"></i> Dashboard
                </a>
                <a href="UsuarioServlet?accion=listar" class="nav-item">
                    <i class="fas fa-users"></i> Usuarios
                </a>
                <a href="ClienteServlet?accion=listar" class="nav-item">
                    <i class="fas fa-user-tag"></i> Clientes
                </a>
                <a href="ProductoServlet?accion=listar" class="nav-item">
                    <i class="fas fa-box"></i> Productos
                </a>
                <a href="CategoriaServlet?accion=listar" class="nav-item">
                    <i class="fas fa-tags"></i> Categorías
                </a>
                <a href="ProveedorServlet?accion=listar" class="nav-item">
                    <i class="fas fa-truck"></i> Proveedores
                </a>
                <a href="VentaServlet?accion=nueva_venta" class="nav-item">
                    <i class="fas fa-shopping-cart"></i> Ventas
                </a>
                <a href="CompraServlet?accion=nueva_compra" class="nav-item">
                    <i class="fas fa-shopping-bag"></i> Compras
                </a>
                <a href="CreditoServlet?accion=listar" class="nav-item">
                    <i class="fas fa-money-bill-wave"></i> Créditos
                </a>
                <a href="ReporteServlet" class="nav-item active">
                    <i class="fas fa-chart-bar"></i> Reportes
                </a>
            </nav>
        </aside>

        <!-- Main Content -->
        <main class="main-content">
            <header class="topbar">
                <div class="user-profile">
                    <span class="user-name"><i class="fas fa-user-circle"></i> <%= usuarioLogueado.getNombre() %></span>
                    <form action="LogoutServlet" method="POST" style="margin:0;">
                        <button type="submit" class="btn-logout"><i class="fas fa-sign-out-alt"></i> Salir</button>
                    </form>
                </div>
            </header>

            <div class="content-area">
                <div class="card-header" style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 2rem;">
                    <h2>Reporte de Ventas</h2>
                    <div style="background: var(--primary-color); color: white; padding: 1rem 2rem; border-radius: 0.5rem; font-size: 1.5rem; font-weight: 700;">
                        Total Ingresos: $<%= String.format("%.2f", (totalVendido != null ? totalVendido : 0.0)) %>
                    </div>
                </div>

                <div class="table-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>ID Venta</th>
                                <th>Fecha</th>
                                <th>Cliente</th>
                                <th>Total ($)</th>
                                <th>Tipo de Pago</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% 
                            if(listaVentas != null && !listaVentas.isEmpty()) { 
                                for(VentaDTO v : listaVentas) { 
                                    String nombreCliente = "Desconocido";
                                    if(listaClientes != null) {
                                        for(ClienteDTO c : listaClientes) {
                                            if(c.getIdCliente() == v.getIdCliente()) {
                                                nombreCliente = c.getNombre();
                                                break;
                                            }
                                        }
                                    }
                            %>
                            <tr>
                                <td>#<%= v.getIdVenta() %></td>
                                <td><%= v.getFecha() %></td>
                                <td><%= nombreCliente %></td>
                                <td><strong>$<%= String.format("%.2f", v.getTotal()) %></strong></td>
                                <td><span class="badge badge-active"><%= v.getTipoPago() == null ? "Efectivo" : v.getTipoPago() %></span></td>
                            </tr>
                            <%  } 
                            } else { %>
                            <tr>
                                <td colspan="5" style="text-align: center;">No hay ventas registradas.</td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </main>
    </div>
</body>
</html>
