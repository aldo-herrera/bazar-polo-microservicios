package org.bazarpolo.springcloud.msvc.manualidades.controllers;

import feign.FeignException;
import org.bazarpolo.springcloud.msvc.manualidades.models.Material;
import org.bazarpolo.springcloud.msvc.manualidades.models.MaterialItemDTO;
import org.bazarpolo.springcloud.msvc.manualidades.models.entity.Manualidad;
import org.bazarpolo.springcloud.msvc.manualidades.services.ManualidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/manualidades")
public class ManualidadController {

    @Autowired
    private ManualidadService service;

    @GetMapping
    public ResponseEntity<List<Manualidad>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable Long id) {
        Optional<Manualidad> manualidadOptional = service.porId(id);
        if (manualidadOptional.isPresent()) {
            return ResponseEntity.ok(manualidadOptional.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Manualidad manualidad) {
        Manualidad manualidadDB = service.guardar(manualidad);
        return ResponseEntity.status(HttpStatus.CREATED).body(manualidadDB);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@RequestBody Manualidad manualidad, @PathVariable Long id) {
        Optional<Manualidad> manualidadOptional = service.porId(id);
        if (manualidadOptional.isPresent()) {
            Manualidad manualidadDB = manualidadOptional.get();
            manualidadDB.setNombre(manualidad.getNombre());
            manualidadDB.setDescripcion(manualidad.getDescripcion());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(manualidadDB));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Manualidad> manualidadOptional = service.porId(id);
        if (manualidadOptional.isPresent()) {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("asignar-materiales/{manualidadId}")
    public ResponseEntity<?> asignarMaterial(@RequestBody MaterialItemDTO dto, @PathVariable Long manualidadId) {
        Optional<Material> materialOptional;
        try {
            materialOptional = service.asignarMaterial(dto, manualidadId);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap(
                            "Mensaje",
                            "No existe material por id o hubo un error en la comunicación: " +
                                    e.getMessage()));
        }
        if (materialOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(materialOptional.get());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{manualidadId}/materiales/{materialId}")
    public ResponseEntity<?> eliminarMaterial(@PathVariable Long materialId, @PathVariable Long manualidadId) {
        try {
            Optional<Material> materialOptional = service.eliminarMaterial(materialId, manualidadId);
            if (materialOptional.isPresent()) {
                return ResponseEntity.status(HttpStatus.CREATED).body(materialOptional.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap(
                            "Mensaje",
                            "No existe material por id o hubo un error en la comunicación: " +
                                    e.getMessage()));
        }
    }

    @PostMapping("/crear-materiales/{manualidadId}")
    public ResponseEntity<?> crearMaterial(@RequestBody MaterialItemDTO materialItemDTO, @PathVariable Long manualidadId) {
        Optional<Material> materialOptional;
        try {
            materialOptional = service.crearMaterial(materialItemDTO, manualidadId);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap(
                            "Mensaje",
                            "No se pudo crear el material o hubo un error en la comunicación: " +
                                    e.getMessage()));
        }

        if (materialOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(materialOptional.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/manualidades-materiales")
    public ResponseEntity<?> obtenerMaterialesPorManualidad() {
        return ResponseEntity.ok(service.listarMaterialesPorManualidad());
    }
}
