package bll;

import dao.UsuarioDAO;
import dto.UsuarioDTO;
import java.util.List;

public class UsuarioBLL {

    UsuarioDAO dao = new UsuarioDAO();

    public List<UsuarioDTO> listar() {
        return dao.listar();
    }

    public boolean insertar(UsuarioDTO u) {
        if (u.getUsuario() == null || u.getUsuario().isEmpty()) return false;
        return dao.insertar(u);
    }

    public UsuarioDTO buscar(int id) {
        return dao.buscar(id);
    }

    public boolean actualizar(UsuarioDTO u) {
        return dao.actualizar(u);
    }

    public boolean eliminar(int id) {
        return dao.eliminar(id);
    }

    public UsuarioDTO login(String usuario, String password) {
        return dao.login(usuario, password);
    }
}
