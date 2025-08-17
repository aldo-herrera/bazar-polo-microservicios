package org.bazarpolo.springcloud.msvc_clientes.repositories;

import org.bazarpolo.springcloud.msvc_clientes.models.Entity.Cliente;
import org.springframework.data.repository.CrudRepository;

public interface ClienteRepository extends CrudRepository<Cliente, Long> {
}
