package org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.services;

import com.fasterxml.jackson.databind.exc.InvalidNullException;
import feign.FeignException;
import jakarta.transaction.Transactional;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.client.EmpleadoClientRest;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.client.ManualidadClientRest;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Empleado;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Entity.DetalleOrdenFabricacion;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Entity.EstadoOrden;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Entity.OrdenFabricacion;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Manualidad;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.repositories.OrdenFabricacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrdenFabricacionServiceImpl implements OrdenFabricacionService{
    @Autowired
    private OrdenFabricacionRepository repository;

    @Autowired
    private EmpleadoClientRest empleadoClient;

    @Autowired
    private ManualidadClientRest manualidadClient;

    @Override
    public List<OrdenFabricacion> listar() {
        List<OrdenFabricacion> ordenes = (List<OrdenFabricacion>) repository.findAll();
        for (OrdenFabricacion orden : ordenes) {
            cargarManualidades(orden);
        }
        return ordenes;
    }

    @Override
    public Optional<OrdenFabricacion> getById(Long id) {
        Optional<OrdenFabricacion> ordenOpt = repository.findById(id);
        if(ordenOpt.isPresent())
            cargarManualidades(ordenOpt.get());
        return ordenOpt;
    }

    private void cargarManualidades(OrdenFabricacion orden) {
        List<Manualidad> manualidades = new ArrayList<>();
        for (DetalleOrdenFabricacion detalle : orden.getListaDetalles()) {
            if (detalle.getIdManualidad() != null) {
                try {
                    Manualidad manualidad = manualidadClient.detalle(detalle.getIdManualidad());
                    manualidades.add(manualidad);
                } catch (FeignException.NotFound e) {
                    System.out.println("Manualidad con id " + detalle.getIdManualidad() + " no encontrada. Se omite.");
                }
            }
        }
        orden.setManualidades(manualidades);
    }

    @Override
    public OrdenFabricacion guardar(OrdenFabricacion ordenFabricacion) {
        if (ordenFabricacion.getIdEmpleado() != null) {
            try {
                empleadoClient.detalle(ordenFabricacion.getIdEmpleado());
            } catch (FeignException.NotFound e) {
                throw new IllegalArgumentException("Empleado con ID " + ordenFabricacion.getIdEmpleado() + " no existe.");
            }
        }
        if (ordenFabricacion.getId() == null) {
            ordenFabricacion.setEstado(EstadoOrden.PENDIENTE);
            return repository.save(ordenFabricacion);
        }
        Optional<OrdenFabricacion> ordenOpt = repository.findById(ordenFabricacion.getId());
        if (ordenOpt.isPresent()) {
            OrdenFabricacion existente = ordenOpt.get();
            EstadoOrden nuevoEstado = ordenFabricacion.getEstado();
            if (!existente.cambiarEstado(nuevoEstado)) {
                throw new IllegalArgumentException("Transición de estado no permitida desde " + existente.getEstado() + " a " + nuevoEstado);
            }
            if (nuevoEstado == EstadoOrden.CANCELADA) {
                repository.deleteById(existente.getId());
                return null;
            }
            existente.setFechaEntrega(ordenFabricacion.getFechaEntrega());
            existente.setFechaOrden(ordenFabricacion.getFechaOrden());
            existente.setListaDetalles(ordenFabricacion.getListaDetalles());
            existente.setIdEmpleado(ordenFabricacion.getIdEmpleado());
            existente.setEstado(nuevoEstado);

            return repository.save(existente);
        }
        ordenFabricacion.setEstado(EstadoOrden.PENDIENTE);
        OrdenFabricacion ordenGuardada = repository.save(ordenFabricacion);
        cargarManualidades(ordenGuardada);
        return ordenGuardada;
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    //Metodos remotos

    @Override
    @Transactional
    public Optional<Empleado> asignarEmpleado(Empleado empleado, Long ordenId) {
        Optional<OrdenFabricacion> orden1 = repository.findById(ordenId);
        if (orden1.isPresent()) {
            Empleado empleado2 = empleadoClient.detalle(empleado.getIdEmpleado());
            OrdenFabricacion orden = orden1.get();
            if (empleado2 == null || !empleado2.getRol().equalsIgnoreCase("Encargado de fabricacion"))
                throw new RuntimeException("Empleado no encontrado");
            orden.setIdEmpleado(empleado.getIdEmpleado());
            repository.save(orden);
            return Optional.of(empleado2);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<Manualidad> asignarManualidad(Manualidad manualidad, Long ordenId) {
        Optional<OrdenFabricacion> ordenOpt = repository.findById(ordenId);
        if (ordenOpt.isPresent()) {
            OrdenFabricacion orden = ordenOpt.get();
            try {
                Manualidad manualidadMscv = manualidadClient.detalle(manualidad.getId());
                DetalleOrdenFabricacion detalle = new DetalleOrdenFabricacion();
                detalle.setIdManualidad(manualidadMscv.getId());
                orden.putDetalleOrden(detalle);

                repository.save(orden);

                if (orden.getManualidades() == null) {
                    orden.setManualidades(new ArrayList<>());
                }
                orden.getManualidades().add(manualidadMscv);
                return Optional.of(manualidadMscv);
            } catch (FeignException.NotFound e) {
                throw new IllegalArgumentException("La manualidad con id " + manualidad.getId() + " no existe.");
            }
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<Manualidad> eliminarManualidad(Long ordenId, Long detalleId, Long manualidadId) {
        Optional<OrdenFabricacion> ordenOpt = repository.findById(ordenId);
        if (ordenOpt.isPresent()) {
            OrdenFabricacion orden = ordenOpt.get();

            DetalleOrdenFabricacion detalle = null;
            for (DetalleOrdenFabricacion d : orden.getListaDetalles()) {
                if (d.getId().equals(detalleId)) {
                    detalle = d;
                    break;
                }
            }
            if (detalle == null)
                throw new IllegalArgumentException("Detalle no encontrado");
            if (detalle.getIdManualidad() == null || !detalle.getIdManualidad().equals(manualidadId))
                throw new IllegalArgumentException("La manualidad no coincide con el detalle.");
            Manualidad manualidadMscv = manualidadClient.detalle(manualidadId);
            detalle.setIdManualidad(null);
            detalle.setCantidad(0);
            repository.save(orden);
            return Optional.of(manualidadMscv);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<Manualidad> crearManualidad(Manualidad manualidad, Long ordenId) {
        Optional<OrdenFabricacion> ordenOpt = repository.findById(ordenId);
        if (ordenOpt.isPresent()) {
            OrdenFabricacion orden = ordenOpt.get();
            try {
                Manualidad nuevaManualidad = manualidadClient.crear(manualidad);
                DetalleOrdenFabricacion detalle = new DetalleOrdenFabricacion();
                detalle.setIdManualidad(nuevaManualidad.getId());

                orden.addDetalleOrden(detalle);

                if (orden.getManualidades() == null) {
                    orden.setManualidades(new ArrayList<>());
                }
                orden.getManualidades().add(nuevaManualidad);

                repository.save(orden);
                return Optional.of(nuevaManualidad);
            } catch (FeignException e) {
                throw new IllegalStateException("Error al crear manualidad en microservicio remoto: " + e.getMessage());
            }
        }
        return Optional.empty();
    }

}
