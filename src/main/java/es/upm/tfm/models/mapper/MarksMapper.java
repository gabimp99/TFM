package es.upm.tfm.models.mapper;

import es.upm.tfm.models.dto.MarksDTO;
import es.upm.tfm.models.model.MarksEntity;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class MarksMapper implements MapperInterface<MarksEntity,MarksDTO>{

    private final ModelMapper modelMapper;
    private final StudentsMapper studentsMapper;
    private final SubjectsMapper subjectsMapper;

    public MarksMapper(ModelMapper modelMapper,@Lazy StudentsMapper studentsMapper,@Lazy SubjectsMapper subjectsMapper) {
        this.modelMapper = modelMapper;
        this.studentsMapper = studentsMapper;
        this.subjectsMapper = subjectsMapper;
    }

    @Override
    public MarksDTO convertToDto(MarksEntity marksEntity){
        var dto = modelMapper.map(marksEntity, MarksDTO.class);
        if(marksEntity.getStudentId() != null)
            dto.setStudentId(studentsMapper.convertToDto(marksEntity.getStudentId()));
        if(marksEntity.getSubjectId() != null)
            dto.setSubjectId(subjectsMapper.convertToDto(marksEntity.getSubjectId()));
        return dto;
    }
    @Override
    public MarksEntity convertToEntity(MarksDTO marksDTO){
        var entity = modelMapper.map(marksDTO, MarksEntity.class);
        if(marksDTO.getStudentId() != null)
            entity.setStudentId(studentsMapper.convertToEntity(marksDTO.getStudentId()));
        if(marksDTO.getSubjectId() != null)
            entity.setSubjectId(subjectsMapper.convertToEntity(marksDTO.getSubjectId()));
        return entity;
    }
}
