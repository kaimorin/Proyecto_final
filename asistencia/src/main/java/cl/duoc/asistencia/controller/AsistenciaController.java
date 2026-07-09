package cl.duoc.asistencia.controller;

import cl.duoc.asistencia.dto.ApiResponse;
import cl.duoc.asistencia.dto.AsistenciaDTO;
import cl.duoc.asistencia.dto.UserDTO;
import cl.duoc.asistencia.service.AsistenciaService;
import cl.duoc.asistencia.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;


@RestController
@RequestMapping("/api/v1/asistencias")
@Tag(name = "Asistencias", description = "Controlador para gestionar asistencias")
@RequiredArgsConstructor
public class AsistenciaController {
    private final AsistenciaService asistenciaService;
    private final AuthService authService;
    private static final Logger logger = Logger.getLogger(AsistenciaController.class.getName());

    @GetMapping("/listar")
    @Operation(summary = "Listar todas las asistencias", description = "Obtiene todas las asistencias")
    public ResponseEntity<ApiResponse<Object>> getAllAsistencias(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            List<AsistenciaDTO> asistencias = asistenciaService.findAll();
            return ResponseEntity.ok(new ApiResponse<>(200, "Asistencias obtenidas correctamente", asistencias));
        } catch (Exception e) {
            logger.severe("Error al obtener asistencias: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al obtener asistencias", null));
        }
    }
    @PostMapping("/crear")
    @Operation(summary = "Crear nueva asistencia", description = "Crea una nueva asistencia")
    public ResponseEntity<ApiResponse<Object>> createAsistencia(@RequestBody AsistenciaDTO asistenciaDTO, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            AsistenciaDTO savedAsistencia = asistenciaService.save(asistenciaDTO);
            if (savedAsistencia != null) {
                return ResponseEntity.ok(new ApiResponse<>(200, "Asistencia creada correctamente", savedAsistencia));
            } else {
                return ResponseEntity.status(400)
                        .body(new ApiResponse<>(400, "No se pudo crear la asistencia. Verifique los datos.", null));
            }
        } catch (Exception e) {
            logger.severe("Error al crear asistencia: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al crear asistencia", null));
        }
    }

    
    
}
