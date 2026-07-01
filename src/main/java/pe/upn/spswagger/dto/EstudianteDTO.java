package pe.upn.spswagger.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO para crear o actualizar un estudiante")
public class EstudianteDTO {

    @Schema(description = "ID del estudiante (autogenerado)", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Documento nacional de identidad", example = "12345678")
    @NotBlank(message = "El DNI no puede estar vacio")
    @Size(min = 8, max = 8, message = "El DNI debe tener 8 caracteres")
    @Pattern(regexp = "\\d{8}", message = "El DNI debe tener 8 digitos numericos")
    private String dni;

    @Schema(description = "Apellido paterno del estudiante", example = "Garcia")
    @NotBlank(message = "El apellido paterno no puede estar vacio")
    @Size(min = 2, max = 50, message = "El apellido paterno debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "El apellido paterno solo debe contener letras")
    private String apepaterno;

    @Schema(description = "Apellido materno del estudiante", example = "Lopez")
    @NotBlank(message = "El apellido materno no puede estar vacio")
    @Size(min = 2, max = 50, message = "El apellido materno debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "El apellido materno solo debe contener letras")
    private String apematerno;

    @Schema(description = "Nombres del estudiante", example = "Juan Carlos")
    @NotBlank(message = "Los nombres no pueden estar vacios")
    @Size(min = 2, max = 100, message = "Los nombres deben tener entre 2 y 100 caracteres")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Los nombres solo deben contener letras")
    private String nombres;

    @Schema(description = "Correo electronico del estudiante", example = "juan.garcia@example.com")
    @NotBlank(message = "El correo no puede estar vacio")
    @Size(max = 150, message = "El correo debe tener maximo 150 caracteres")
    @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", message = "El correo debe tener un formato valido")
    private String correo;

    public EstudianteDTO() {
    }

    public EstudianteDTO(Long id, String dni, String apepaterno, String apematerno, String nombres, String correo) {
        this.id = id;
        this.dni = dni;
        this.apepaterno = apepaterno;
        this.apematerno = apematerno;
        this.nombres = nombres;
        this.correo = correo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getApepaterno() {
        return apepaterno;
    }

    public void setApepaterno(String apepaterno) {
        this.apepaterno = apepaterno;
    }

    public String getApematerno() {
        return apematerno;
    }

    public void setApematerno(String apematerno) {
        this.apematerno = apematerno;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}