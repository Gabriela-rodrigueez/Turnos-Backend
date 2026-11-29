package ies.belgrano.turnos.dto;

import ies.belgrano.turnos.model.EstadoTurno;
import ies.belgrano.turnos.model.Turno;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "DTO de respuesta con el detalle completo de un turno médico o slot de agenda")
public class TurnoResponseDTO {

    @Schema(description = "Identificador único del turno", example = "10")
    private Long id;

    @Schema(description = "Fecha y hora de inicio del turno (ISO-8601)", example = "2026-10-20T09:00:00")
    private LocalDateTime fechaHoraInicio;

    @Schema(description = "Fecha y hora de finalización del turno (ISO-8601)", example = "2026-10-20T09:30:00")
    private LocalDateTime fechaHoraFin;

    @Schema(description = "Alias de compatibilidad de fechaHoraInicio (ISO-8601)", example = "2026-10-20T09:00:00")
    private LocalDateTime fechaHora;

    @Schema(description = "Estado actual del turno (DISPONIBLE, RESERVADO, ASISTIDO, CANCELADO)", example = "RESERVADO")
    private EstadoTurno estado;

    @Schema(description = "ID del paciente asignado (nulo si el slot está DISPONIBLE)", example = "1")
    private Long pacienteId;

    @Schema(description = "Nombre completo del paciente asignado", example = "Juan González")
    private String pacienteNombreCompleto;

    @Schema(description = "ID del profesional médico", example = "1")
    private Long profesionalId;

    @Schema(description = "Nombre completo del profesional médico", example = "Roberto Pérez")
    private String profesionalNombreCompleto;

    @Schema(description = "ID de la especialidad médica", example = "1")
    private Long especialidadId;

    @Schema(description = "Nombre de la especialidad médica", example = "Cardiología")
    private String especialidadNombre;

    @Schema(description = "ID de la sede hospitalaria", example = "1")
    private Long sedeId;

    @Schema(description = "Nombre de la sede hospitalaria", example = "Hospital Central")
    private String sedeNombre;

    @Schema(description = "Motivo de la consulta indicado al reservar", example = "Control cardiológico anual")
    private String motivoConsulta;

    @Schema(description = "Observaciones clínicas o administrativas", example = "Paciente concurre con orden médica")
    private String observaciones;

    @Schema(description = "Fecha y hora de creación del registro", example = "2026-10-15T14:20:00")
    private LocalDateTime fechaCreacion;

    public TurnoResponseDTO() {
    }

    public static TurnoResponseDTO fromEntity(Turno turno) {
        TurnoResponseDTO dto = new TurnoResponseDTO();
        dto.setId(turno.getId());
        dto.setFechaHoraInicio(turno.getFechaHoraInicio());
        dto.setFechaHoraFin(turno.getFechaHoraFin());
        dto.setFechaHora(turno.getFechaHora());
        dto.setEstado(turno.getEstado());
        
        if (turno.getPaciente() != null) {
            dto.setPacienteId(turno.getPaciente().getId());
            dto.setPacienteNombreCompleto(turno.getPaciente().getNombre() + " " + turno.getPaciente().getApellido());
        }

        if (turno.getProfesional() != null) {
            dto.setProfesionalId(turno.getProfesional().getId());
            dto.setProfesionalNombreCompleto(turno.getProfesional().getNombre() + " " + turno.getProfesional().getApellido());
        }

        if (turno.getEspecialidad() != null) {
            dto.setEspecialidadId(turno.getEspecialidad().getId());
            dto.setEspecialidadNombre(turno.getEspecialidad().getNombre());
        }

        if (turno.getSede() != null) {
            dto.setSedeId(turno.getSede().getId());
            dto.setSedeNombre(turno.getSede().getNombre());
        }

        dto.setMotivoConsulta(turno.getMotivoConsulta());
        dto.setObservaciones(turno.getObservaciones());
        dto.setFechaCreacion(turno.getFechaCreacion());
        return dto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio != null ? fechaHoraInicio : fechaHora;
    }

    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public LocalDateTime getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(LocalDateTime fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public LocalDateTime getFechaHora() {
        return fechaHoraInicio != null ? fechaHoraInicio : fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public EstadoTurno getEstado() {
        return estado;
    }

    public void setEstado(EstadoTurno estado) {
        this.estado = estado;
    }

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public String getPacienteNombreCompleto() {
        return pacienteNombreCompleto;
    }

    public void setPacienteNombreCompleto(String pacienteNombreCompleto) {
        this.pacienteNombreCompleto = pacienteNombreCompleto;
    }

    public Long getProfesionalId() {
        return profesionalId;
    }

    public void setProfesionalId(Long profesionalId) {
        this.profesionalId = profesionalId;
    }

    public String getProfesionalNombreCompleto() {
        return profesionalNombreCompleto;
    }

    public void setProfesionalNombreCompleto(String profesionalNombreCompleto) {
        this.profesionalNombreCompleto = profesionalNombreCompleto;
    }

    public Long getEspecialidadId() {
        return especialidadId;
    }

    public void setEspecialidadId(Long especialidadId) {
        this.especialidadId = especialidadId;
    }

    public String getEspecialidadNombre() {
        return especialidadNombre;
    }

    public void setEspecialidadNombre(String especialidadNombre) {
        this.especialidadNombre = especialidadNombre;
    }

    public Long getSedeId() {
        return sedeId;
    }

    public void setSedeId(Long sedeId) {
        this.sedeId = sedeId;
    }

    public String getSedeNombre() {
        return sedeNombre;
    }

    public void setSedeNombre(String sedeNombre) {
        this.sedeNombre = sedeNombre;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
