package org.bazarpolo.springcloud.mscv.ventas.client;

import org.bazarpolo.springcloud.mscv.ventas.models.Manualidad;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "msvc-manualidades", url = "localhost:8022/api/manualidades")
public interface ManualidadClientRest {

    @GetMapping("/{id}")
    Manualidad detalle(@PathVariable Long id);
}
