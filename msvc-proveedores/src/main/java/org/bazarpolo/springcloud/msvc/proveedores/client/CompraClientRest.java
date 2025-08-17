package org.bazarpolo.springcloud.msvc.proveedores.client;

import org.bazarpolo.springcloud.msvc.proveedores.models.Compra;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name="msvc-compras",url = "localhost:8060/api/Compra")
public interface CompraClientRest {
    @GetMapping
    List<Compra> listar();
}
