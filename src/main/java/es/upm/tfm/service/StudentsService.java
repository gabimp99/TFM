package es.upm.tfm.service;

import es.upm.tfm.exceptions.StudentNotFoundException;
import es.upm.tfm.models.dto.StudentsDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface StudentsService {

    Page<StudentsDTO> getAllStudents(Pageable page);

    Optional<StudentsDTO> getStudentById(Long id);

    StudentsDTO createStudent(StudentsDTO studentsDTO);

    void deleteStudentById(Long id);

    StudentsDTO updateStudentDetails(StudentsDTO studentsDTO) throws StudentNotFoundException;
}
