package cl.duoc.calificaciones.dto;

import java.util.Date;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CalificacionesDTO {
    
    private Long id;

    @Min(value = 1, message = "La nota debe ser mayor o igual a 1")
    @Max(value = 7, message = "La nota debe ser menor o igual a 7")
    @NotNull(message = "La nota no puede estar vacía")
    private double nota;

    @Size(max = 200, message = "El comentario no puede tener más de 200 caracteres")
    private String comentario;
    
    private UUID idEstudiante;

    @NotBlank(message = "La materia no puede estar vacía")
    @Size(min = 3, max = 50, message = "La materia debe tener entre 3 y 50 caracteres")
    private String materia;

    private UUID idProfesor;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date fecha;
}   
