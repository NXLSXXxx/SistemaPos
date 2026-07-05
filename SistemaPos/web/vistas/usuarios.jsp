<%@page import="java.util.List"%>
<%@page import="dto.UsuarioDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sesion = request.getSession();
    UsuarioDTO usuarioLogueado = (UsuarioDTO) sesion.getAttribute("usuarioLogueado");
    if (usuarioLogueado == null) {
        response.sendRedirect("../index.jsp");
        return;
    }
    List<UsuarioDTO> lista = (List<UsuarioDTO>) request.getAttribute("listaUsuarios");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Usuarios - MiguelSoft POS</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
    <div class="app-container">
        <!-- Sidebar -->
        <!-- Sidebar incluido directamente en el código para evitar errores -->
        <aside class="sidebar">
            <div class="sidebar-header">
                <h2>MiguelSoft POS</h2>
            </div>
            <nav class="sidebar-nav">
                <a href="dashboard.jsp" class="nav-item">
                    <i class="fas fa-home"></i> Dashboard
                </a>
                <a href="UsuarioServlet?accion=listar" class="nav-item active">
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
                    <h2>Gestión de Usuarios</h2>
                    <a href="UsuarioServlet?accion=nuevo" class="btn-success">
                        <i class="fas fa-plus"></i> Nuevo Usuario
                    </a>
                </div>

                <div class="table-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Nombre</th>
                                <th>Usuario</th>
                                <th>Rol</th>
                                <th>Estado</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% if(lista != null) { 
                                for(UsuarioDTO u : lista) { 
                            %>
                            <tr>
                                <td><%= u.getIdUsuario() %></td>
                                <td><%= u.getNombre() %></td>
                                <td><%= u.getUsuario() %></td>
                                <td><%= u.getIdRol() == 1 ? "Admin" : "Empleado" %></td>
                                <td>
                                    <% if(u.isEstado()) { %>
                                        <span class="badge badge-active">Activo</span>
                                    <% } else { %>
                                        <span class="badge badge-inactive">Inactivo</span>
                                    <% } %>
                                </td>
                                <td>
                                    <div class="action-buttons">
                                        <a href="UsuarioServlet?accion=editar&id=<%= u.getIdUsuario() %>" class="btn-icon edit" title="Editar">
                                            <i class="fas fa-edit"></i>
                                        </a>
                                        <a href="UsuarioServlet?accion=eliminar&id=<%= u.getIdUsuario() %>" class="btn-icon delete" title="Eliminar" onclick="return confirm('¿Seguro que deseas eliminar este usuario?');">
                                            <i class="fas fa-trash"></i>
                                        </a>
                                    </div>
                                </td>
                            </tr>
                            <% } } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </main>
    </div>
</body>
</html>
