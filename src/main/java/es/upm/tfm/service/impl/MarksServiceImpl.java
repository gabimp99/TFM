package es.upm.tfm.service.impl;

import es.upm.tfm.exceptions.MarkNotFoundException;
import es.upm.tfm.models.dto.MarksDTO;
import es.upm.tfm.models.mapper.MarksMapper;
import es.upm.tfm.models.model.MarksEntity;
import es.upm.tfm.repository.MarksRepository;
import es.upm.tfm.service.MarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MarksServiceImpl implements MarksService {

    private final MarksRepository marksRepository;

    private final MarksMapper marksMapper;

    @Autowired
    public MarksServiceImpl(MarksRepository marksRepository, MarksMapper marksMapper) {
        this.marksRepository = marksRepository;
        this.marksMapper = marksMapper;
    }

    @Override
    public Page<MarksDTO> getAllMarks(Long subjectId, Long studentId, Pageable page){

        Page<MarksEntity> markEntities = null;
        if(subjectId != null && studentId != null){
            markEntities = marksRepository.findBySubjectIdAndStudentId(subjectId,studentId,page);
        }
        else if(subjectId != null){
            markEntities = marksRepository.findBySubjectId(subjectId,page);
        }
        else if(studentId != null){
            markEntities = marksRepository.findByStudentId(studentId,page);
        }
        else{
            markEntities = marksRepository.findAll(page);
        }
        return markEntities.map(marksMapper::convertToDto);
    }

    @Override
    public Optional<MarksDTO> getMarkById(Long id){

        Optional<MarksEntity> markEntity = marksRepository.findById(id);
        return markEntity.map(marksMapper::convertToDto);
    }

    @Override
    public MarksDTO createMark(MarksDTO marksDTO){

        MarksEntity markRequest = marksMapper.convertToEntity(marksDTO);
        return marksMapper.convertToDto(marksRepository.save(markRequest));
    }

    @Override
    public void deleteMarkById(Long id){

        marksRepository.deleteById(id);
    }

    @Override
    public MarksDTO updateMarkDetails(MarksDTO marksDTO) throws MarkNotFoundException{

        MarksEntity marksEntity = marksMapper.convertToEntity(marksDTO);
        var optionalMarkEntity = marksRepository.findById(marksDTO.getId());
        MarksEntity markEntityToUpdate = optionalMarkEntity.
                orElseThrow(() -> new MarkNotFoundException("Mark not found"));
        marksEntity.setId(markEntityToUpdate.getId());
        return marksMapper.convertToDto(marksRepository.save(marksEntity));
    }
}
