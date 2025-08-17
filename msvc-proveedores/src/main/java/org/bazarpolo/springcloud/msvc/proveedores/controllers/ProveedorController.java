package org.bazarpolo.springcloud.msvc.proveedores.controllers;

import org.bazarpolo.springcloud.msvc.proveedores.models.entity.Proveedor;
import org.bazarpolo.springcloud.msvc.proveedores.services.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/Proveedor")
public class ProveedorController {

    @Autowired
    private ProveedorService service;

    @GetMapping
    public List<Proveedor> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable Long id) {
        Optional<Proveedor> proveedorOptional = service.porId(id);
        if (proveedorOptional.isPresent())
            return ResponseEntity.ok(proveedorOptional.get());
        else
            return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Proveedor proveedor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(proveedor));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@RequestBody Proveedor proveedor, @PathVariable Long id) {
        Optional<Proveedor> proveedorOptional = service.porId(id);
        if (proveedorOptional.isPresent()) {
            Proveedor proDB = proveedorOptional.get();
            proDB.setNombre(proveedor.getNombre());
            proDB.setRuc(proveedor.getRuc());
            proDB.setTelefono(proveedor.getTelefono());
            proDB.setCorreo(proveedor.getCorreo());
            proDB.setEstado(proveedor.getEstado());
            proDB.setDireccion(proveedor.getDireccion());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(proDB));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Proveedor> proveedorOptional = service.porId(id);
        if (proveedorOptional.isPresent()) {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/Compras/{id}")
    public Optional<Proveedor> listarVentas(@PathVariable Long id) {
        return service.listarCompras(id);
    }
}
