package uv.org.TiendaApplication.repository;

import uv.org.TiendaApplication.model.Producto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductoRepository {

    private final List<Producto> productos = new ArrayList<>();
    private Long nextId = 1L;

    public List<Producto> findAll() {
        return productos;
    }

    public Optional<Producto> findById(Long id) {
        return productos.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Producto save(Producto producto) {
        if (producto.getId() == null) {
            producto.setId(nextId++);
            productos.add(producto);
        } else {
            productos.removeIf(p -> p.getId().equals(producto.getId()));
            productos.add(producto);
        }
        return producto;
    }

    public void deleteById(Long id) {
        productos.removeIf(p -> p.getId().equals(id));
    }
}