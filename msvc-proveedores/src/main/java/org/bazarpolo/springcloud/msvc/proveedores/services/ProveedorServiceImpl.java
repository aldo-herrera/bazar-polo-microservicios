package org.bazarpolo.springcloud.msvc.proveedores.services;

import feign.FeignException;
import org.bazarpolo.springcloud.msvc.proveedores.client.CompraClientRest;
import org.bazarpolo.springcloud.msvc.proveedores.models.Compra;
import org.bazarpolo.springcloud.msvc.proveedores.models.entity.Proveedor;
import org.bazarpolo.springcloud.msvc.proveedores.repositories.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    @Autowired
    private ProveedorRepository repository;

    @Autowired
    private CompraClientRest clientCompra;

    @Override
    @Transactional(readOnly = true)
    public List<Proveedor> listar() {
        return (List<Proveedor>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Proveedor> porId(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Proveedor guardar(Proveedor proveedor) {
        return repository.save(proveedor);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<Proveedor> listarCompras(Long id) {
        Optional<Proveedor> proveedor = repository.findById(id);
        if(proveedor.isPresent()){
            try {
                List<Compra> compras = clientCompra.listar();
                List<Compra> flitro = new ArrayList<>();
                for(Compra compra: compras){
                    if(proveedor.get().getIdProveedor().equals(compra.getIdProveedor())){
                        flitro.add(compra);
                    }
                }
                proveedor.get().setCompras(flitro);
                return proveedor;
            } catch (FeignException e){
                throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No hay ventas");
            }
        }
        return Optional.empty();
    }
}
