package bll;

import dao.ProductoDAO;
import dto.ProductoDTO;
import java.util.List;

public class ProductoBLL {

    ProductoDAO dao = new ProductoDAO();

    public List<ProductoDTO> listar() {
        return dao.listar();
    }

    public boolean insertar(ProductoDTO p) {

        if (p.getPrecioVenta() <= 0 || p.getStock() < 0) return false;

        return dao.insertar(p);
    }

    public ProductoDTO buscar(int id) {
        return dao.buscar(id);
    }

    public boolean actualizar(ProductoDTO p) {
        return dao.actualizar(p);
    }

    public boolean eliminar(int id) {
        return dao.eliminar(id);
    }

    // 🔥 STOCK
    public boolean descontarStock(int idProducto, int cantidad) {
        return dao.descontarStock(idProducto, cantidad);
    }

    public boolean aumentarStock(int idProducto, int cantidad) {
        return dao.aumentarStock(idProducto, cantidad);
    }
}
