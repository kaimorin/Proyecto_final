package cl.duoc.calificaciones.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import cl.duoc.calificaciones.dto.ApiResponse;
import cl.duoc.calificaciones.dto.CalificacionesDTO;
import cl.duoc.calificaciones.dto.UserDTO;
import cl.duoc.calificaciones.service.AuthService;
import cl.duoc.calificaciones.service.CalificacionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api/v1/calificaciones")
@Tag(name = "Calificaciones", description = "Controlador para gestionar calificaciones")
@RequiredArgsConstructor
public class CalificacionController {
    private final CalificacionService calificacionService;
    private static final Logger logger = Logger.getLogger(CalificacionController.class.getName());
    private final AuthService authService;

    @GetMapping("/listar")
    @Operation(summary = "Listar todas las calificaciones", description = "Obtiene todas las calificaciones")
    public ResponseEntity<ApiResponse<Object>> getAllCalificaciones(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            List<CalificacionesDTO> calificaciones = calificacionService.findAll();
            return ResponseEntity.ok(new ApiResponse<>(200, "Calificaciones obtenidas correctamente", calificaciones));
        } catch (Exception e) {
            logger.severe("Error al obtener calificaciones: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al obtener calificaciones", null));
        }
    }
    @PostMapping("/crear")
    @Operation(summary = "Crear nueva calificación", description = "Crea una nueva calificación")
    public ResponseEntity<ApiResponse<Object>> createCalificacion(@RequestBody CalificacionesDTO calificacionDTO, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            CalificacionesDTO savedCalificacion = calificacionService.save(calificacionDTO);
            return ResponseEntity.ok(new ApiResponse<>(200, "Calificación guardada correctamente", savedCalificacion));
        } catch (Exception e) {
            logger.severe("Error al guardar calificación: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al guardar calificación", null));
        }
    }
    @PutMapping("/actualizar/{id}")
    @Operation(summary = "Actualizar calificación", description = "Actualiza una calificación existente")
    public ResponseEntity<ApiResponse<Object>> updateCalificacion(@PathVariable Long id, @RequestHeader("Authorization") String authHeader, @RequestBody CalificacionesDTO calificacionDTO) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            CalificacionesDTO updatedCalificacion = calificacionService.update(id, calificacionDTO);
            if (updatedCalificacion != null) {
                return ResponseEntity.ok(new ApiResponse<>(200, "Calificación actualizada correctamente", updatedCalificacion));
            } else {
                return ResponseEntity.status(404)
                        .body(new ApiResponse<>(404, "Calificación no encontrada con id: " + id, null));
            }
        } catch (Exception e) {
            logger.severe("Error al actualizar calificación: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al actualizar calificación", null));
        }
    }

    @DeleteMapping("/borrar")
    @Operation(summary = "Borrar calificación existente", description = "Borra una calificación existente por ID")
    public ResponseEntity<ApiResponse<Object>> deleteCalificacion(@RequestParam Long id, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            calificacionService.delete(id);
            return ResponseEntity.ok(new ApiResponse<>(200, "Calificación borrada correctamente", null));
        } catch (RuntimeException e) {
            logger.severe("Error al borrar calificación: " + e.getMessage());
            return ResponseEntity.status(404)
                    .body(new ApiResponse<>(404, e.getMessage(), null));
        } catch (Exception e) {
            logger.severe("Error al borrar calificación: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al borrar calificación", null));
        }
    }
    @GetMapping("/encontrar/{id}")
    public ResponseEntity<ApiResponse<Object>> findCalificacion(@PathVariable Long id, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            CalificacionesDTO calificacion = calificacionService.findById(id);
            if (calificacion != null) {
                return ResponseEntity.ok(new ApiResponse<>(200, "Calificación encontrada correctamente", calificacion));
            } else {
                return ResponseEntity.status(404)
                        .body(new ApiResponse<>(404, "Calificación no encontrada con id: " + id, null));
            }
        } catch (Exception e) {
            logger.severe("Error al encontrar calificación: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al encontrar calificación", null));
        }
    }
    
    
}
