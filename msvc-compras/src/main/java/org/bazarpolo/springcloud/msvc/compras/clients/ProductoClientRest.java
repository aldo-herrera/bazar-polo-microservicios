package org.bazarpolo.springcloud.msvc.compras.clients;

import org.bazarpolo.springcloud.msvc.compras.models.Producto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "msvc-productos", url = "localhost:8050/api/Producto")
public interface ProductoClientRest {
    @GetMapping("/{id}")
    Producto detalle(@PathVariable Long id);
    @PutMapping("/actualizar-stock/{id}")
    void actualizarStock(@PathVariable Long id, @RequestParam int cantidad);
}
