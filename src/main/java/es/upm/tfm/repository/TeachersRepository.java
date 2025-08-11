package es.upm.tfm.repository;

import es.upm.tfm.models.model.SubjectsEntity;
import es.upm.tfm.models.model.TeachersEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface TeachersRepository extends CrudRepository<TeachersEntity, Long> {

    Page<TeachersEntity> findAll(Pageable page);

    Optional<TeachersEntity> findById (Long id);
}
