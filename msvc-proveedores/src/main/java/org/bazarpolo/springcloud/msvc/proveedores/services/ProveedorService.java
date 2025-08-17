package org.bazarpolo.springcloud.msvc.proveedores.services;

import org.bazarpolo.springcloud.msvc.proveedores.models.entity.Proveedor;

import java.util.List;
import java.util.Optional;

public interface ProveedorService {
    List<Proveedor> listar();
    Optional<Proveedor> porId(Long id);
    Proveedor guardar(Proveedor proveedor);
    void eliminar(Long id);

    Optional<Proveedor> listarCompras(Long id);
}
