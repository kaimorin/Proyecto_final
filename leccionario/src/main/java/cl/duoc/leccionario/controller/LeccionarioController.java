package cl.duoc.leccionario.controller;



import cl.duoc.leccionario.dto.ApiResponse;
import cl.duoc.leccionario.dto.LeccionarioDTO;
import cl.duoc.leccionario.dto.UserDTO;
import cl.duoc.leccionario.service.AuthService;
import cl.duoc.leccionario.service.LeccionarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/v1/leccionarios")
@Tag(name = "Leccionarios", description = "Controlador para gestionar lecciones")
@RequiredArgsConstructor
public class LeccionarioController {
    private final LeccionarioService leccionarioService;
    private static final Logger logger = Logger.getLogger(LeccionarioController.class.getName());
    private final AuthService authService;

    @GetMapping("/listar")
    @Operation(summary = "Listar todas las lecciones", description = "Obtiene todas las lecciones")
    public ResponseEntity<ApiResponse<Object>> getAllLecciones(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
           
            List<LeccionarioDTO> lecciones = leccionarioService.findAll();
            return ResponseEntity.ok(new ApiResponse<>(200, "Lecciones obtenidas correctamente", lecciones));
        } catch (Exception e) {
            logger.severe("Error al obtener lecciones: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al obtener lecciones", null));
        }
    }

    @PostMapping("/crear")
    @Operation(summary = "Crear nueva lección", description = "Crea una nueva lección")
    public ResponseEntity<ApiResponse<Object>> createLeccion(@RequestBody LeccionarioDTO leccionDTO, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            LeccionarioDTO savedLeccion = leccionarioService.save(leccionDTO);
            return ResponseEntity.ok(new ApiResponse<>(200, "Lección creada correctamente", savedLeccion));
        } catch (Exception e) {
            logger.severe("Error al crear lección: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al crear lección", null));
        }
    }

    @PutMapping("/actualizar/{id}")
    @Operation(summary = "Actualizar lección existente", description = "Actualiza una lección existente por ID")
    public ResponseEntity<ApiResponse<Object>> updateLeccion(@PathVariable Long id, @RequestHeader("Authorization") String authHeader, @RequestBody LeccionarioDTO leccionDTO) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            LeccionarioDTO updatedLeccion = leccionarioService.update(id, leccionDTO);
            if (updatedLeccion != null) {
                return ResponseEntity.ok(new ApiResponse<>(200, "Lección actualizada correctamente", updatedLeccion));
            } else {
                return ResponseEntity.status(404)
                        .body(new ApiResponse<>(404, "Lección no encontrada con id: " + id, null));
            }
        } catch (Exception e) {
            logger.severe("Error al actualizar lección: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al actualizar lección", null));
        }
    }
    
    @GetMapping("/borrar")
    @Operation(summary = "Borrar lección existente", description = "Borra una lección existente por ID")
    public ResponseEntity<ApiResponse<Object>> deleteLeccion(@RequestParam Long id, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            leccionarioService.delete(id);
            return ResponseEntity.ok(new ApiResponse<>(200, "Lección borrada correctamente", null));
        } catch (RuntimeException e) {
            logger.severe("Error al borrar lección: " + e.getMessage());
            return ResponseEntity.status(404)
                    .body(new ApiResponse<>(404, e.getMessage(), null));
        } catch (Exception e) {
            logger.severe("Error al borrar lección: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al borrar lección", null));
        }
    }
    
    @GetMapping("/obtener/{id}")
    @Operation(summary = "Obtener lección por ID", description = "Obtiene una lección específica por su ID")
    public ResponseEntity<ApiResponse<Object>> getLeccionById(@PathVariable Long id, @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        ApiResponse<UserDTO> validationResponse = authService.validateToken(token);

        if (validationResponse == null || validationResponse.getCode() != 200 || validationResponse.getData() == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Token inválido", null));
        }
        try {
            LeccionarioDTO leccion = leccionarioService.findById(id);
            if (leccion == null) {
                return ResponseEntity.status(404)
                        .body(new ApiResponse<>(404, "Lección no encontrada con id: " + id, null));
            }
            return ResponseEntity.ok(new ApiResponse<>(200, "Lección obtenida correctamente", leccion));
        } catch (Exception e) {
            logger.severe("Error al obtener lección: " + e.getMessage());
            return ResponseEntity.status(500)
                    .body(new ApiResponse<>(500, "Error al obtener lección", null));
        }
    }
    

}
