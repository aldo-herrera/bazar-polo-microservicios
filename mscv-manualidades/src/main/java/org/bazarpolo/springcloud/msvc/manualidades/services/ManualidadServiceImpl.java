package org.bazarpolo.springcloud.msvc.manualidades.services;

import org.bazarpolo.springcloud.msvc.manualidades.clients.MaterialClientRest;
import org.bazarpolo.springcloud.msvc.manualidades.models.MaterialItemDTO;
import org.bazarpolo.springcloud.msvc.manualidades.models.Material;
import org.bazarpolo.springcloud.msvc.manualidades.models.entity.Manualidad;
import org.bazarpolo.springcloud.msvc.manualidades.models.entity.MaterialItem;
import org.bazarpolo.springcloud.msvc.manualidades.repositories.ManualidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ManualidadServiceImpl implements ManualidadService {
    @Autowired
    private ManualidadRepository repository;

    @Autowired
    private MaterialClientRest clientRest;

    @Override
    @Transactional(readOnly = true)
    public List<Manualidad> listar() {
        return (List<Manualidad>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Manualidad> porId(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Manualidad guardar(Manualidad manualidad) {
        return repository.save(manualidad);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public Optional<Material> asignarMaterial(MaterialItemDTO dto, Long manualidadId) {

        if (dto.getCantidad() == null || dto.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }

        Optional<Manualidad> optionalManualidad = repository.findById(manualidadId);
        if (optionalManualidad.isPresent()) {
            Material materialMsvc = clientRest.detalle(dto.getMaterialId());

            Manualidad manualidad = optionalManualidad.get();

            // Buscar si ya existe ese material en la manualidad
            Optional<MaterialItem> existente = manualidad.getMaterialItems().stream()
                    .filter(m -> m.getMaterialId().equals(dto.getMaterialId()))
                    .findFirst();

            if (existente.isPresent()) {
                // Actualiza la cantidad existente
                MaterialItem item = existente.get();
                item.setCantidad(dto.getCantidad());
                item.calcularSubtotal(materialMsvc.getPrecio());
            } else {
                MaterialItem materialItem = new MaterialItem();
                materialItem.setMaterialId(materialMsvc.getId());
                materialItem.setCantidad(dto.getCantidad());
                materialItem.calcularSubtotal(materialMsvc.getPrecio());
                manualidad.addMaterialItem(materialItem);
            }
            manualidad.calcularMontoTotal();
            repository.save(manualidad);
            return Optional.of(materialMsvc);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<Material> eliminarMaterial(Long materialId, Long manualidadId) {
        Optional<Manualidad> manualidadOptional = repository.findById(manualidadId);
        if (manualidadOptional.isPresent()) {
            Material materialMsvc = clientRest.detalle(materialId); // solo para respuesta

            Manualidad manualidad = manualidadOptional.get();
            MaterialItem materialItem = new MaterialItem();
            materialItem.setMaterialId(materialId);

            manualidad.removeMaterialItem(materialItem);
            repository.save(manualidad);

            return Optional.of(materialMsvc);
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<Material> crearMaterial(MaterialItemDTO dto, Long manualidadId) {
        if (dto.getCantidad() == null || dto.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }
        Optional<Manualidad> optionalManualidad = repository.findById(manualidadId);
        if (optionalManualidad.isPresent()) {
            // Crear material remotamente en el microservicio materiales
            Material material = new Material();
            material.setNombre(dto.getNombre());
            material.setDescripcion(dto.getDescripcion());
            material.setCategoria(dto.getCategoria());
            material.setPrecio(dto.getPrecio());
            material.setUnidad(dto.getUnidad());
            Material materialMsvc = clientRest.crear(material);

            // Asociar material con la manualidad
            Manualidad manualidad = optionalManualidad.get();
            MaterialItem materialItem = new MaterialItem();

            materialItem.setMaterialId(materialMsvc.getId());
            materialItem.setCantidad(dto.getCantidad());
            materialItem.calcularSubtotal(materialMsvc.getPrecio());

            manualidad.addMaterialItem(materialItem);
            manualidad.calcularMontoTotal();
            repository.save(manualidad);

            return Optional.of(materialMsvc);
        }
        return Optional.empty();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Manualidad> listarMaterialesPorManualidad() {
        List<Manualidad> manualidades = (List<Manualidad>) repository.findAll();
        for (Manualidad manualidad : manualidades) {
            List<Material> materiales = new ArrayList<>();
            for (MaterialItem materialItem : manualidad.getMaterialItems()) {
                Material material = clientRest.detalle(materialItem.getMaterialId());
                materiales.add(material);
            }
            manualidad.setMateriales(materiales);
        }
        return manualidades;
    }

}
