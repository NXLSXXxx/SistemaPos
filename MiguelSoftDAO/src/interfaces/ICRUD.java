package interfaces;

import java.util.List;

public interface ICRUD<T> {

    public boolean insertar(T objeto);

    public boolean actualizar(T objeto);

    public boolean eliminar(int id);

    public T buscar(int id);

    public List<T> listar();

}