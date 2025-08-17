package org.bazarpolo.springcloud.msvc.manualidades.services;

import org.bazarpolo.springcloud.msvc.manualidades.models.MaterialItemDTO;
import org.bazarpolo.springcloud.msvc.manualidades.models.Material;
import org.bazarpolo.springcloud.msvc.manualidades.models.entity.Manualidad;

import java.util.List;
import java.util.Optional;

public interface ManualidadService {
    List<Manualidad> listar();

    Optional<Manualidad> porId(Long id);

    Manualidad guardar(Manualidad manualidad);

    void eliminar(Long id);

    Optional<Material> asignarMaterial(MaterialItemDTO materialDTO, Long manualidadId);

    Optional<Material> eliminarMaterial(Long materialId, Long manualidadId);

    Optional<Material> crearMaterial(MaterialItemDTO materialDTO, Long manualidadId);

    List<Manualidad> listarMaterialesPorManualidad();
}
