package es.upm.tfm.models.mapper;

import es.upm.tfm.models.dto.StudentsDTO;
import es.upm.tfm.models.model.StudentsEntity;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class StudentsMapper implements MapperInterface<StudentsEntity, StudentsDTO>{

    private final ModelMapper modelMapper;

    public StudentsMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public StudentsDTO convertToDto(StudentsEntity studentsEntity){
        return modelMapper.map(studentsEntity,StudentsDTO.class);
    }

    @Override
    public StudentsEntity convertToEntity(StudentsDTO studentsDTO){
        return modelMapper.map(studentsDTO,StudentsEntity.class);
    }
}
