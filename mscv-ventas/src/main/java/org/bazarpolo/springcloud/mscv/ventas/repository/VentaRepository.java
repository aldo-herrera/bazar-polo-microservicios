package org.bazarpolo.springcloud.mscv.ventas.repository;

import org.bazarpolo.springcloud.mscv.ventas.models.entity.Venta;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface VentaRepository extends CrudRepository<Venta,Long> {
}
