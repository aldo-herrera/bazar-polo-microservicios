package org.bazarpolo.spingcloud.msvc.comprobantes.client;

import org.bazarpolo.spingcloud.msvc.comprobantes.models.Empleado;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(name="mscv-empleado",url = "localhost:8090/api/empleado")
public interface EmpleadoClientRest {
    @GetMapping("/{id}")
    Empleado detalle(@PathVariable Long id);
}
