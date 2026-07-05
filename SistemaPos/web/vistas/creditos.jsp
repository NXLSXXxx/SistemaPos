<%@page import="java.util.List"%>
<%@page import="dto.CreditoDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sesion = request.getSession();
    dto.UsuarioDTO usuarioLogueado = (dto.UsuarioDTO) sesion.getAttribute("usuarioLogueado");
    if (usuarioLogueado == null) {
        response.sendRedirect("../index.jsp");
        return;
    }
    List<CreditoDTO> lista = (List<CreditoDTO>) request.getAttribute("listaCreditos");
    String mensaje = (String) request.getAttribute("mensaje");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Créditos - MiguelSoft POS</title>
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
                <a href="CreditoServlet?accion=listar" class="nav-item active">
                    <i class="fas fa-money-bill-wave"></i> Créditos
                </a>
                <a href="ReporteServlet" class="nav-item">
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
                <div class="card-header">
                    <h2>Cuentas por Cobrar (Créditos)</h2>
                </div>

                <% if (error != null) { %>
                    <div class="alert alert-danger" style="margin-bottom: 1rem;"><%= error %></div>
                <% } %>
                <% if (mensaje != null) { %>
                    <div class="alert" style="background: #d1fae5; color: #065f46; border: 1px solid #10b981; padding: 1rem; border-radius: 0.5rem; margin-bottom: 1rem;"><%= mensaje %></div>
                <% } %>

                <div class="table-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th># Crédito</th>
                                <th># Venta Asoc.</th>
                                <th>Fecha Venc.</th>
                                <th>Saldo Pendiente</th>
                                <th>Estado</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% if(lista != null && !lista.isEmpty()) { 
                                for(CreditoDTO c : lista) { 
                            %>
                            <tr>
                                <td><%= c.getIdCredito() %></td>
                                <td>#<%= c.getIdVenta() %></td>
                                <td><%= c.getFechaVencimiento() %></td>
                                <td><strong>$<%= String.format("%.2f", c.getSaldo()) %></strong></td>
                                <td>
                                    <% if("Pagado".equalsIgnoreCase(c.getEstado())) { %>
                                        <span class="badge badge-active"><%= c.getEstado() %></span>
                                    <% } else { %>
                                        <span class="badge badge-inactive"><%= c.getEstado() %></span>
                                    <% } %>
                                </td>
                                <td>
                                    <% if(c.getSaldo() > 0) { %>
                                    <div class="action-buttons">
                                        <a href="CreditoServlet?accion=preparar_pago&id=<%= c.getIdCredito() %>&saldo=<%= c.getSaldo() %>" class="btn-primary" style="padding: 0.5rem 1rem; font-size: 0.875rem;">
                                            <i class="fas fa-hand-holding-usd"></i> Abonar
                                        </a>
                                    </div>
                                    <% } %>
                                </td>
                            </tr>
                            <% } } else { %>
                            <tr>
                                <td colspan="6" style="text-align: center;">No hay cuentas por cobrar.</td>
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
