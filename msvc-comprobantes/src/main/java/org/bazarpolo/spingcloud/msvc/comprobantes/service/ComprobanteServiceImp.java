package org.bazarpolo.spingcloud.msvc.comprobantes.service;

import feign.FeignException;
import jakarta.persistence.Transient;
import org.bazarpolo.spingcloud.msvc.comprobantes.client.EmpleadoClientRest;
import org.bazarpolo.spingcloud.msvc.comprobantes.client.VentaClientRest;
import org.bazarpolo.spingcloud.msvc.comprobantes.models.Empleado;
import org.bazarpolo.spingcloud.msvc.comprobantes.models.Venta;
import org.bazarpolo.spingcloud.msvc.comprobantes.models.entity.Comprobante;
import org.bazarpolo.spingcloud.msvc.comprobantes.repository.ComprobanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ComprobanteServiceImp implements ComprobanteService{
    @Autowired
    private ComprobanteRepository repository;
    @Autowired
    private EmpleadoClientRest clientRest;
    @Autowired
    private VentaClientRest ventaclient;
    @Override
    public List<Comprobante> listar() {
        return (List<Comprobante>) repository.findAll();
    }

    @Override
    public Optional<Comprobante> porid(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transient
    public Comprobante guardar(Comprobante comprobante) {
        try {
            clientRest.detalle(comprobante.getIdEmpleado());
        } catch (FeignException.NotFound fe) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Empleado no existe");
        }

        try {
            ventaclient.detalle(comprobante.getIdVenta());
        } catch (FeignException.NotFound fe) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Venta no existe");
        }

        return repository.save(comprobante);

    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);

    }
    @Transient
    @Override
    public Optional<Optional<Comprobante>> comprobanteEmpleado(Long id){
        Optional<Comprobante> comprobante = repository.findById(id);
        if(comprobante.isPresent()){
            try {
                Empleado empleado = clientRest.detalle(comprobante.get().getIdEmpleado());
                comprobante.get().setEmpleado(empleado);
            }catch (FeignException e){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se encontro empleado");
            }
        }
        return Optional.of(comprobante);
    }
    @Transient
    @Override
    public Optional<Optional<Comprobante>> comprobanteVenta(Long id){
        Optional<Comprobante> comprobante = repository.findById(id);
        if(comprobante.isPresent()){
            try {
                Venta venta = ventaclient.detalle(comprobante.get().getIdVenta());
                comprobante.get().setVenta(venta);
            }catch (FeignException e){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se encontro venta");
            }
        }
        return Optional.of(comprobante);
    }
}
