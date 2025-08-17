package org.bazarpolo.springcloud.msvc.materiales.controllers;

import org.bazarpolo.springcloud.msvc.materiales.models.entity.Material;
import org.bazarpolo.springcloud.msvc.materiales.services.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("api/materiales")
public class MaterialController {

    @Autowired
    private MaterialService service;

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable Long id) {
        Optional<Material> materialOptional = service.porId(id);
        if (materialOptional.isPresent()) {
            return ResponseEntity.ok(materialOptional.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Material material) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(material));
    }

    @PutMapping("{id}")
    public ResponseEntity<?> editar(@RequestBody Material material, @PathVariable Long id) {
        Optional<Material> optionalMaterial = service.porId(id);
        if (optionalMaterial.isPresent()) {
            Material materialDB = optionalMaterial.get();
            materialDB.setNombre(material.getNombre());
            materialDB.setDescripcion(material.getDescripcion());
            materialDB.setCategoria(material.getCategoria());
            materialDB.setPrecio(material.getPrecio());
            materialDB.setUnidad(material.getUnidad());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(materialDB));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Material> optionalMaterial = service.porId(id);
        if (optionalMaterial.isPresent()) {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
