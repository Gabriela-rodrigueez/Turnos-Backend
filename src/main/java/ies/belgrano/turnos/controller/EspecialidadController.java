package ies.belgrano.turnos.controller;

import ies.belgrano.turnos.dto.EspecialidadDTO;
import ies.belgrano.turnos.service.EspecialidadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/especialidades")
@Tag(name = "Catálogo de Especialidades", description = "Endpoints para consultar las especialidades médicas")
public class EspecialidadController {

    private final EspecialidadService especialidadService;

    public EspecialidadController(EspecialidadService especialidadService) {
        this.especialidadService = especialidadService;
    }

    @GetMapping
    @Operation(summary = "Listar especialidades médicas", 
               description = "Retorna una lista de todas las especialidades o filtradas por el ID del profesional médico si se especifica. Si no hay registros, retorna 204 No Content.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de especialidades obtenida exitosamente",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = EspecialidadDTO.class)))),
            @ApiResponse(responseCode = "204", description = "No se encontraron especialidades (Cuerpo vacío)",
                    content = @Content)
    })
    public ResponseEntity<List<EspecialidadDTO>> listarEspecialidades(
            @Parameter(description = "ID opcional del profesional médico para consultar únicamente sus especialidades asociadas")
            @org.springframework.web.bind.annotation.RequestParam(required = false) Long profesionalId) {
        List<EspecialidadDTO> especialidades = especialidadService.listarEspecialidades(profesionalId);

        if (especialidades.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(especialidades);
    }
}