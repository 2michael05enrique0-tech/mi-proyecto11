package software.unaj.pe.producto.service;

import software.unaj.pe.producto.entity.Producto;

import java.util.List;

public interface ProductoService {
    List<Producto> listar();
    Producto guardar(Producto producto);
    Producto obtenerPorId(Integer id);
    Producto eliminar(Integer id);

}
