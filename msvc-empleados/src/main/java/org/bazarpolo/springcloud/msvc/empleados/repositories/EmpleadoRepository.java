package org.bazarpolo.springcloud.msvc.empleados.repositories;

import org.bazarpolo.springcloud.msvc.empleados.models.entity.Empleado;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface EmpleadoRepository extends CrudRepository<Empleado,Long> {

}
