package cl.duoc.asistencia.dto;

import java.util.Date;
import java.util.UUID;


import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AsistenciaDTO {
    private Long id;
    private UUID idAlumno;
    private UUID idProfesor;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date fecha;
    @NotBlank(message = "La materia no puede estar vacía")
    @Size(min = 3, max = 50, message = "La materia debe tener entre 3 y 50 caracteres")
    private String materia;
    @NotNull(message="El estado de asistencia no puede ser nulo")
    private Boolean ausente;
    
    

}
