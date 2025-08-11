package es.upm.tfm.repository;

import es.upm.tfm.models.model.MarksEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MarksRepository extends CrudRepository<MarksEntity, Long> {

    Page<MarksEntity> findAll(Pageable page);

    Optional<MarksEntity> findById (Long id);

    @Query("SELECT m FROM MarksEntity m WHERE m.subjectId.id =: subjectId")
    Page<MarksEntity> findBySubjectId(Long subjectId, Pageable page);

    @Query("SELECT m FROM MarksEntity m WHERE m.studentId.id =: studentId")
    Page<MarksEntity> findByStudentId(Long studentId, Pageable page);

    @Query("SELECT m FROM MarksEntity m WHERE m.subjectId.id =: subjectId AND m.studentId.id =: studentId")
    Page<MarksEntity> findBySubjectIdAndStudentId(Long subjectId, Long studentId, Pageable page);
}
