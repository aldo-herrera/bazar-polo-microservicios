package org.bazarpolo.springcloud.msvc.productos.repositories;

import org.bazarpolo.springcloud.msvc.productos.entity.Producto;
import org.springframework.data.repository.CrudRepository;

public interface ProductoRepository extends CrudRepository<Producto, Long> {
}
