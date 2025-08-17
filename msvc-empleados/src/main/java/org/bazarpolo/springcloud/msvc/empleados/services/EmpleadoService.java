package org.bazarpolo.springcloud.msvc.empleados.services;

import org.bazarpolo.springcloud.msvc.empleados.models.Comprobante;
import org.bazarpolo.springcloud.msvc.empleados.models.entity.Empleado;
import org.bazarpolo.springcloud.msvc.empleados.repositories.EmpleadoRepository;

import java.util.List;
import java.util.Optional;

public interface EmpleadoService  {
    List<Empleado> listar();
    Optional<Empleado> porId(Long id);
    Empleado guardar(Empleado empleado);
    void eliminar(Long id);
    Optional<Empleado> listarComprobante(Long id);
    Optional<Empleado> listarVentas(Long id);
}
