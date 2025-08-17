package org.bazarpolo.springcloud.msvc.compras.repositories;

import org.bazarpolo.springcloud.msvc.compras.models.entity.Compra;
import org.springframework.data.repository.CrudRepository;

public interface CompraRepository extends CrudRepository<Compra, Long> {
}
