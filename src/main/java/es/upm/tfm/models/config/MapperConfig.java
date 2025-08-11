package es.upm.tfm.models.config;

import es.upm.tfm.controllers.Marks;
import es.upm.tfm.models.dto.MarksDTO;
import es.upm.tfm.models.dto.StudentsDTO;
import es.upm.tfm.models.dto.SubjectsDTO;
import es.upm.tfm.models.dto.TeachersDTO;
import es.upm.tfm.models.model.MarksEntity;
import es.upm.tfm.models.model.StudentsEntity;
import es.upm.tfm.models.model.SubjectsEntity;
import es.upm.tfm.models.model.TeachersEntity;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("es.upm.tfm.models.mapper")
public class MapperConfig {

    @Bean
    public ModelMapper modelMapper(){

        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setSkipNullEnabled(true);
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

        modelMapper.typeMap(MarksDTO.class, MarksEntity.class).addMappings(mapper -> {
            mapper.map(MarksDTO::getMark, MarksEntity::setMark);
            mapper.map(MarksDTO::getDepartment, MarksEntity::setDepartment);
        });

        modelMapper.typeMap(StudentsDTO.class, StudentsEntity.class).addMappings(mapper -> {
            mapper.map(StudentsDTO::getDni, StudentsEntity::setDni);
            mapper.map(StudentsDTO::getEmail, StudentsEntity::setEmail);
            mapper.map(StudentsDTO::getName, StudentsEntity::setName);
            mapper.map(StudentsDTO::getSurname1, StudentsEntity::setSurname1);
            mapper.map(StudentsDTO::getSurname2, StudentsEntity::setSurname2);
            mapper.map(StudentsDTO::getPhoneNumber, StudentsEntity::setPhoneNumber);
            mapper.map(StudentsDTO::getPassword, StudentsEntity::setPassword);
        });

        modelMapper.typeMap(SubjectsDTO.class, SubjectsEntity.class).addMappings(mapper -> {
            mapper.map(SubjectsDTO::getName, SubjectsEntity::setName);
            mapper.map(SubjectsDTO::getSemester, SubjectsEntity::setSemester);
        });

        modelMapper.typeMap(TeachersDTO.class, TeachersEntity.class).addMappings(mapper -> {
            mapper.map(TeachersDTO::getDni, TeachersEntity::setDni);
            mapper.map(TeachersDTO::getEmail, TeachersEntity::setEmail);
            mapper.map(TeachersDTO::getName, TeachersEntity::setName);
            mapper.map(TeachersDTO::getSurname1, TeachersEntity::setSurname1);
            mapper.map(TeachersDTO::getSurname2, TeachersEntity::setSurname2);
            mapper.map(TeachersDTO::getPhoneNumber, TeachersEntity::setPhoneNumber);
            mapper.map(TeachersDTO::getPassword, TeachersEntity::setPassword);
            mapper.map(TeachersDTO::getDepartment, TeachersEntity::setDepartment);
        });

        return modelMapper;
    }
}
