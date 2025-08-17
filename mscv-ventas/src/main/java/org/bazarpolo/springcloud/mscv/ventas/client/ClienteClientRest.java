package org.bazarpolo.springcloud.mscv.ventas.client;

import org.bazarpolo.springcloud.mscv.ventas.models.Cliente;
import org.bazarpolo.springcloud.mscv.ventas.models.Empleado;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="mscv-clientes",url = "localhost:9010/api/clientes")
public interface ClienteClientRest {
    @GetMapping("/{id}")
    Cliente detalle(@PathVariable Long id);
}
