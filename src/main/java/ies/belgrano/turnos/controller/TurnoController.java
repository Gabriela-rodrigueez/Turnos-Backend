package ies.belgrano.turnos.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ies.belgrano.turnos.dto.CambiarEstadoTurnoRequestDTO;
import ies.belgrano.turnos.dto.ErrorResponseDTO;
import ies.belgrano.turnos.dto.ReservaTurnoRequestDTO;
import ies.belgrano.turnos.dto.TurnoResponseDTO;
import ies.belgrano.turnos.security.annotation.EsMedicoOAdministrador;
import ies.belgrano.turnos.security.annotation.EsPacienteOAdministrador;
import ies.belgrano.turnos.security.annotation.EsPacienteOMedicoOAdministrador;
import ies.belgrano.turnos.service.TurnoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/turnos")
@Tag(name = "Turnos", description = "API REST para gestión de disponibilidad, reserva y cancelación de turnos hospitalarios")
public class TurnoController {

    private final TurnoService turnoService;

    public TurnoController(TurnoService turnoService) {
        this.turnoService = turnoService;
    }

    @GetMapping("/disponibilidad")
    @Operation(summary = "Consultar disponibilidad de turnos", description = "Retorna un listado de turnos filtrados por especialidad, profesional, sede y/o fecha.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada con éxito",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = TurnoResponseDTO.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<List<TurnoResponseDTO>> consultarDisponibilidad(
            @Parameter(description = "ID opcional de la especialidad") @RequestParam(required = false) Long especialidadId,
            @Parameter(description = "ID opcional del profesional") @RequestParam(required = false) Long profesionalId,
            @Parameter(description = "ID opcional de la sede hospitalaria") @RequestParam(required = false) Long sedeId,
            @Parameter(description = "Fecha opcional de consulta (Formato: YYYY-MM-DD)")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha
    ) {
        List<TurnoResponseDTO> disponibilidades = turnoService.consultarDisponibilidad(especialidadId, profesionalId, sedeId, fecha);
        return ResponseEntity.ok(disponibilidades);
    }

    @PostMapping("/reserva")
    @EsPacienteOAdministrador
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Crear reserva de turno", description = "Permite a un paciente o administrador reservar un turno sobre un slot en estado DISPONIBLE enviando turnoId (o profesionalId + fechaHora). Si el usuario es PACIENTE, se asigna automáticamente su propio pacienteId.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Turno reservado exitosamente",
                    content = @Content(schema = @Schema(implementation = TurnoResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos o faltantes",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: Requiere token JWT válido",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "403", description = "Acceso denegado: Se requiere rol PACIENTE o ADMINISTRADOR",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Paciente o slot de turno no encontrados",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "409", description = "Conflicto: El turno ya no está DISPONIBLE o el horario ya expiró",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<TurnoResponseDTO> reservarTurno(@Valid @RequestBody ReservaTurnoRequestDTO request) {
        TurnoResponseDTO turnoReservado = turnoService.reservarTurno(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(turnoReservado);
    }

    @PatchMapping("/{id}/cancelar")
    @EsPacienteOMedicoOAdministrador
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Cancelar reserva de turno", description = "Cambia el estado de un turno activo a CANCELADO. Pacientes y médicos solo pueden cancelar sus propios turnos.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Turno cancelado exitosamente",
                    content = @Content(schema = @Schema(implementation = TurnoResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: Requiere token JWT válido",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "403", description = "Acceso denegado: No tiene permiso para cancelar un turno ajeno",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "No se encontró el turno especificado",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<TurnoResponseDTO> cancelarTurno(
            @Parameter(description = "ID del turno a cancelar", required = true) @PathVariable Long id
    ) {
        TurnoResponseDTO turnoCancelado = turnoService.cancelarTurno(id);
        return ResponseEntity.ok(turnoCancelado);
    }

    @PatchMapping("/{id}/estado")
    @EsMedicoOAdministrador
    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Actualizar estado de un turno",
            description = "Permite modificar el estado de un turno a ASISTIDO, CANCELADO o RESERVADO. Si el usuario es médico, solo puede modificar sus propios turnos."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estado del turno actualizado exitosamente",
                    content = @Content(schema = @Schema(implementation = TurnoResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Estado inválido o no permitido",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado: Requiere token JWT",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "403", description = "Acceso denegado: El turno pertenece a otro profesional",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Turno no encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "409", description = "Conflicto: Transición de estado no válida",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class)))
    })
    public ResponseEntity<TurnoResponseDTO> cambiarEstado(
            @Parameter(description = "ID del turno a actualizar", required = true) @PathVariable Long id,
            @Valid @RequestBody CambiarEstadoTurnoRequestDTO request
    ) {
        TurnoResponseDTO response = turnoService.cambiarEstado(id, request);
        return ResponseEntity.ok(response);
    }
}
