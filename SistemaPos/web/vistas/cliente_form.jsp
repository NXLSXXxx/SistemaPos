<%@page import="dto.ClienteDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sesion = request.getSession();
    if (sesion.getAttribute("usuarioLogueado") == null) {
        response.sendRedirect("../index.jsp");
        return;
    }
    ClienteDTO c = (ClienteDTO) request.getAttribute("cliente");
    boolean esEdicion = c != null && c.getIdCliente() > 0;
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><%= esEdicion ? "Editar Cliente" : "Nuevo Cliente" %> - MiguelSoft POS</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="css/styles.css">
</head>
<body style="background: var(--bg-color); display: flex; align-items: center; justify-content: center; min-height: 100vh; padding: 2rem;">
    
    <div class="crud-form-card" style="width: 100%; animation: slideUp 0.3s ease-out;">
        <div class="card-header" style="margin-bottom: 2rem;">
            <h2><%= esEdicion ? "Editar Cliente" : "Registrar Cliente" %></h2>
            <a href="ClienteServlet?accion=listar" class="btn-secondary">
                <i class="fas fa-arrow-left"></i> Volver
            </a>
        </div>

        <form action="ClienteServlet?accion=guardar" method="POST">
            <input type="hidden" name="idCliente" value="<%= esEdicion ? c.getIdCliente() : "" %>">
            
            <div class="form-row">
                <div class="form-group">
                    <label for="dni">DNI / Documento</label>
                    <input type="text" id="dni" name="dni" class="form-control" value="<%= esEdicion ? c.getDni() : "" %>" required>
                </div>
                
                <div class="form-group">
                    <label for="telefono">Teléfono</label>
                    <input type="text" id="telefono" name="telefono" class="form-control" value="<%= esEdicion ? c.getTelefono() : "" %>" required>
                </div>
            </div>
            
            <div class="form-group">
                <label for="nombre">Nombre o Razón Social</label>
                <input type="text" id="nombre" name="nombre" class="form-control" value="<%= esEdicion ? c.getNombre() : "" %>" required>
            </div>
            
            <div class="form-group">
                <label for="direccion">Dirección</label>
                <input type="text" id="direccion" name="direccion" class="form-control" value="<%= esEdicion ? c.getDireccion() : "" %>">
            </div>

            <div style="margin-top: 2rem; display: flex; gap: 1rem;">
                <button type="submit" class="btn-primary">
                    <i class="fas fa-save"></i> <%= esEdicion ? "Actualizar Cliente" : "Guardar Cliente" %>
                </button>
            </div>
        </form>
    </div>

</body>
</html>
