package org.bazarpolo.springcloud.msvc.materiales.services;

import org.bazarpolo.springcloud.msvc.materiales.models.entity.Material;
import org.bazarpolo.springcloud.msvc.materiales.repositories.MaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MaterialServiceImpl implements MaterialService {
    @Autowired
    private MaterialRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<Material> listar() {
        return (List<Material>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Material> porId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Material guardar(Material material) {
        return repository.save(material);
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
