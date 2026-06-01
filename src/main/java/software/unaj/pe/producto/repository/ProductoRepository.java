package software.unaj.pe.producto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import software.unaj.pe.producto.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}
