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
@Table(name = "TEACHERS")
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class TeachersEntity extends BaseEntity {
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "surname_1", nullable = false)
    private String surname1;
    @Column(name = "surname_2")
    private String surname2;
    @Column(name = "email")
    private String email;
    @Column(name = "phone_number")
    private String phoneNumber;
    @Column(name = "dni", nullable = false)
    private String dni;
    @Column(name = "department", nullable = false)
    private Departments department;
    @Column(name="password",nullable = false)
    private String password;
}
