package org.bazarpolo.spingcloud.msvc.comprobantes.service;

import jakarta.persistence.Transient;
import org.bazarpolo.spingcloud.msvc.comprobantes.models.entity.Comprobante;

import java.util.List;
import java.util.Optional;

public interface ComprobanteService {
    List<Comprobante> listar();
    Optional<Comprobante> porid(Long id);
    Comprobante guardar(Comprobante comprobante);
    void eliminar(Long id);


    Optional<Optional<Comprobante>> comprobanteEmpleado(Long id);
    Optional<Optional<Comprobante>> comprobanteVenta(Long id);
}
