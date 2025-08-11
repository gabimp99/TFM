package es.upm.tfm.models.dto;

import es.upm.tfm.enums.Departments;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TeachersDTO extends AbstractDTO{
    private Long id;
    private String name;
    private String surname1;
    private String surname2;
    private String email;
    private String phoneNumber;
    private String dni;
    private Departments department;
    private String password;
}
