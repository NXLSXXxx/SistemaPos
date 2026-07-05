<%@page import="dto.UsuarioDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // Validar sesión
    HttpSession sesion = request.getSession();
    UsuarioDTO usuario = (UsuarioDTO) sesion.getAttribute("usuarioLogueado");
    
    if (usuario == null) {
        response.sendRedirect("index.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - MiguelSoft POS</title>
    <!-- Google Fonts: Inter -->
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <!-- Estilos Personalizados -->
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
    <div class="app-container">
        <!-- Sidebar Navigation -->
        <aside class="sidebar">
            <div class="sidebar-header">
                <h2>MiguelSoft POS</h2>
            </div>
            <nav class="sidebar-nav">
                <a href="dashboard.jsp" class="nav-item active">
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
                <a href="ReporteServlet" class="nav-item">
                    <i class="fas fa-chart-bar"></i> Reportes
                </a>
            </nav>
        </aside>

        <!-- Main Content -->
        <main class="main-content">
            <!-- Topbar -->
            <header class="topbar">
                <div class="user-profile">
                    <span class="user-name"><i class="fas fa-user-circle"></i> <%= usuario.getNombre() %></span>
                    <form action="LogoutServlet" method="POST" style="margin:0;">
                        <button type="submit" class="btn-logout">
                            <i class="fas fa-sign-out-alt"></i> Salir
                        </button>
                    </form>
                </div>
            </header>

            <!-- Page Content -->
            <div class="content-area">
                <h1>Bienvenido, <%= usuario.getNombre() %></h1>
                <p style="color: var(--text-secondary); margin-top: 0.5rem;">
                    Selecciona una opción del menú lateral para comenzar.
                </p>
                
                <!-- Aquí irán widgets o gráficos del dashboard en el futuro -->
            </div>
        </main>
    </div>
</body>
</html>
