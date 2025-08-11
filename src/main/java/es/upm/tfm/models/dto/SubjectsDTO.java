package es.upm.tfm.models.dto;

import es.upm.tfm.enums.Semesters;
import es.upm.tfm.enums.Subjects;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class SubjectsDTO extends AbstractDTO{
    private Long id;
    private TeachersDTO teacherId;
    private Subjects name;
    private Semesters semester;
}
