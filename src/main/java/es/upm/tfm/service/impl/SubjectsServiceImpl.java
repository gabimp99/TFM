package es.upm.tfm.service.impl;

import es.upm.tfm.exceptions.SubjectNotFoundException;
import es.upm.tfm.models.dto.SubjectsDTO;
import es.upm.tfm.models.mapper.SubjectsMapper;
import es.upm.tfm.models.model.SubjectsEntity;
import es.upm.tfm.repository.SubjectsRepository;
import es.upm.tfm.service.SubjectsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SubjectsServiceImpl implements SubjectsService {

    private final SubjectsRepository subjectsRepository;

    private final SubjectsMapper subjectsMapper;

    @Autowired
    public SubjectsServiceImpl(SubjectsRepository subjectsRepository, SubjectsMapper subjectsMapper) {
        this.subjectsRepository = subjectsRepository;
        this.subjectsMapper = subjectsMapper;
    }

    @Override
    public Page<SubjectsDTO> getAllSubjects(Long teacherId, Pageable page){
        Page<SubjectsEntity> subjectsEntities = null;
        if(teacherId != null){
            subjectsEntities = subjectsRepository.findByTeacherId(teacherId,page);
        }
        else{
            subjectsEntities = subjectsRepository.findAll(page);
        }
        return subjectsEntities.map(subjectsMapper::convertToDto);
    }

    @Override
    public Optional<SubjectsDTO> getSubjectById(Long id){

        Optional<SubjectsEntity> subjectsEntity = subjectsRepository.findById(id);
        return subjectsEntity.map(subjectsMapper::convertToDto);
    }

    @Override
    public SubjectsDTO createSubject(SubjectsDTO subjectsDTO){

        SubjectsEntity subjectRequest = subjectsMapper.convertToEntity(subjectsDTO);
        return subjectsMapper.convertToDto(subjectsRepository.save(subjectRequest));
    }

    @Override
    public void deleteSubjectById(Long id){

        subjectsRepository.deleteById(id);
    }

    @Override
    public SubjectsDTO updateSubjectDetails(SubjectsDTO subjectsDTO) throws SubjectNotFoundException {

        SubjectsEntity subjectsEntity = subjectsMapper.convertToEntity(subjectsDTO);
        var optionalSubjectEntity = subjectsRepository.findById(subjectsDTO.getId());
        SubjectsEntity subjectEntityToUpdate = optionalSubjectEntity.
                orElseThrow(() -> new SubjectNotFoundException("Subject not found"));
        subjectsEntity.setId(subjectEntityToUpdate.getId());
        return subjectsMapper.convertToDto(subjectsRepository.save(subjectsEntity));
    }
}