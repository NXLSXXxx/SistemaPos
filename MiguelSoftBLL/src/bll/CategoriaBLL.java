package bll;

import dao.CategoriaDAO;
import dto.CategoriaDTO;
import java.util.List;

public class CategoriaBLL {

    CategoriaDAO dao = new CategoriaDAO();

    public List<CategoriaDTO> listar() {
        return dao.listar();
    }

    public boolean insertar(CategoriaDTO c) {
        return dao.insertar(c);
    }

    public CategoriaDTO buscar(int id) {
        return dao.buscar(id);
    }

    public boolean actualizar(CategoriaDTO c) {
        return dao.actualizar(c);
    }

    public boolean eliminar(int id) {
        return dao.eliminar(id);
    }
}
