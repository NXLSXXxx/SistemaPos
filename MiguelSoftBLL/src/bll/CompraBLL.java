package bll;

import dao.*;
import dto.*;
import java.util.List;

public class CompraBLL {

    CompraDAO compraDAO = new CompraDAO();
    DetalleCompraDAO detalleDAO = new DetalleCompraDAO();
    ProductoDAO productoDAO = new ProductoDAO();

    public int procesarCompra(CompraDTO compra, List<DetalleCompraDTO> detalles) {

        try {

            int idCompra = compraDAO.crearCompra(compra);

            if (idCompra == 0) return 0;

            for (DetalleCompraDTO d : detalles) {

                d.setIdCompra(idCompra);

                detalleDAO.insertarDetalle(d); // Adjusted from insertarDetalleCompra to match DAO

                // 🔥 Aumentar stock
                productoDAO.aumentarStock(d.getIdProducto(), d.getCantidad());
            }

            return idCompra;

        } catch (Exception e) {
            System.out.println("Error CompraBLL: " + e.getMessage());
        }

        return 0;
    }
}
