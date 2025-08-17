package org.bazarpolo.springcloud.msvc.compras.clients;

import org.bazarpolo.springcloud.msvc.compras.models.Proveedor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "msvc-proveedores", url = "localhost:8040/api/Proveedor")
public interface ProveedorClientRest {
    @GetMapping("/{id}")
    Proveedor detalle(@PathVariable Long id);
}
