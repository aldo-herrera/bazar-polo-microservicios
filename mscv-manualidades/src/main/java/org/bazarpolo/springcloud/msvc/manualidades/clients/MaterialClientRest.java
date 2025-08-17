package org.bazarpolo.springcloud.msvc.manualidades.clients;

import org.bazarpolo.springcloud.msvc.manualidades.models.Material;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "msvc-materiales", url = "localhost:8021/api/materiales")
public interface MaterialClientRest {

    @GetMapping("{id}")
    Material detalle(@PathVariable Long id);

    @PostMapping
    Material crear(@RequestBody Material material);
}
