package org.bazarpolo.springcloud.msvc_clientes.services;

import org.bazarpolo.springcloud.msvc_clientes.models.Entity.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteService {
    List<Cliente> listar();

    Optional<Cliente> getById(Long id);

    Cliente guardar(Cliente cliente);

    void eliminar(Long id);

    //Metodos remotos
    Optional<Cliente> listarVentas(Long id);
}
