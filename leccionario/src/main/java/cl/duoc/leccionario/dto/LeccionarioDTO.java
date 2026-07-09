package cl.duoc.leccionario.dto;

import java.util.Date;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class LeccionarioDTO {

    private Long id;

    @NotBlank(message = "El título no puede estar vacío")
    @Size(min = 3, max = 60, message = "El título debe tener entre 3 y 60 caracteres")
    private String titulo;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Size(max = 200, message = "La descripción no puede tener más de 200 caracteres")
    private String descripcion;

    @NotBlank(message = "El curso no puede estar vacío")
    @Size(min = 3, max = 10, message = "El curso debe tener entre 3 y 10 caracteres")
    private String curso;

    @NotBlank(message = "El estado no puede estar vacío")
    @Size(min = 3, max = 20, message = "El estado debe tener entre 3 y 20 caracteres")
    private String estado;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date fecha;
    private UUID idUsuario;

   

}
