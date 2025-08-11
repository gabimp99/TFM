package es.upm.tfm.repository;

import es.upm.tfm.models.model.StudentsEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface StudentsRepository extends CrudRepository<StudentsEntity, Long> {

    Page<StudentsEntity> findAll(Pageable page);

    Optional<StudentsEntity> findById (Long id);
}
