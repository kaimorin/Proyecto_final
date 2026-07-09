package cl.duoc.asistencia.service;

import cl.duoc.asistencia.AsistenciaApplication;
import cl.duoc.asistencia.repository.AsistenciaRepository;
import lombok.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import cl.duoc.asistencia.dto.AsistenciaDTO;
import cl.duoc.asistencia.model.Asistencia;
@Data
@RequiredArgsConstructor
@Service
public class AsistenciaService {
    private final AsistenciaApplication asistenciaApplication;
    private final AsistenciaRepository asistenciaRepository;
    
    public List<AsistenciaDTO> findAll() {
        return asistenciaRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
    public AsistenciaDTO findById(Long id) {
        return asistenciaRepository.findById(id).map(this::toDto).orElse(null);
    }
    public AsistenciaDTO save(AsistenciaDTO asistencia) {
        if(asistencia.getAusente()==true){
            return toDto(asistenciaRepository.save(toEntity(asistencia)));

        }else{
            return null;
        }
    
    }
    private Asistencia toEntity(AsistenciaDTO asistenciaDTO) {
        Asistencia asistencia = new Asistencia();
        asistencia.setId(asistenciaDTO.getId());
        asistencia.setIdAlumno(asistenciaDTO.getIdAlumno());
        asistencia.setIdProfesor(asistenciaDTO.getIdProfesor());
        asistencia.setMateria(asistenciaDTO.getMateria());
        asistencia.setFecha(asistenciaDTO.getFecha());
        asistencia.setAusente(asistenciaDTO.getAusente());
        return asistencia;
        
        
    }

    private AsistenciaDTO toDto(Asistencia asistencia) {
        AsistenciaDTO asistenciaDTO = new AsistenciaDTO();
        asistenciaDTO.setId(asistencia.getId());
        asistenciaDTO.setIdAlumno(asistencia.getIdAlumno());
        asistenciaDTO.setIdProfesor(asistencia.getIdProfesor());
        asistenciaDTO.setMateria(asistencia.getMateria());
        asistenciaDTO.setFecha(asistencia.getFecha());
        asistenciaDTO.setAusente(asistencia.getAusente());
        return asistenciaDTO;
    }

    
        
}
