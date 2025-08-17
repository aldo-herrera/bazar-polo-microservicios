package org.bazarpolo.springcloud.msvc.productos.service;

import org.bazarpolo.springcloud.msvc.productos.entity.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listar();
    Optional<Producto> porId(Long id);
    Producto guardar(Producto producto);
    void eliminar(Long id);

    Optional<Producto> actualizarStock(Long id, int cantidad);
}
