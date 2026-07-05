package bll;

import dao.ProveedorDAO;
import dto.ProveedorDTO;
import java.util.List;

public class ProveedorBLL {

    ProveedorDAO dao = new ProveedorDAO();

    public List<ProveedorDTO> listar() {
        return dao.listar();
    }

    public boolean insertar(ProveedorDTO p) {
        return dao.insertar(p);
    }

    public ProveedorDTO buscar(int id) {
        return dao.buscar(id);
    }

    public boolean actualizar(ProveedorDTO p) {
        return dao.actualizar(p);
    }

    public boolean eliminar(int id) {
        return dao.eliminar(id);
    }
}
