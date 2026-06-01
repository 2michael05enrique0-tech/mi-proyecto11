package software.unaj.pe.producto.service.impt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import software.unaj.pe.producto.entity.Producto;
import software.unaj.pe.producto.repository.ProductoRepository;
import software.unaj.pe.producto.service.ProductoService;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @Override
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public Producto obtenerPorId(Integer id) {
        Optional<Producto> producto = productoRepository.findById(id);
        return producto.orElse(null);
    }

    @Override
    public Producto eliminar(Integer id) {
        productoRepository.deleteById(id);
        return null;
    }
}

