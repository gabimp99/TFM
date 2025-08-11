package es.upm.tfm.models.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class StudentsDTO extends AbstractDTO{
    private Long id;
    private String name;
    private String surname1;
    private String surname2;
    private String email;
    private String dni;
    private String phoneNumber;
    private String password;
}
