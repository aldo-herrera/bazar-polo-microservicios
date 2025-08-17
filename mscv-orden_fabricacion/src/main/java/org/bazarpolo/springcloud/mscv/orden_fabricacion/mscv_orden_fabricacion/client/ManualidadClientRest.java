package org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.client;

import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Manualidad;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "mscv-manualidades", url = "localhost:8022/api/manualidades")
public interface ManualidadClientRest {
    @GetMapping("/{id}")
    Manualidad detalle(@PathVariable Long id);
    @PostMapping
    Manualidad crear(@RequestBody Manualidad manualidad);

}