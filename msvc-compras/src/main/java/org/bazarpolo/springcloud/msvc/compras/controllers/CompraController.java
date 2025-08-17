package org.bazarpolo.springcloud.msvc.compras.controllers;

import feign.FeignException;
import org.bazarpolo.springcloud.msvc.compras.models.CompraDTO;
import org.bazarpolo.springcloud.msvc.compras.models.entity.Compra;
import org.bazarpolo.springcloud.msvc.compras.models.entity.EstadoCompra;
import org.bazarpolo.springcloud.msvc.compras.services.CompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/Compra")
public class CompraController {

    @Autowired
    private CompraService service;

    @GetMapping
    public List<Compra> listar() {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody CompraDTO compraDTO) {
        Optional<Compra> compraOptional;
        try {
            compraOptional = service.crearCompra(compraDTO);
        } catch (FeignException e) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("mensaje", "El producto no existe o hubo un error de comunicación: " + e.getMessage()));
        }

        if (compraOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(compraOptional.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("mensaje", "No se pudo crear la compra o el estado del Proveedor es Incativo."));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable Long id) {
        Optional<Compra> compraOptional = service.porId(id);
        if (compraOptional.isPresent())
            return ResponseEntity.ok(compraOptional.get());
        else
            return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@RequestBody CompraDTO dto, @PathVariable Long id) {
        Optional<Compra> compraOptional;
        try {
            compraOptional = service.actualizarCompra(dto, id);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("mensaje", "Producto no encontrado o error de comunicación: " + e.getMessage()));
        }

        if (compraOptional.isPresent())
            return ResponseEntity.ok(compraOptional.get());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("mensaje", "No se pudo actualizar la compra."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Compra> compraOptional = service.porId(id);

        if (compraOptional.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("mensaje", "Compra no encontrada."));

        Compra compra = compraOptional.get();
        if (compra.getEstadoCompra() == EstadoCompra.RECIBIDA)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("mensaje", "Solo se pueden eliminar compras en estado EN_PROCESO."));

        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/Proveedor/{id}")
    public ResponseEntity<?> listarCliente(@PathVariable Long id) {
        return ResponseEntity.ok(service.proveedor(id));
    }
}