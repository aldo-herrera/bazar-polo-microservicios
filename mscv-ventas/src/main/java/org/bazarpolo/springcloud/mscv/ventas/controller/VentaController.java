package org.bazarpolo.springcloud.mscv.ventas.controller;

import feign.FeignException;
import org.bazarpolo.springcloud.mscv.ventas.models.dtos.ManualidadVentaDTO;
import org.bazarpolo.springcloud.mscv.ventas.models.entity.Venta;
import org.bazarpolo.springcloud.mscv.ventas.services.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/venta")
public class VentaController {
    @Autowired
    VentaService service;
    @GetMapping
    public ResponseEntity<List<org.bazarpolo.springcloud.mscv.ventas.models.entity.Venta>> listar(){
        return ResponseEntity.ok(service.listar());
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id){
        Optional<Venta> venta = service.porId(id);
        if(venta.isPresent()) return ResponseEntity.ok(venta.get());
        else return ResponseEntity.notFound().build();

    }
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Venta venta){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.ventaProducto(venta));
    }
    @PutMapping ("/{id}")
    public ResponseEntity<?> editar(@PathVariable Long id, @RequestBody Venta venta){
        Optional<Venta> venta1 = service.porId(id);
        if(venta1.isPresent()){
            Venta venta2 = venta1.get();
            venta2.setTipoVenta(venta.getTipoVenta());
            venta2.setIdEmpleado(venta.getIdEmpleado());
            venta2.setEstadoVenta(venta.getEstadoVenta());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(venta2));
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Venta> venta1 = service.porId(id);
        if(venta1 .isPresent()){
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    @GetMapping("/empleados/{id}")
    public ResponseEntity<?> listarEmpleado(@PathVariable Long id){
        return ResponseEntity.ok((service.empleado(id)));
    }

    @GetMapping("/cliente/{id}")
    public ResponseEntity<?> listarCliente(@PathVariable Long id) {
        return ResponseEntity.ok(service.cliente(id));
    }

    // Accesos remotos para venta por manualidad
    @PostMapping("/manualidad")
    public ResponseEntity<?> crearVentaManualidad(@RequestBody ManualidadVentaDTO dto) {
        Optional<Venta> vo;
        try {
            vo = service.registrarVentaManualidad(dto);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap(
                            "mensaje",
                            "La manualidad no existe o hubo un error de comunicación: " + e.getMessage()));
        }

        if (vo.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(vo.get());
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Collections.singletonMap("mensaje", "No se pudo crear la compra"));
    }
}
