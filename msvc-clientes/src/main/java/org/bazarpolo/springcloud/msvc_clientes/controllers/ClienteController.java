package org.bazarpolo.springcloud.msvc_clientes.controllers;

import org.bazarpolo.springcloud.msvc_clientes.models.Entity.Cliente;
import org.bazarpolo.springcloud.msvc_clientes.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @GetMapping
    public ResponseEntity<List<Cliente>> listar(){
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{clienteId}")
    public ResponseEntity<?> detalle (@PathVariable Long clienteId){
        Optional<Cliente> cliente = service.getById(clienteId);
        if(cliente.isPresent())
            return ResponseEntity.ok(service.getById(clienteId));
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Cliente cliente){
        Cliente cliente1 = service.guardar(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente1);
    }

    @PutMapping("/{clienteId}")
    public ResponseEntity<?> editar(@RequestBody Cliente cliente, @PathVariable Long clienteId){
        Optional<Cliente> cliente1 = service.getById(clienteId);
        if(cliente1.isPresent()){

            Cliente cliente2 = cliente1.get();
            cliente2.setDni(cliente.getDni());
            cliente2.setDireccion(cliente.getDireccion());
            cliente2.setNombreCompleto(cliente.getNombreCompleto());
            cliente2.setTelefono(cliente.getTelefono());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(cliente));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{clienteId}")
    public ResponseEntity<?> eliminar(@PathVariable Long clienteId){
        Optional<Cliente> cliente = service.getById(clienteId);
        if(cliente.isPresent()) {
            service.eliminar(clienteId);
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/ventas/{id}")
    public ResponseEntity<?> listarVentasPorCliente(@PathVariable Long id) {
        Optional<Cliente> cliente = service.listarVentas(id);
        if (cliente.isPresent()) {
            return ResponseEntity.ok(cliente.get());
        }
        return ResponseEntity.notFound().build();
    }
}
