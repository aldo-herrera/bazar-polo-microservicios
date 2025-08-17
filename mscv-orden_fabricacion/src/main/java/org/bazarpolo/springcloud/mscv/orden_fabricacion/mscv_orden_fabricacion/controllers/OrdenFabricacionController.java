package org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.controllers;

import feign.FeignException;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Empleado;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Entity.OrdenFabricacion;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Manualidad;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.services.OrdenFabricacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/fabricacion")
public class OrdenFabricacionController {
    @Autowired
    private OrdenFabricacionService ordenService;

    @GetMapping
    public ResponseEntity<List<OrdenFabricacion>> listar(){
        return ResponseEntity.ok(ordenService.listar());
    }

    @GetMapping("/{ordenId}")
    public ResponseEntity<?> detalle(@PathVariable Long ordenId){
        Optional<OrdenFabricacion> orden = ordenService.getById(ordenId);
        if(orden.isPresent())
            return ResponseEntity.ok(ordenService.getById(ordenId));
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> guardar (@RequestBody OrdenFabricacion orden){
        OrdenFabricacion orden1 = ordenService.guardar(orden);
        return ResponseEntity.status(HttpStatus.CREATED).body(orden);
    }

    @PutMapping("/{ordenid}")
    public ResponseEntity<?> editar (@RequestBody OrdenFabricacion orden, @PathVariable Long ordenid){
        Optional<OrdenFabricacion> orden2 = ordenService.getById(ordenid);
        if(orden2.isPresent()){
            OrdenFabricacion orden3 = orden2.get();
            orden3.setFechaEntrega(orden.getFechaEntrega());
            orden3.setFechaOrden(orden.getFechaOrden());
            orden3.getListaDetalles().clear();
            orden3.setIdEmpleado(orden.getIdEmpleado());
            orden3.getListaDetalles().addAll(orden.getListaDetalles());
            return ResponseEntity.status(HttpStatus.CREATED).body(ordenService.guardar(orden3));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{ordenId}")
    public ResponseEntity<?> elimnar (@PathVariable Long ordenId){
        Optional<OrdenFabricacion> orden2 = ordenService.getById(ordenId);
        if(orden2.isPresent()){
            ordenService.eliminar(ordenId);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    //Accesos remotos
    @PostMapping("/crear-manualidad/{ordenId}")
    public ResponseEntity<?> crearManualidad(@RequestBody Manualidad manualidad, @PathVariable Long ordenId) {
        Optional<Manualidad> manualidadOptional;
        try {
            manualidadOptional = ordenService.crearManualidad(manualidad, ordenId);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap(
                            "mensaje",
                            "No se pudo crear la manualidad o hubo un error en la comunicación: " + e.getMessage()
                    ));
        }

        if (manualidadOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(manualidadOptional.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PutMapping("/asignar-manualidad/{ordenId}")
    public ResponseEntity<?> asignarManualidad(@RequestBody Manualidad manualidad, @PathVariable Long ordenId) {
        Optional<Manualidad> manualidadOptional;
        try {
            manualidadOptional = ordenService.asignarManualidad(manualidad, ordenId);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap(
                            "mensaje",
                            "No existe la manualidad o hubo un error en la comunicación: " + e.getMessage()
                    ));
        }
        if (manualidadOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(manualidadOptional.get());
        }
        return ResponseEntity.notFound().build();
    }


    @DeleteMapping("/eliminar-manualidad/{ordenId}/{detalleId}/{manualidadId}")
    public ResponseEntity<?> eliminarManualidad(@PathVariable Long ordenId, @PathVariable Long detalleId, @PathVariable Long manualidadId) {
        try {
            Optional<Manualidad> manualidadOptional = ordenService.eliminarManualidad(ordenId, detalleId, manualidadId);
            if (manualidadOptional.isPresent()) {
                return ResponseEntity.ok(Collections.singletonMap(
                        "mensaje", "Manualidad desasociada correctamente del detalle."
                ));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Collections.singletonMap(
                                "mensaje", "No se encontró la orden, el detalle o la manualidad especificada."
                        ));
            }
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body(Collections.singletonMap(
                            "mensaje", "Error al comunicarse con microservicio manualidades: " + e.getMessage()
                    ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Collections.singletonMap(
                            "mensaje", e.getMessage()
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.singletonMap(
                            "mensaje", "Error inesperado: " + e.getMessage()
                    ));
        }
    }

    @PutMapping("/asignar-empleado/{ordenId}")
    public ResponseEntity<?> asignarEmpleado(@RequestBody Empleado empleado, @PathVariable Long ordenId) {
        Optional<Empleado> ordenFabricacion1;
        try {
            ordenFabricacion1 = ordenService.asignarEmpleado(empleado, ordenId);
        } catch (FeignException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap(
                            "mensaje",
                            "No existe el empleado o hubo un error en la comunicación: " + e.getMessage()
                    ));
        }
        if (ordenFabricacion1.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(ordenFabricacion1.get());
        }
        return ResponseEntity.notFound().build();
    }


    


}
