package org.bazarpolo.springcloud.mscv.ventas.client;

import org.bazarpolo.springcloud.mscv.ventas.models.Comprobante;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "msvc-comprobantes",url ="localhost:9015/api/comprobante")
public interface ComprobanteClientRest {
    @PostMapping
    Comprobante crear(@RequestBody Comprobante comprobante);
}
