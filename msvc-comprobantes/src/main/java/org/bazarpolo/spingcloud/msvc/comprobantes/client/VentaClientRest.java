package org.bazarpolo.spingcloud.msvc.comprobantes.client;

import org.bazarpolo.spingcloud.msvc.comprobantes.models.Venta;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "msvc-ventas", url = "localhost:9050/api/venta")
public interface VentaClientRest {
    @GetMapping("/{id}")
    Venta detalle(@PathVariable Long id);
}
