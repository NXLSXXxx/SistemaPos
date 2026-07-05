<%@page import="dto.ProductoDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sesion = request.getSession();
    if (sesion.getAttribute("usuarioLogueado") == null) {
        response.sendRedirect("../index.jsp");
        return;
    }
    ProductoDTO p = (ProductoDTO) request.getAttribute("producto");
    boolean esEdicion = p != null && p.getIdProducto() > 0;
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><%= esEdicion ? "Editar Producto" : "Nuevo Producto" %> - MiguelSoft POS</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="css/styles.css">
</head>
<body style="background: var(--bg-color); display: flex; align-items: center; justify-content: center; min-height: 100vh; padding: 2rem;">
    
    <div class="crud-form-card" style="width: 100%; animation: slideUp 0.3s ease-out;">
        <div class="card-header" style="margin-bottom: 2rem;">
            <h2><%= esEdicion ? "Editar Producto" : "Registrar Producto" %></h2>
            <a href="ProductoServlet?accion=listar" class="btn-secondary">
                <i class="fas fa-arrow-left"></i> Volver
            </a>
        </div>

        <form action="ProductoServlet?accion=guardar" method="POST">
            <input type="hidden" name="idProducto" value="<%= esEdicion ? p.getIdProducto() : "" %>">
            
            <div class="form-row">
                <div class="form-group">
                    <label for="codigo">Código de Barras / SKU</label>
                    <input type="text" id="codigo" name="codigo" class="form-control" value="<%= esEdicion ? p.getCodigo() : "" %>" required>
                </div>
                
                <div class="form-group">
                    <label for="idCategoria">Categoría (ID)</label>
                    <!-- Debería ser un select, pero usaremos input por simplicidad por ahora -->
                    <input type="number" id="idCategoria" name="idCategoria" class="form-control" value="<%= esEdicion ? p.getIdCategoria() : "1" %>" required>
                </div>
            </div>
            
            <div class="form-group">
                <label for="descripcion">Descripción del Producto</label>
                <input type="text" id="descripcion" name="descripcion" class="form-control" value="<%= esEdicion ? p.getDescripcion() : "" %>" required>
            </div>
            
            <div class="form-row">
                <div class="form-group">
                    <label for="precioCompra">Precio Compra ($)</label>
                    <input type="number" step="0.01" id="precioCompra" name="precioCompra" class="form-control" value="<%= esEdicion ? p.getPrecioCompra() : "" %>" required>
                </div>
                
                <div class="form-group">
                    <label for="precioVenta">Precio Venta ($)</label>
                    <input type="number" step="0.01" id="precioVenta" name="precioVenta" class="form-control" value="<%= esEdicion ? p.getPrecioVenta() : "" %>" required>
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="stock">Stock Actual</label>
                    <input type="number" id="stock" name="stock" class="form-control" value="<%= esEdicion ? p.getStock() : "0" %>" required>
                </div>

                <div class="form-group" style="display: flex; align-items: center; padding-top: 2rem;">
                    <label style="display: flex; align-items: center; gap: 0.5rem; cursor: pointer; font-size: 1rem;">
                        <input type="checkbox" name="estado" <%= (!esEdicion || p.isEstado()) ? "checked" : "" %> style="width: 1.2rem; height: 1.2rem;">
                        Producto Activo
                    </label>
                </div>
            </div>

            <div style="margin-top: 2rem; display: flex; gap: 1rem;">
                <button type="submit" class="btn-primary">
                    <i class="fas fa-save"></i> <%= esEdicion ? "Actualizar Producto" : "Guardar Producto" %>
                </button>
            </div>
        </form>
    </div>

</body>
</html>
