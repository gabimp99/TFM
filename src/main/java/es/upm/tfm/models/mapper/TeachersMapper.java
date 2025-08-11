package es.upm.tfm.models.mapper;

import es.upm.tfm.models.dto.TeachersDTO;
import es.upm.tfm.models.model.TeachersEntity;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class TeachersMapper implements MapperInterface<TeachersEntity, TeachersDTO>{

    private final ModelMapper modelMapper;

    public TeachersMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public TeachersDTO convertToDto(TeachersEntity teachersEntity){
        return modelMapper.map(teachersEntity,TeachersDTO.class);
    }

    @Override
    public TeachersEntity convertToEntity(TeachersDTO teachersDTO){
        return modelMapper.map(teachersDTO,TeachersEntity.class);
    }
}
