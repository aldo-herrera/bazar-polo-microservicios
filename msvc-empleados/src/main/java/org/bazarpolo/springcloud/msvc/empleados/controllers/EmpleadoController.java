package org.bazarpolo.springcloud.msvc.empleados.controllers;

import org.bazarpolo.springcloud.msvc.empleados.models.Comprobante;
import org.bazarpolo.springcloud.msvc.empleados.models.entity.Empleado;
import org.bazarpolo.springcloud.msvc.empleados.models.entity.NombreCompleto;
import org.bazarpolo.springcloud.msvc.empleados.repositories.EmpleadoRepository;
import org.bazarpolo.springcloud.msvc.empleados.services.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/empleado")
public class EmpleadoController {
    @Autowired
    EmpleadoService service;
    @GetMapping
    public ResponseEntity<List<Empleado>> listar(){
        return ResponseEntity.ok(service.listar());
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable Long id){
        Optional<Empleado> empleado = service.porId(id);
        if(empleado.isPresent()) return ResponseEntity.ok(empleado.get());
        else return ResponseEntity.notFound().build();
    }
    @GetMapping("/comprobantes/{id}")
    public Optional<Empleado> listarComprobante(@PathVariable Long id){
        return service.listarComprobante(id);
    }
    @PostMapping
    public ResponseEntity<?> crear (@RequestBody Empleado empleado){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(empleado));
    }
    @GetMapping("/ventas/{id}")
    public Optional<Empleado> listarVentas(@PathVariable Long id){
        return service.listarVentas(id);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Empleado empleado){
        Optional<Empleado> Oempleado = service.porId(id);
        if(Oempleado.isPresent()){
            Empleado empleadoAct = Oempleado.get();
            empleadoAct.setNombreCompleto(empleado.getNombreCompleto());
            empleadoAct.setTelefono(empleado.getTelefono());
            empleadoAct.setRol(empleado.getRol());
            empleadoAct.setPassword(empleado.getPassword());
            empleadoAct.setDni(empleado.getDni());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(empleadoAct));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id){
        Optional<Empleado> empleado = service.porId(id);
        if(empleado.isPresent()) {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
