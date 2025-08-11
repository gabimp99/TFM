package es.upm.tfm.models.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@Entity
@Table(name = "STUDENTS")
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class StudentsEntity extends BaseEntity {
    //Fields
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "surname_1", nullable = false)
    private String surname1;
    @Column(name = "surname_2")
    private String surname2;
    @Column(name = "email", nullable = false)
    private String email;
    @Column(name = "dni", nullable = false)
    private String dni;
    @Column(name = "phone_number")
    private String phoneNumber;
    @Column(name="password",nullable = false)
    private String password;
}
