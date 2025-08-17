package org.bazarpolo.springcloud.msvc_clientes.services;

import feign.FeignException;
import org.bazarpolo.springcloud.msvc_clientes.client.VentaClientRest;
import org.bazarpolo.springcloud.msvc_clientes.models.Entity.Cliente;
import org.bazarpolo.springcloud.msvc_clientes.models.Venta;
import org.bazarpolo.springcloud.msvc_clientes.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.beans.Transient;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository repository;

    @Autowired
    private VentaClientRest ventaClientRest;

    @Override
    public List<Cliente> listar() {
        return (List<Cliente>) repository.findAll();
    }

    @Override
    public Optional<Cliente> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        return repository.save(cliente);
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    @Override
    @Transient
    public Optional<Cliente> listarVentas(Long id) {
        Optional<Cliente> cliente = repository.findById(id);
        if (cliente.isPresent()) {
            try {
                List<Venta> ventas = ventaClientRest.listar();
                List<Venta> filtradas = new ArrayList<>();

                for (Venta venta : ventas) {
                    if (venta.getIdCliente().equals(cliente.get().getId())) {
                        filtradas.add(venta);
                    }
                }
                cliente.get().setVentas(filtradas);
                return cliente;
            } catch (FeignException e) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Error al obtener ventas: " + e.getMessage());
            }
        }
        return Optional.empty();
    }
}
