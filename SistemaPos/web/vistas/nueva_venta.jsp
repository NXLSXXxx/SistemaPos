<%@page import="dto.ProductoDTO"%>
<%@page import="bll.ProductoBLL"%>
<%@page import="dto.DetalleVentaDTO"%>
<%@page import="java.util.List"%>
<%@page import="dto.ClienteDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sesion = request.getSession();
    dto.UsuarioDTO usuarioLogueado = (dto.UsuarioDTO) sesion.getAttribute("usuarioLogueado");
    if (usuarioLogueado == null) {
        response.sendRedirect("../index.jsp");
        return;
    }
    
    ClienteDTO cliente = (ClienteDTO) sesion.getAttribute("clienteVenta");
    List<DetalleVentaDTO> carrito = (List<DetalleVentaDTO>) sesion.getAttribute("carritoVenta");
    
    String error = (String) request.getAttribute("error");
    String mensaje = (String) request.getAttribute("mensaje");
    
    ProductoBLL prodBll = new ProductoBLL();
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Punto de Venta - MiguelSoft POS</title>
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
                <a href="VentaServlet?accion=nueva_venta" class="nav-item active">
                    <i class="fas fa-shopping-cart"></i> Ventas
                </a>
                <a href="CompraServlet?accion=nueva_compra" class="nav-item">
                    <i class="fas fa-shopping-bag"></i> Compras
                </a>
                <a href="CreditoServlet?accion=listar" class="nav-item">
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

            <div class="content-area" style="padding: 1rem;">
                <h2 style="margin-bottom: 1rem;">Nueva Venta</h2>

                <% if (error != null) { %>
                    <div class="alert alert-danger"><%= error %></div>
                <% } %>
                <% if (mensaje != null) { %>
                    <div class="alert" style="background: #d1fae5; color: #065f46; border: 1px solid #10b981; padding: 1rem; border-radius: 0.5rem; margin-bottom: 1rem;">
                        <%= mensaje %>
                    </div>
                <% } %>

                <div style="display: grid; grid-template-columns: 1fr 2fr; gap: 2rem;">
                    
                    <!-- Panel Izquierdo: Buscadores -->
                    <div>
                        <!-- Buscar Cliente -->
                        <div class="crud-form-card" style="padding: 1.5rem; margin-bottom: 1.5rem;">
                            <h3 style="margin-bottom: 1rem; font-size: 1.1rem;">1. Cliente</h3>
                            <form action="VentaServlet?accion=buscar_cliente" method="POST" style="display: flex; gap: 0.5rem;">
                                <input type="text" name="dni" class="form-control" placeholder="DNI del cliente..." required>
                                <button type="submit" class="btn-primary" style="width: auto;">Buscar</button>
                            </form>
                            <% if (cliente != null) { %>
                                <div style="margin-top: 1rem; padding: 1rem; background: #f9fafb; border-radius: 0.5rem; border: 1px solid var(--border-color);">
                                    <strong>Cliente:</strong> <%= cliente.getNombre() %><br>
                                    <small><%= cliente.getDni() %></small>
                                </div>
                            <% } %>
                        </div>

                        <!-- Buscar Producto -->
                        <div class="crud-form-card" style="padding: 1.5rem;">
                            <h3 style="margin-bottom: 1rem; font-size: 1.1rem;">2. Agregar Producto</h3>
                            <form action="VentaServlet?accion=agregar_producto" method="POST">
                                <div class="form-group">
                                    <input type="text" name="codigo" class="form-control" placeholder="Código de barras..." required autofocus>
                                </div>
                                <div class="form-group" style="display: flex; gap: 0.5rem; align-items: center;">
                                    <label style="margin: 0; white-space: nowrap;">Cantidad:</label>
                                    <input type="number" name="cantidad" class="form-control" value="1" min="1" required style="width: 100px;">
                                    <button type="submit" class="btn-success" style="width: 100%; justify-content: center;">Agregar</button>
                                </div>
                            </form>
                        </div>
                    </div>

                    <!-- Panel Derecho: Carrito y Totales -->
                    <div class="crud-form-card" style="padding: 1.5rem; display: flex; flex-direction: column;">
                        <h3 style="margin-bottom: 1rem; font-size: 1.1rem;">3. Detalle de Venta</h3>
                        
                        <div class="table-container" style="flex: 1; overflow-y: auto; max-height: 400px; margin-bottom: 1.5rem;">
                            <table class="table">
                                <thead>
                                    <tr>
                                        <th>Producto</th>
                                        <th>Cant.</th>
                                        <th>Precio</th>
                                        <th>Subtotal</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <% 
                                        double total = 0;
                                        if (carrito != null) { 
                                            for(DetalleVentaDTO d : carrito) {
                                                ProductoDTO p = prodBll.buscar(d.getIdProducto());
                                                String pNombre = (p != null) ? p.getDescripcion() : "Desconocido";
                                                double subtotal = d.getCantidad() * d.getPrecio();
                                                total += subtotal;
                                    %>
                                    <tr>
                                        <td><%= pNombre %></td>
                                        <td><%= d.getCantidad() %></td>
                                        <td>$<%= String.format("%.2f", d.getPrecio()) %></td>
                                        <td><strong>$<%= String.format("%.2f", subtotal) %></strong></td>
                                    </tr>
                                    <% } } else { %>
                                    <tr>
                                        <td colspan="4" style="text-align: center; color: var(--text-secondary);">El carrito está vacío</td>
                                    </tr>
                                    <% } %>
                                </tbody>
                            </table>
                        </div>

                        <div style="display: flex; justify-content: space-between; align-items: center; border-top: 2px dashed var(--border-color); padding-top: 1.5rem;">
                            <h2 style="font-size: 2rem; color: var(--primary-color);">Total: $<%= String.format("%.2f", total) %></h2>
                            
                            <form action="VentaServlet?accion=procesar_venta" method="POST">
                                <button type="submit" class="btn-primary" style="font-size: 1.25rem; padding: 1rem 2rem;" 
                                        <%= (carrito == null || carrito.isEmpty() || cliente == null) ? "disabled style='background: gray; cursor: not-allowed;'" : "" %>>
                                    <i class="fas fa-check-circle"></i> Confirmar Venta
                                </button>
                            </form>
                        </div>
                    </div>
                </div>

            </div>
        </main>
    </div>
</body>
</html>
