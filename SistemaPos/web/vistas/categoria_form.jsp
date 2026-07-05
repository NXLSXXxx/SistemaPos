<%@page import="dto.CategoriaDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sesion = request.getSession();
    if (sesion.getAttribute("usuarioLogueado") == null) {
        response.sendRedirect("../index.jsp");
        return;
    }
    CategoriaDTO c = (CategoriaDTO) request.getAttribute("categoria");
    boolean esEdicion = c != null && c.getIdCategoria() > 0;
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><%= esEdicion ? "Editar Categoría" : "Nueva Categoría" %> - MiguelSoft POS</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="css/styles.css">
</head>
<body style="background: var(--bg-color); display: flex; align-items: center; justify-content: center; min-height: 100vh; padding: 2rem;">
    
    <div class="crud-form-card" style="width: 100%; animation: slideUp 0.3s ease-out;">
        <div class="card-header" style="margin-bottom: 2rem;">
            <h2><%= esEdicion ? "Editar Categoría" : "Registrar Categoría" %></h2>
            <a href="CategoriaServlet?accion=listar" class="btn-secondary">
                <i class="fas fa-arrow-left"></i> Volver
            </a>
        </div>

        <form action="CategoriaServlet?accion=guardar" method="POST">
            <input type="hidden" name="idCategoria" value="<%= esEdicion ? c.getIdCategoria() : "" %>">
            
            <div class="form-group">
                <label for="nombre">Nombre de la Categoría</label>
                <input type="text" id="nombre" name="nombre" class="form-control" value="<%= esEdicion ? c.getNombre() : "" %>" required>
            </div>

            <div style="margin-top: 2rem; display: flex; gap: 1rem;">
                <button type="submit" class="btn-primary">
                    <i class="fas fa-save"></i> <%= esEdicion ? "Actualizar Categoría" : "Guardar Categoría" %>
                </button>
            </div>
        </form>
    </div>

</body>
</html>
