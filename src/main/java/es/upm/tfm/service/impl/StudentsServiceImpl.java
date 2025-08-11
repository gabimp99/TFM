package es.upm.tfm.service.impl;

import es.upm.tfm.exceptions.StudentNotFoundException;
import es.upm.tfm.models.dto.StudentsDTO;
import es.upm.tfm.models.mapper.StudentsMapper;
import es.upm.tfm.models.model.StudentsEntity;
import es.upm.tfm.repository.StudentsRepository;
import es.upm.tfm.service.StudentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentsServiceImpl implements StudentsService {

    private final StudentsRepository studentsRepository;

    private final StudentsMapper studentsMapper;

    @Autowired
    public StudentsServiceImpl(StudentsRepository studentsRepository, StudentsMapper studentsMapper) {
        this.studentsRepository = studentsRepository;
        this.studentsMapper = studentsMapper;
    }

    @Override
    public Page<StudentsDTO> getAllStudents(Pageable page){

        var studentEntities = studentsRepository.findAll(page);
        return studentEntities.map(studentsMapper::convertToDto);
    }

    @Override
    public Optional<StudentsDTO> getStudentById(Long id){

        Optional<StudentsEntity> studentsEntity = studentsRepository.findById(id);
        return studentsEntity.map(studentsMapper::convertToDto);
    }

    @Override
    public StudentsDTO createStudent(StudentsDTO studentsDTO){

        StudentsEntity studentRequest = studentsMapper.convertToEntity(studentsDTO);
        return studentsMapper.convertToDto(studentsRepository.save(studentRequest));
    }

    @Override
    public void deleteStudentById(Long id){

        studentsRepository.deleteById(id);
    }

    @Override
    public StudentsDTO updateStudentDetails(StudentsDTO StudentsDTO) throws StudentNotFoundException{

        StudentsEntity studentsEntity = studentsMapper.convertToEntity(StudentsDTO);
        var optionalStudentEntity = studentsRepository.findById(StudentsDTO.getId());
        StudentsEntity studentEntityToUpdate = optionalStudentEntity.
                orElseThrow(() -> new StudentNotFoundException("Student not found"));
        studentsEntity.setId(studentEntityToUpdate.getId());
        return studentsMapper.convertToDto(studentsRepository.save(studentsEntity));
    }
}