package model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "estudiantes")
@Schema(description = "Entidad que representa a un estudiante en la base de datos")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico del estudiante (autogenerado)", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Documento nacional de identidad", example = "12345678")
    private String dni;

    @Schema(description = "Apellido paterno del estudiante", example = "Garcia")
    private String apepaterno;

    @Schema(description = "Apellido materno del estudiante", example = "Lopez")
    private String apematerno;

    @Schema(description = "Nombres del estudiante", example = "Juan Carlos")
    private String nombres;

    @Schema(description = "Correo electronico del estudiante", example = "juan.garcia@example.com")
    private String correo;

    public Estudiante() {
    }

    public Estudiante(Long id, String dni, String apepaterno, String apematerno, String nombres, String correo) {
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