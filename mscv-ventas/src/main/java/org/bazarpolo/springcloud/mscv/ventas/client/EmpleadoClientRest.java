package org.bazarpolo.springcloud.mscv.ventas.client;

import org.bazarpolo.springcloud.mscv.ventas.models.Empleado;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="mscv-empleado",url = "localhost:8090/api/empleado")
public interface EmpleadoClientRest {
    @GetMapping("/{id}")
    Empleado detalle(@PathVariable Long id);
}
