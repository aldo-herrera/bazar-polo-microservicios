package org.bazarpolo.springcloud.msvc.materiales.services;

import org.bazarpolo.springcloud.msvc.materiales.models.entity.Material;

import java.util.List;
import java.util.Optional;

public interface MaterialService {
    List<Material> listar();
    Optional<Material> porId(Long id);
    Material guardar(Material material);
    void eliminar(Long id);
}
