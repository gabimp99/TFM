package es.upm.tfm.models.dto;

import es.upm.tfm.enums.Departments;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MarksDTO extends AbstractDTO{
    private Long id;
    private StudentsDTO studentId;
    private SubjectsDTO subjectId;
    private int mark;
    private Departments department;
}
