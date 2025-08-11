package es.upm.tfm.models.model;

import es.upm.tfm.enums.Departments;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@Entity
@Table(name = "MARKS")
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class MarksEntity extends BaseEntity{
    //FK
    @ManyToOne
    @JoinColumn(name = "student_id", referencedColumnName = "id", nullable = false)
    private StudentsEntity studentId;
    @ManyToOne
    @JoinColumn(name = "subject_id", referencedColumnName = "id", nullable = false)
    private SubjectsEntity subjectId;

    //Fields
    @Column(name = "mark", nullable = false)
    private int mark;
    @Column(name = "department")
    private Departments department;
}
