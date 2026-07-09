package cl.duoc.reuniones.dto;

import java.util.Date;
import java.util.UUID;
import java.util.logging.Level;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReunionDTO {

    private Long id;
    
    @NotBlank(message = "El titulo no puede estar vacío")
    @Size(min = 3, max = 60, message = "La titulo debe tener entre 3 y 60 caracteres")
    private String titulo;
    @NotBlank(message = "La descripción no puede estar vacía")
    @Size(min = 3, max = 100, message = "La descripción debe tener entre 3 y 100 caracteres")
    private String descripcion;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date fecha;
    @NotBlank(message = "La sala no puede estar vacía")
    @Size(min = 2, max = 100, message = "La sala debe tener entre 2 y 100 caracteres")
    private String sala;
    @NotBlank(message = "El estado no puede ser nulo")
    @Size(min = 3, max = 50, message = "El estado debe tener entre 3 y 50 caracteres")
    private String estado;
    private UUID idUsuario;
}
