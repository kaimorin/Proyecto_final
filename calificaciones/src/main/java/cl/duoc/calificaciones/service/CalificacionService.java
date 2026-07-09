package cl.duoc.calificaciones.service;

import org.springframework.stereotype.Service;
import java.util.List;
import cl.duoc.calificaciones.dto.CalificacionesDTO;
import cl.duoc.calificaciones.repository.CalificacionRepository;
import cl.duoc.calificaciones.model.Calificacion;
import java.util.stream.Collectors;
import lombok.*;

@Service
@Data
@RequiredArgsConstructor
public class CalificacionService {
    private final CalificacionRepository calificacionRepository;

    public List<CalificacionesDTO> findAll() {
        return calificacionRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public CalificacionesDTO findById(Long id) {
        return calificacionRepository.findById(id)
                .map(this::toDto)
                .orElse(null);
    }
    
    public CalificacionesDTO save(CalificacionesDTO calificacionDTO) {
        return toDto(calificacionRepository.save(toEntity(calificacionDTO)));
        
        
    }

    public CalificacionesDTO update(Long id, CalificacionesDTO calificacionDTO) {
        return calificacionRepository.findById(id)
                .map(existingCalificacion -> {
                    existingCalificacion.setId(calificacionDTO.getId());
                    existingCalificacion.setNota(calificacionDTO.getNota());
                    existingCalificacion.setComentario(calificacionDTO.getComentario());
                    existingCalificacion.setIdEstudiante(calificacionDTO.getIdEstudiante());
                    existingCalificacion.setFecha(calificacionDTO.getFecha());
                    existingCalificacion.setMateria(calificacionDTO.getMateria());
                    existingCalificacion.setIdProfesor(calificacionDTO.getIdProfesor());
                    return toDto(calificacionRepository.save(existingCalificacion));
                })
                .orElse(null);
    }

    public void delete(Long id) {
        CalificacionesDTO findCalificacion = findById(id);
        if (findCalificacion != null) {
            calificacionRepository.deleteById(id);
        } else {
            throw new RuntimeException("Calificación no encontrada con id: " + id);
        }
    }
    
    private Calificacion toEntity(CalificacionesDTO calificacionDTO) {
        Calificacion calificacion = new Calificacion();
        calificacion.setId(calificacionDTO.getId());
        calificacion.setIdEstudiante(calificacionDTO.getIdEstudiante());
        calificacion.setFecha(calificacionDTO.getFecha());
        calificacion.setMateria(calificacionDTO.getMateria());
        calificacion.setNota(calificacionDTO.getNota());
        calificacion.setComentario(calificacionDTO.getComentario());
        calificacion.setIdProfesor(calificacionDTO.getIdProfesor());
        return calificacion;
    }

    private CalificacionesDTO toDto(Calificacion calificacion) {
        CalificacionesDTO calificacionDTO = new CalificacionesDTO();
        calificacionDTO.setId(calificacion.getId());
        calificacionDTO.setIdEstudiante(calificacion.getIdEstudiante());
        calificacionDTO.setFecha(calificacion.getFecha());
        calificacionDTO.setMateria(calificacion.getMateria());
        calificacionDTO.setNota(calificacion.getNota());
        calificacionDTO.setComentario(calificacion.getComentario());
        calificacionDTO.setIdProfesor(calificacion.getIdProfesor());
        return calificacionDTO;
    }
}
