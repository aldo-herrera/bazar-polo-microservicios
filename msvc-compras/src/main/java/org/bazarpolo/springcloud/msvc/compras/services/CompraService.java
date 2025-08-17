package org.bazarpolo.springcloud.msvc.compras.services;

import org.bazarpolo.springcloud.msvc.compras.models.CompraDTO;
import org.bazarpolo.springcloud.msvc.compras.models.entity.Compra;

import java.util.List;
import java.util.Optional;

public interface CompraService {
    List<Compra> listar();
    Optional<Compra> porId(Long id);
    void eliminar(Long id);

    Optional<Compra> proveedor(Long id);
    Optional<Compra> crearCompra(CompraDTO dto);
    Optional<Compra> actualizarCompra(CompraDTO dto, Long id);
}
