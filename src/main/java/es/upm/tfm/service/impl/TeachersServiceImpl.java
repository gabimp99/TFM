package es.upm.tfm.service.impl;

import es.upm.tfm.exceptions.TeacherNotFoundException;
import es.upm.tfm.models.dto.TeachersDTO;
import es.upm.tfm.models.mapper.TeachersMapper;
import es.upm.tfm.models.model.TeachersEntity;
import es.upm.tfm.repository.TeachersRepository;
import es.upm.tfm.service.TeachersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TeachersServiceImpl implements TeachersService {

    private final TeachersRepository teachersRepository;

    private final TeachersMapper teachersMapper;

    @Autowired
    public TeachersServiceImpl(TeachersRepository teachersRepository, TeachersMapper teachersMapper) {
        this.teachersRepository = teachersRepository;
        this.teachersMapper = teachersMapper;
    }

    @Override
    public Page<TeachersDTO> getAllTeachers(Pageable page){

        var teachersEntities = teachersRepository.findAll(page);
        return teachersEntities.map(teachersMapper::convertToDto);
    }

    @Override
    public Optional<TeachersDTO> getTeacherById(Long id){

        Optional<TeachersEntity> teachersEntity = teachersRepository.findById(id);
        return teachersEntity.map(teachersMapper::convertToDto);
    }

    @Override
    public TeachersDTO createTeacher(TeachersDTO teachersDTO){

        TeachersEntity teacherRequest = teachersMapper.convertToEntity(teachersDTO);
        return teachersMapper.convertToDto(teachersRepository.save(teacherRequest));
    }

    @Override
    public void deleteTeacherById(Long id){

        teachersRepository.deleteById(id);
    }

    @Override
    public TeachersDTO updateTeacherDetails(TeachersDTO teachersDTO) throws TeacherNotFoundException {

        TeachersEntity teachersEntity = teachersMapper.convertToEntity(teachersDTO);
        var optionalTeacherEntity = teachersRepository.findById(teachersDTO.getId());
        TeachersEntity teacherEntityToUpdate = optionalTeacherEntity.
                orElseThrow(() -> new TeacherNotFoundException("Teacher not found"));
        teachersEntity.setId(teacherEntityToUpdate.getId());
        return teachersMapper.convertToDto(teachersRepository.save(teachersEntity));
    }
}