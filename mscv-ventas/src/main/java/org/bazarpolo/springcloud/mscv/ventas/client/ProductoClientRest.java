package org.bazarpolo.springcloud.mscv.ventas.client;


import org.bazarpolo.springcloud.mscv.ventas.models.Producto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "msvc-productos", url = "localhost:8050/api/Producto")
public interface ProductoClientRest {
    @GetMapping("/{id}")
    Producto detalle(@PathVariable Long id);
    @PutMapping("/{id}")
    void editar(@RequestBody Producto producto,@PathVariable Long id);

}
