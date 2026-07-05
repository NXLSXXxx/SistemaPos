package bll;

import dao.ClienteDAO;
import dto.ClienteDTO;
import java.util.List;

public class ClienteBLL {

    ClienteDAO dao = new ClienteDAO();

    public List<ClienteDTO> listar() {
        return dao.listar();
    }

    public boolean insertar(ClienteDTO c) {

        if (c.getDni() == null || c.getDni().length() < 8) return false;

        return dao.insertar(c);
    }

    public ClienteDTO buscar(int id) {
        return dao.buscar(id);
    }

    public boolean actualizar(ClienteDTO c) {
        return dao.actualizar(c);
    }

    public boolean eliminar(int id) {
        return dao.eliminar(id);
    }
}
