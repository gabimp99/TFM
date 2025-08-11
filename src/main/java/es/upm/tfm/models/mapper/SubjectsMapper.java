package es.upm.tfm.models.mapper;

import es.upm.tfm.models.dto.SubjectsDTO;
import es.upm.tfm.models.model.SubjectsEntity;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class SubjectsMapper implements MapperInterface<SubjectsEntity, SubjectsDTO>{

    private final ModelMapper modelMapper;

    private final TeachersMapper teachersMapper;

    public SubjectsMapper(ModelMapper modelMapper, @Lazy TeachersMapper teachersMapper) {
        this.modelMapper = modelMapper;
        this.teachersMapper = teachersMapper;
    }

    @Override
    public SubjectsDTO convertToDto(SubjectsEntity subjectsEntity){
        var dto = modelMapper.map(subjectsEntity, SubjectsDTO.class);
        if(subjectsEntity.getTeacherId() != null)
            dto.setTeacherId(teachersMapper.convertToDto(subjectsEntity.getTeacherId()));
        return dto;
    }
    @Override
    public SubjectsEntity convertToEntity(SubjectsDTO subjectsDTO){
        var entity = modelMapper.map(subjectsDTO, SubjectsEntity.class);
        if(subjectsDTO.getTeacherId() != null)
            entity.setTeacherId(teachersMapper.convertToEntity(subjectsDTO.getTeacherId()));
        return entity;
    }
}
