package ni.edu.uam.controller;

import ni.edu.uam.models.Producto;
import ni.edu.uam.service.CRUDinterface;

import java.util.ArrayList;
import java.util.List;

public class ProductoController implements CRUDinterface<Producto> {



    private List<Producto> productos = new ArrayList<>();

    @Override
    public void guardar(Producto prod) {
        productos.add(prod);

    }

    @Override
    public List<Producto> obtenerTodos() {
        return productos;
    }

    @Override
    public void actualizar(long id, Producto objeto) {
     Producto producto = buscarId(id);
    if (producto != null){
        producto.setNombre(objeto.getNombre());

    }

    }

    @Override
    public void eliminar(long id) {
Producto    producto = buscarId(id);
if(producto != null){
    productos.remove(producto);
}
    }

    @Override
    public Producto buscarId(long id) {
        

        return producto;
    }
}
