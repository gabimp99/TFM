package es.upm.tfm.models.model;

import es.upm.tfm.enums.Semesters;
import es.upm.tfm.enums.Subjects;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@Entity
@Table(name = "SUBJECTS")
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class SubjectsEntity extends BaseEntity {
    //FK
    @ManyToOne
    @JoinColumn(name = "teacher_id", referencedColumnName = "id", nullable = false)
    private TeachersEntity teacherId;

    //Fields
    @Column(name = "name", nullable = false)
    private Subjects name;
    @Column(name = "semester")
    private Semesters semester;
}
