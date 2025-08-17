package org.bazarpolo.springcloud.msvc.proveedores.repositories;

import org.bazarpolo.springcloud.msvc.proveedores.models.entity.Proveedor;
import org.springframework.data.repository.CrudRepository;

public interface ProveedorRepository extends CrudRepository<Proveedor, Long> {
}
