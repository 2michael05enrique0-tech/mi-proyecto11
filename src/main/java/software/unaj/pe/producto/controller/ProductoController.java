package software.unaj.pe.producto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import software.unaj.pe.producto.entity.Producto;
import software.unaj.pe.producto.service.ProductoService;

import java.util.List;

@RestController
@RequestMapping("/productos")


public class ProductoController {
    @Autowired
    private ProductoService productoService;
    @GetMapping
    public List<Producto> listar(){
        return productoService.listar();
    }
    @PostMapping
    public Producto guardar(@RequestBody Producto producto){
        return productoService.guardar(producto);
    }
    @GetMapping("/{id}")
    public Producto obtenerPorId(@PathVariable Integer id){
        return productoService.obtenerPorId(id);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        productoService.eliminar(id);
    }
}

