package Models.DTO.Autores;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AutoresDTO {
    private Long id;
    @NotBlank(message = "El nombre no debe de estar vacio")
    private String nombre;
    @NotBlank(message = "El apellido no puede estar vacío")
    private String apellido;
    private String nacionalidad;
    private Integer fechaNacimiento;


}
