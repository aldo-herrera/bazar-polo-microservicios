package org.bazarpolo.spingcloud.msvc.comprobantes.controller;

import org.bazarpolo.spingcloud.msvc.comprobantes.models.entity.Comprobante;
import org.bazarpolo.spingcloud.msvc.comprobantes.service.ComprobanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/comprobante")
public class ComprobanteController {
    @Autowired
    private ComprobanteService service;
    @GetMapping
    public ResponseEntity<List<Comprobante>> listar(){
        return ResponseEntity.ok(service.listar());
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id){
        Optional<Comprobante> comprobante = service.porid(id);
        if(comprobante.isPresent()) return ResponseEntity.ok(comprobante.get());
        else return ResponseEntity.noContent().build();

    }
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Comprobante comprobante){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(comprobante));
    }
    @PutMapping ("/{id}")
    public ResponseEntity<?> editar(@PathVariable Long id, @RequestBody Comprobante comprobante){
        Optional<Comprobante> comprobante1 = service.porid(id);
        if(comprobante1.isPresent()){
            Comprobante comprobante2 = comprobante1.get();
            comprobante2.setTipoComprobante(comprobante.getTipoComprobante());
            comprobante2.setIdEmpleado(comprobante.getIdEmpleado());
            comprobante2.setMetodoPago(comprobante.getMetodoPago());
            comprobante2.setObservacion(comprobante.getObservacion());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(comprobante2));
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Comprobante> comprobante1 = service.porid(id);
        if(comprobante1.isPresent()){
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    @GetMapping("/empleado/{id}")
    public ResponseEntity<?> comprobanteEmpleado(@PathVariable Long id){
        return ResponseEntity.ok(service.comprobanteEmpleado(id));
    }
    @GetMapping("/venta/{id}")
    public ResponseEntity<?> comprobanteVenta(@PathVariable Long id){
        return ResponseEntity.ok(service.comprobanteVenta(id));
    }
}
