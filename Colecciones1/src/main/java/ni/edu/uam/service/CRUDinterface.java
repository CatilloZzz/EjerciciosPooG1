package ni.edu.uam.service;

import java.util.List;

public interface CRUDinterface<T>{

    public  void guardar(T objeto );
    public List<T> obtenerTodos();
    public void actualizar(long id, T objeto );
    public void eliminar(long id);
    public T buscarId(long id);
}
