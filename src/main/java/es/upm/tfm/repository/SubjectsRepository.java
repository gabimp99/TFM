package es.upm.tfm.repository;

import es.upm.tfm.models.model.SubjectsEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface SubjectsRepository extends CrudRepository<SubjectsEntity, Long> {

    Page<SubjectsEntity> findAll(Pageable page);

    Optional<SubjectsEntity> findById (Long id);

    @Query("SELECT m FROM SubjectsEntity m WHERE m.teacherId.id =: teacherId")
    Page<SubjectsEntity> findByTeacherId(Long teacherId, Pageable page);
}
