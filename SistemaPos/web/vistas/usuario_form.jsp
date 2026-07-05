<%@page import="dto.UsuarioDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sesion = request.getSession();
    if (sesion.getAttribute("usuarioLogueado") == null) {
        response.sendRedirect("../index.jsp");
        return;
    }
    UsuarioDTO u = (UsuarioDTO) request.getAttribute("usuario");
    boolean esEdicion = u != null && u.getIdUsuario() > 0;
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><%= esEdicion ? "Editar Usuario" : "Nuevo Usuario" %> - MiguelSoft POS</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="css/styles.css">
</head>
<body style="background: var(--bg-color); display: flex; align-items: center; justify-content: center; min-height: 100vh; padding: 2rem;">
    
    <div class="crud-form-card" style="width: 100%; animation: slideUp 0.3s ease-out;">
        <div class="card-header" style="margin-bottom: 2rem;">
            <h2><%= esEdicion ? "Editar Usuario" : "Crear Nuevo Usuario" %></h2>
            <a href="UsuarioServlet?accion=listar" class="btn-secondary">
                <i class="fas fa-arrow-left"></i> Volver
            </a>
        </div>

        <form action="UsuarioServlet?accion=guardar" method="POST">
            <input type="hidden" name="idUsuario" value="<%= esEdicion ? u.getIdUsuario() : "" %>">
            
            <div class="form-group">
                <label for="nombre">Nombre Completo</label>
                <input type="text" id="nombre" name="nombre" class="form-control" value="<%= esEdicion ? u.getNombre() : "" %>" required>
            </div>
            
            <div class="form-row">
                <div class="form-group">
                    <label for="usuario">Username</label>
                    <input type="text" id="usuario" name="usuario" class="form-control" value="<%= esEdicion ? u.getUsuario() : "" %>" required>
                </div>
                
                <div class="form-group">
                    <label for="password">Contraseña</label>
                    <input type="password" id="password" name="password" class="form-control" value="<%= esEdicion ? u.getPassword() : "" %>" required>
                </div>
            </div>
            
            <div class="form-row">
                <div class="form-group">
                    <label for="idRol">Rol del Sistema</label>
                    <select id="idRol" name="idRol" class="form-control" required>
                        <option value="1" <%= (esEdicion && u.getIdRol() == 1) ? "selected" : "" %>>Administrador</option>
                        <option value="2" <%= (esEdicion && u.getIdRol() == 2) ? "selected" : "" %>>Empleado</option>
                    </select>
                </div>
                
                <div class="form-group" style="display: flex; align-items: center; padding-top: 2rem;">
                    <label style="display: flex; align-items: center; gap: 0.5rem; cursor: pointer; font-size: 1rem;">
                        <input type="checkbox" name="estado" <%= (!esEdicion || u.isEstado()) ? "checked" : "" %> style="width: 1.2rem; height: 1.2rem;">
                        Usuario Activo
                    </label>
                </div>
            </div>

            <div style="margin-top: 2rem; display: flex; gap: 1rem;">
                <button type="submit" class="btn-primary">
                    <i class="fas fa-save"></i> <%= esEdicion ? "Actualizar Usuario" : "Guardar Usuario" %>
                </button>
            </div>
        </form>
    </div>

</body>
</html>
