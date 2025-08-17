package org.bazarpolo.springcloud.msvc_clientes.client;

import org.bazarpolo.springcloud.msvc_clientes.models.Venta;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "msvc-ventas", url = "localhost:9050/api/ventas")
public interface VentaClientRest {
    @GetMapping
    List<Venta> listar();
}