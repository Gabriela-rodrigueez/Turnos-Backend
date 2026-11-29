package ies.belgrano.turnos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO que representa una sede hospitalaria")
public class SedeDTO {

    @Schema(description = "Identificador único de la sede", example = "1")
    private Long id;

    @Schema(description = "Nombre de la sede hospitalaria", example = "Hospital Central")
    private String nombre;

    @Schema(description = "Dirección física de la sede", example = "Av. Alem y Salta, Mendoza")
    private String direccion;

    // Constructor vacío
    public SedeDTO() {
    }

    // Constructor
    public SedeDTO(Long id, String nombre, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}