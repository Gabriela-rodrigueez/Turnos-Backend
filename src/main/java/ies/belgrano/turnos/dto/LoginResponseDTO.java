package ies.belgrano.turnos.dto;

import ies.belgrano.turnos.model.Rol;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de respuesta de autenticación con token JWT y datos de sesión del usuario")
public class LoginResponseDTO {

    @Schema(description = "Token JWT firmado para autenticar las peticiones posteriores", example = "eyJhbGciOiJIUzI1NiJ9...")
    private String token;

    @Schema(description = "Esquema del token de autorización", example = "Bearer")
    private String tipoToken = "Bearer";

    @Schema(description = "Identificador único del usuario en el sistema", example = "1")
    private Long usuarioId;

    @Schema(description = "Identificador del perfil de paciente (nulo si no es PACIENTE)", example = "1")
    private Long pacienteId;

    @Schema(description = "Identificador del perfil profesional (nulo si no es MEDICO)", example = "null")
    private Long profesionalId;

    @Schema(description = "Nombre completo del usuario autenticado", example = "Juan González")
    private String nombreCompleto;

    @Schema(description = "Correo electrónico registrado", example = "juan.gonzalez@gmail.com")
    private String email;

    @Schema(description = "Rol asignado al usuario (PACIENTE, MEDICO, ADMINISTRADOR)", example = "PACIENTE")
    private Rol rol;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String token, Long usuarioId, Long pacienteId, Long profesionalId, String nombreCompleto, String email, Rol rol) {
        this.token = token;
        this.tipoToken = "Bearer";
        this.usuarioId = usuarioId;
        this.pacienteId = pacienteId;
        this.profesionalId = profesionalId;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.rol = rol;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTipoToken() {
        return tipoToken;
    }

    public void setTipoToken(String tipoToken) {
        this.tipoToken = tipoToken;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public Long getProfesionalId() {
        return profesionalId;
    }

    public void setProfesionalId(Long profesionalId) {
        this.profesionalId = profesionalId;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
}
