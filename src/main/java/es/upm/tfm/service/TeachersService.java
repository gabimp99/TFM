package es.upm.tfm.service;

import es.upm.tfm.exceptions.TeacherNotFoundException;
import es.upm.tfm.models.dto.TeachersDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface TeachersService {

    Page<TeachersDTO> getAllTeachers(Pageable page);

    Optional<TeachersDTO> getTeacherById(Long id);

    TeachersDTO createTeacher(TeachersDTO teachersDTO);

    void deleteTeacherById(Long id);

    TeachersDTO updateTeacherDetails(TeachersDTO teachersDTO) throws TeacherNotFoundException;
}
