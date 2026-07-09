package cl.duoc.reuniones.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.duoc.reuniones.dto.ApiResponse;
import cl.duoc.reuniones.dto.ReunionDTO;
import cl.duoc.reuniones.dto.UserDTO;
import cl.duoc.reuniones.service.AuthService;
import cl.duoc.reuniones.service.ReunionService;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/v1/reuniones")
@Tag(name = "Reuniones", description = "Controlador para gestionar reuniones")
@RequiredArgsConstructor
public class ReunionController {
    private final ReunionService reunionService;
    private final AuthService authService;
    private static final Logger logger = Logger.getLogger(ReunionController.class.getName());

    @GetMapping("/listar")
    @Operation(summary = "Listar todas las reuniones", description = "Obtiene todas las reuniones")
    public ResponseEntity<ApiResponse<Object>> getAllReuniones(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            List<ReunionDTO> reuniones = reunionService.findAll();
            return ResponseEntity.ok(new ApiResponse<>(200, "Reuniones obtenidas correctamente", reuniones));
        } catch (Exception e) {
            logger.severe("Error al obtener reuniones: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al obtener reuniones: " + e.getMessage(), null));
        }
    }

    @PostMapping("/crear")
    @Operation(summary = "Crear nueva reseña", description = "Crea una nueva reunión")
    private ResponseEntity<ApiResponse<Object>> CreateReunion(@RequestBody ReunionDTO reunionDTO, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            ReunionDTO savedReunion = reunionService.save(reunionDTO);
            return ResponseEntity.ok(new ApiResponse<>(200, "Reunión guardada correctamente", savedReunion));
        } catch (Exception e) {
            logger.severe("Error al guardar reunión: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al guardar reunión: " + e.getMessage(), null));
        }
    }
    @GetMapping("/obtener/{id}")
    @Operation(summary = "Obtener reseña por ID", description = "Obtiene una reunion específica por su ID")
    public ResponseEntity<ApiResponse<Object>> getReunionById(@PathVariable Long id, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            ReunionDTO reunion = reunionService.findById(id);
            if (reunion == null) {
                return ResponseEntity.status(404)
                        .body(new ApiResponse<>(404, "Reunión no encontrada", null));
            }
            return ResponseEntity.ok(new ApiResponse<>(200, "Reunión obtenida correctamente", reunion));
        } catch (Exception e) {
            logger.severe("Error al obtener reunión: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al obtener reunión: " + e.getMessage(), null));
        }
    }

    @PutMapping("/actualizar/{id}")
    @Operation(summary = "Actualizar reunion existente", description = "Actualiza una reunion existente por su ID")
    public ResponseEntity<ApiResponse<Object>> updateReunion(@PathVariable Long id, @RequestBody ReunionDTO reunionDTO, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            ReunionDTO updatedReunion = reunionService.update(id, reunionDTO);
            if (updatedReunion == null) {
                return ResponseEntity.status(404)
                        .body(new ApiResponse<>(404, "Reunión no encontrada", null));
            }
            return ResponseEntity.ok(new ApiResponse<>(200, "Reunión actualizada correctamente", updatedReunion));
        } catch (Exception e) {
            logger.severe("Error al actualizar reunión: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al actualizar reunión: " + e.getMessage(), null));
        }
    }
    @DeleteMapping("/eliminar/{id}")
    @Operation(summary = "Eliminar reunion", description = "Elimina una reunion específica por su ID")
    public ResponseEntity<ApiResponse<Object>> deleteReunion(@PathVariable Long id, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            boolean deleted = reunionService.delete(id);
            if (!deleted) {
                return ResponseEntity.status(404)
                        .body(new ApiResponse<>(404, "Reunión no encontrada", null));
            }
            return ResponseEntity.ok(new ApiResponse<>(200, "Reunión eliminada correctamente", null));
        } catch (Exception e) {
            logger.severe("Error al eliminar reunión: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al eliminar reunión: " + e.getMessage(), null));
        }
    }
}