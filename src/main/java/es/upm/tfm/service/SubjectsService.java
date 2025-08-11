package es.upm.tfm.service;

import es.upm.tfm.exceptions.SubjectNotFoundException;
import es.upm.tfm.models.dto.SubjectsDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface SubjectsService {

    Page<SubjectsDTO> getAllSubjects(Long teacherId, Pageable page);

    Optional<SubjectsDTO> getSubjectById(Long id);

    SubjectsDTO createSubject(SubjectsDTO subjectsDTO);

    void deleteSubjectById(Long id);

    SubjectsDTO updateSubjectDetails(SubjectsDTO subjectsDTO) throws SubjectNotFoundException;
}
