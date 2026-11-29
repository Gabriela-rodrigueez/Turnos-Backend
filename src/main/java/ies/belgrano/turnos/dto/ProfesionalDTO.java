package ies.belgrano.turnos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO con la información resumida de un profesional médico")
public class ProfesionalDTO {

    @Schema(description = "Identificador único del profesional", example = "1")
    private Long id;

    @Schema(description = "Nombre(s) del profesional", example = "Roberto")
    private String nombre;

    @Schema(description = "Apellido(s) del profesional", example = "Pérez")
    private String apellido;

    @Schema(description = "Especialidad(es) médica(s) asociadas", example = "Cardiología")
    private String especialidad;

    @Schema(description = "Sede hospitalaria asignada", example = "Sede Principal")
    private String sede;

    // Constructor vacío 
    public ProfesionalDTO() {
    }

    // Constructor 
    public ProfesionalDTO(Long id, String nombre, String apellido, String especialidad, String sede) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
        this.sede = sede;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getSede() {
        return sede;
    }

    public void setSede(String sede) {
        this.sede = sede;
    }
}