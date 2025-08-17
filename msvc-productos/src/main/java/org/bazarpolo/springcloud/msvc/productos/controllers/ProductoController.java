package org.bazarpolo.springcloud.msvc.productos.controllers;

import org.bazarpolo.springcloud.msvc.productos.entity.Producto;
import org.bazarpolo.springcloud.msvc.productos.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/Producto")
public class ProductoController {

    @Autowired
    private ProductoService service;

    @GetMapping
    public List<Producto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable Long id) {
        Optional<Producto> productoOptional = service.porId(id);
        if (productoOptional.isPresent())
            return ResponseEntity.ok(productoOptional.get());
        else
            return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Producto producto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(producto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@RequestBody Producto producto, @PathVariable Long id) {
        Optional<Producto> productoOptional = service.porId(id);
        if (productoOptional.isPresent()) {
            Producto proDB = productoOptional.get();
            proDB.setDescripcion(producto.getDescripcion());
            proDB.setPrecioCompra(producto.getPrecioCompra());
            proDB.setPrecioVenta(producto.getPrecioVenta());
            proDB.setStock(producto.getStock());
            proDB.setSku(producto.getSku());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(proDB));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Producto> productoOptional = service.porId(id);
        if (productoOptional.isPresent()) {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("actualizar-stock/{id}")
    public ResponseEntity<?> aumentarStock(@PathVariable Long id, @RequestParam int cantidad) {
        Optional<Producto> productoActualizado = service.actualizarStock(id, cantidad);
        if (productoActualizado.isPresent()) {
            return ResponseEntity.ok(productoActualizado.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
