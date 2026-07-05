<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sesion = request.getSession();
    if (sesion.getAttribute("usuarioLogueado") == null) {
        response.sendRedirect("../index.jsp");
        return;
    }
    
    Integer idCredito = (Integer) request.getAttribute("idCredito");
    Double saldoActual = (Double) request.getAttribute("saldoActual");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Abono a Crédito - MiguelSoft POS</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="css/styles.css">
</head>
<body style="background: var(--bg-color); display: flex; align-items: center; justify-content: center; min-height: 100vh; padding: 2rem;">
    
    <div class="crud-form-card" style="width: 100%; max-width: 500px; animation: slideUp 0.3s ease-out;">
        <div class="card-header" style="margin-bottom: 2rem;">
            <h2>Registrar Abono</h2>
            <a href="CreditoServlet?accion=listar" class="btn-secondary">
                <i class="fas fa-arrow-left"></i> Volver
            </a>
        </div>

        <form action="CreditoServlet?accion=procesar_pago" method="POST">
            <input type="hidden" name="idCredito" value="<%= idCredito %>">
            <input type="hidden" name="saldoActual" value="<%= saldoActual %>">
            
            <div style="background: #f3f4f6; padding: 1.5rem; border-radius: 0.5rem; margin-bottom: 1.5rem; text-align: center;">
                <p style="color: var(--text-secondary); margin-bottom: 0.5rem;">Saldo Pendiente Actual</p>
                <h3 style="font-size: 2rem; color: #dc2626;">$<%= String.format("%.2f", saldoActual) %></h3>
            </div>

            <div class="form-group">
                <label for="montoAbono" style="font-size: 1.1rem; font-weight: 600;">Monto a Abonar ($)</label>
                <input type="number" step="0.01" id="montoAbono" name="montoAbono" class="form-control" style="font-size: 1.5rem; padding: 1rem;" max="<%= saldoActual %>" required autofocus>
            </div>

            <div style="margin-top: 2rem;">
                <button type="submit" class="btn-primary" style="width: 100%; justify-content: center; font-size: 1.2rem; padding: 1rem;">
                    <i class="fas fa-check"></i> Procesar Abono
                </button>
            </div>
        </form>
    </div>

</body>
</html>
