package org.bazarpolo.springcloud.msvc.materiales.repositories;

import org.bazarpolo.springcloud.msvc.materiales.models.entity.Material;
import org.springframework.data.repository.CrudRepository;

public interface MaterialRepository extends CrudRepository<Material, Long> {
}
