package cl.duoc.reuniones.service;

import java.util.List;
import cl.duoc.reuniones.dto.ReunionDTO;
import cl.duoc.reuniones.model.Reunion;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import cl.duoc.reuniones.repository.ReunionRepository;
import lombok.*;
@Service
@Data
@RequiredArgsConstructor
public class ReunionService {
    private final ReunionRepository reunionRepository;

    public List<ReunionDTO> findAll() {
        return reunionRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public ReunionDTO findById(Long id) {
        return reunionRepository.findById(id)
                .map(this::toDto)
                .orElse(null);
    }
    public ReunionDTO save(ReunionDTO reunionDTO) {
        return toDto(reunionRepository.save(toEntity(reunionDTO)));
    }
    public boolean delete(Long id) {
        if (reunionRepository.existsById(id)) {
            reunionRepository.deleteById(id);
            return true;
        }
        return false;
    }
    public ReunionDTO update(Long id, ReunionDTO reunionDTO) {
        return reunionRepository.findById(id)
                .map(existingReunion -> {
                    existingReunion.setId(reunionDTO.getId());
                    existingReunion.setTitulo(reunionDTO.getTitulo());
                    existingReunion.setDescripcion(reunionDTO.getDescripcion());
                    existingReunion.setFecha(reunionDTO.getFecha());
                    existingReunion.setSala(reunionDTO.getSala());
                    existingReunion.setEstado(reunionDTO.getEstado());
                    existingReunion.setIdUsuario(reunionDTO.getIdUsuario());
                    return toDto(reunionRepository.save(existingReunion));
                })
                .orElse(null);
    }

    public ReunionDTO toDto(cl.duoc.reuniones.model.Reunion reunion) {
        ReunionDTO reunionDTO = new ReunionDTO();
        reunionDTO.setId(reunion.getId());
        reunionDTO.setTitulo(reunion.getTitulo());
        reunionDTO.setDescripcion(reunion.getDescripcion());
        reunionDTO.setFecha(reunion.getFecha());
        reunionDTO.setSala(reunion.getSala());
        reunionDTO.setEstado(reunion.getEstado());
        reunionDTO.setIdUsuario(reunion.getIdUsuario());
        return reunionDTO;
    }
    public Reunion toEntity(ReunionDTO reunionDTO) {
        cl.duoc.reuniones.model.Reunion reunion = new cl.duoc.reuniones.model.Reunion();
        reunion.setId(reunionDTO.getId());
        reunion.setTitulo(reunionDTO.getTitulo());
        reunion.setDescripcion(reunionDTO.getDescripcion());
        reunion.setFecha(reunionDTO.getFecha());
        reunion.setSala(reunionDTO.getSala());
        reunion.setEstado(reunionDTO.getEstado());
        reunion.setIdUsuario(reunionDTO.getIdUsuario());
        return reunion;
    }

    

   

}
