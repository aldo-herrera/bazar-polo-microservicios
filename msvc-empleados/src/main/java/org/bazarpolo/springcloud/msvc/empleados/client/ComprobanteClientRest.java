package org.bazarpolo.springcloud.msvc.empleados.client;

import org.bazarpolo.springcloud.msvc.empleados.models.Comprobante;
import org.bazarpolo.springcloud.msvc.empleados.models.entity.Empleado;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "msvc-comprobantes",url ="localhost:9015/api/comprobante")
public interface ComprobanteClientRest {
    @GetMapping
    List<Comprobante> listar();

}
