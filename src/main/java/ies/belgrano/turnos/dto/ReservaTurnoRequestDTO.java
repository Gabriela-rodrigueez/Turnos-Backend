package ies.belgrano.turnos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Schema(description = "DTO de solicitud para reservar un turno médico disponible")
public class ReservaTurnoRequestDTO {

    @Schema(description = "Identificador único del slot de turno en estado DISPONIBLE a reservar (preferido)", example = "10")
    private Long turnoId;

    @NotNull(message = "El ID del paciente es obligatorio")
    @Schema(description = "Identificador único del paciente (si el solicitante tiene rol PACIENTE, se sobreescribe con su propio ID)", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long pacienteId;

    @Schema(description = "Identificador opcional del profesional médico (usado junto con fechaHora si no se envía turnoId)", example = "1")
    private Long profesionalId;

    @Schema(description = "Campo opcional de compatibilidad (no requerido cuando se reserva por turnoId)", example = "1")
    private Long especialidadId;

    @Schema(description = "Campo opcional de compatibilidad (no requerido cuando se reserva por turnoId)", example = "1")
    private Long sedeId;

    @Future(message = "La fecha y hora del turno deben ser en el futuro")
    @Schema(description = "Fecha y hora del turno (usado junto con profesionalId si no se envía turnoId)", example = "2026-10-20T09:00:00")
    private LocalDateTime fechaHora;

    @Schema(description = "Motivo de la consulta médica", example = "Control cardiológico anual")
    private String motivoConsulta;

    public ReservaTurnoRequestDTO() {
    }

    public ReservaTurnoRequestDTO(Long turnoId, Long pacienteId, String motivoConsulta) {
        this.turnoId = turnoId;
        this.pacienteId = pacienteId;
        this.motivoConsulta = motivoConsulta;
    }

    public ReservaTurnoRequestDTO(Long pacienteId, Long profesionalId, Long especialidadId, Long sedeId, LocalDateTime fechaHora, String motivoConsulta) {
        this.pacienteId = pacienteId;
        this.profesionalId = profesionalId;
        this.especialidadId = especialidadId;
        this.sedeId = sedeId;
        this.fechaHora = fechaHora;
        this.motivoConsulta = motivoConsulta;
    }

    public Long getTurnoId() {
        return turnoId;
    }

    public void setTurnoId(Long turnoId) {
        this.turnoId = turnoId;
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

    public Long getEspecialidadId() {
        return especialidadId;
    }

    public void setEspecialidadId(Long especialidadId) {
        this.especialidadId = especialidadId;
    }

    public Long getSedeId() {
        return sedeId;
    }

    public void setSedeId(Long sedeId) {
        this.sedeId = sedeId;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }
}
