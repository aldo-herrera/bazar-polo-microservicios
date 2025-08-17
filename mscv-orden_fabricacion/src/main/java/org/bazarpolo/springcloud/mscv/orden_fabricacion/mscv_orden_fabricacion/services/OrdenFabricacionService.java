package org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.services;

import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Empleado;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Entity.OrdenFabricacion;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Manualidad;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

public interface OrdenFabricacionService {
    List<OrdenFabricacion> listar();
    Optional<OrdenFabricacion> getById(Long id);
    OrdenFabricacion guardar(OrdenFabricacion ordenFabricacion);
    void eliminar(Long id);

    //Metodos remotos
    Optional<Empleado> asignarEmpleado(Empleado empleado, Long ordenId);
    Optional<Manualidad> asignarManualidad(Manualidad manualidad, Long ordenId);
    Optional<Manualidad> eliminarManualidad(Long ordenId, Long detalleId, Long manualidadId);
    Optional<Manualidad> crearManualidad(Manualidad manualidad, Long ordenId);
}
