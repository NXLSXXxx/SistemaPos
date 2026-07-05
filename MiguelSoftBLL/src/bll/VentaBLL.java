package bll;

import dao.*;
import dto.*;
import java.util.List;

public class VentaBLL {

    VentaDAO ventaDAO = new VentaDAO();
    DetalleVentaDAO detalleDAO = new DetalleVentaDAO();
    ProductoDAO productoDAO = new ProductoDAO();

    public int procesarVenta(VentaDTO venta, List<DetalleVentaDTO> detalles) {

        try {

            // 1. Crear venta
            int idVenta = ventaDAO.crearVenta(venta);

            if (idVenta == 0) return 0;

            // 2. Procesar detalles
            for (DetalleVentaDTO d : detalles) {

                d.setIdVenta(idVenta);

                detalleDAO.insertarDetalle(d);

                // 3. Descontar stock
                productoDAO.descontarStock(d.getIdProducto(), d.getCantidad());
            }

            return idVenta;

        } catch (Exception e) {
            System.out.println("Error VentaBLL: " + e.getMessage());
        }

        return 0;
    }

    public List<VentaDTO> listarVentas() {
        return ventaDAO.listarVentas();
    }
}
