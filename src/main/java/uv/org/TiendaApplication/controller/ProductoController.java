package uv.org.TiendaApplication.controller;

import uv.org.TiendaApplication.model.*;
import uv.org.TiendaApplication.service.*;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")

public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // Endpoint de prueba
    @GetMapping("/ping")
    public String ping() {
        return "API funcionando correctamente 🚀";
    }

    // Consultar todos los productos
    @GetMapping("/productos")
    public List<Producto> getProductos() {
        return service.getAllProductos();
    }

    // Consultar un producto por ID
    @GetMapping("/productos/{id}")
    public ResponseEntity<Producto> getProducto(@PathVariable Long id) {
        return service.getProductoById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Agregar un producto
    @PostMapping("/productos")
    public Producto addProducto(@RequestBody Producto producto) {
        return service.addProducto(producto);
    }

    // Actualizar un producto
    @PutMapping("/productos/{id}")
    public Producto updateProducto(@PathVariable Long id, @RequestBody Producto producto) {
        return service.updateProducto(id, producto);
    }

    // Eliminar un producto
    @DeleteMapping("/productos/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        service.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }
}
