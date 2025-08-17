package org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.client;

import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Empleado;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Manualidad;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "msvc-empleados", url = "localhost:8090/api/empleado")
public interface EmpleadoClientRest {
    @GetMapping("/{id}")
    Empleado detalle(@PathVariable Long id);
}
