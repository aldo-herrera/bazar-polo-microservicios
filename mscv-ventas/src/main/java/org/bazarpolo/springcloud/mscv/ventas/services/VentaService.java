package org.bazarpolo.springcloud.mscv.ventas.services;

import org.bazarpolo.springcloud.mscv.ventas.models.dtos.ManualidadVentaDTO;
import org.bazarpolo.springcloud.mscv.ventas.models.entity.Venta;

import java.util.List;
import java.util.Optional;

public interface VentaService {
    List<Venta> listar();
    Optional<Venta> porId(Long id);
    Venta guardar(Venta comprobante);
    void eliminar(Long id);
    Venta ventaProducto(Venta venta);
    Optional<Venta> empleado(Long id);
    Optional<Venta> cliente(Long id);

    Optional<Venta> registrarVentaManualidad(ManualidadVentaDTO dto);

}
