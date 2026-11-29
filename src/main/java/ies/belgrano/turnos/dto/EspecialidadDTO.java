package ies.belgrano.turnos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO que representa una especialidad médica del catálogo")
public class EspecialidadDTO {

    @Schema(description = "Identificador único de la especialidad", example = "1")
    private Long id;

    @Schema(description = "Nombre de la especialidad médica", example = "Cardiología")
    private String nombre;

    // Constructor vacío 
    public EspecialidadDTO() {
    }

    // Constructor 
    public EspecialidadDTO(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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
}