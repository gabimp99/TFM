package es.upm.tfm.service.impl;

import es.upm.tfm.enums.Departments;
import es.upm.tfm.enums.Semesters;
import es.upm.tfm.enums.Subjects;
import es.upm.tfm.models.model.MarksEntity;
import es.upm.tfm.models.model.StudentsEntity;
import es.upm.tfm.models.model.SubjectsEntity;
import es.upm.tfm.models.model.TeachersEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TestDataProvider {

    MarksEntity prepareMarksEntity() {
        return MarksEntity.builder()
                .mark(10)
                .department(Departments.Maths)
                .studentId(prepareStudentsEntity())
                .subjectId(prepareSubjectsEntity())
                .build();
    }

    TeachersEntity prepareTeachersEntity() {
        return TeachersEntity.builder()
                .name("name")
                .surname1("surname1")
                .surname2("surname2")
                .email("email@email.es")
                .phoneNumber("666666666")
                .dni("000000000A")
                .department(Departments.Maths)
                .password("password")
                .build();
    }

    StudentsEntity prepareStudentsEntity() {
        return StudentsEntity.builder()
                .name("name")
                .surname1("surname1")
                .surname2("surname2")
                .email("email@email.es")
                .phoneNumber("666666666")
                .dni("000000000A")
                .password("password")
                .build();
    }

    SubjectsEntity prepareSubjectsEntity() {
        return SubjectsEntity.builder()
                .teacherId(prepareTeachersEntity())
                .name(Subjects.History)
                .semester(Semesters.First)
                .build();
    }


}
