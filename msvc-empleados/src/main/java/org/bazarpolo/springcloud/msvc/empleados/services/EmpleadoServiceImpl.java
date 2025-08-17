package org.bazarpolo.springcloud.msvc.empleados.services;

import feign.FeignException;
import jakarta.persistence.Transient;
import org.bazarpolo.springcloud.msvc.empleados.client.ComprobanteClientRest;
import org.bazarpolo.springcloud.msvc.empleados.client.VentaClientRest;
import org.bazarpolo.springcloud.msvc.empleados.models.Comprobante;
import org.bazarpolo.springcloud.msvc.empleados.models.Venta;
import org.bazarpolo.springcloud.msvc.empleados.models.entity.Empleado;
import org.bazarpolo.springcloud.msvc.empleados.repositories.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    @Autowired
    private EmpleadoRepository repository;
    @Autowired
    private ComprobanteClientRest clientRest;
    @Autowired
    private VentaClientRest clientVenta;
    @Override
    public List<Empleado> listar() {
        return (List<Empleado>) repository.findAll();
    }

    @Override
    public Optional<Empleado> porId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Empleado guardar(Empleado empleado) {
        return repository.save(empleado);
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    @Override
    @Transient
    public Optional<Empleado> listarComprobante(Long id) {
        Optional<Empleado> empleado = repository.findById(id);
            try {
                List<Comprobante> comprobantes = clientRest.listar();
                List<Comprobante> filtrados = new ArrayList<>();
                if (empleado.isPresent()) {
                    for (Comprobante comprobante : comprobantes) {
                        if (comprobante.getIdEmpleado().equals(empleado.get().getIdEmpleado())) {
                            filtrados.add(comprobante);
                        }
                    }
                    empleado.get().setComprobantes(filtrados);
                    return empleado;
                }
            }catch (FeignException e){
                throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No se encontro la lista "  + e.getMessage());
            }
         return Optional.empty();
    }

    @Override
    @Transient
    public Optional<Empleado> listarVentas(Long id) {
        Optional<Empleado> empleado = repository.findById(id);
        if(empleado.isPresent()){
            try {
                List<Venta> ventas = clientVenta.listar();
                List<Venta> flitro = new ArrayList<>();
                for(Venta venta: ventas){
                    if(empleado.get().getIdEmpleado().equals(venta.getIdEmpleado())){
                        flitro.add(venta);
                    }
                }
                empleado.get().setVentas(flitro);
                return empleado;
            }catch (FeignException e){
                throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No hay ventas");
            }
        }
        return Optional.empty();
    }

}
