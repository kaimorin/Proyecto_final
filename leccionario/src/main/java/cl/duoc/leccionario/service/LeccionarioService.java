package cl.duoc.leccionario.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

import cl.duoc.leccionario.dto.LeccionarioDTO;
import cl.duoc.leccionario.model.Leccionario;
import cl.duoc.leccionario.repository.LeccionarioRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@Service
public class LeccionarioService {
    private final LeccionarioRepository leccionarioRepository;


    public List<LeccionarioDTO> findAll() {
        return leccionarioRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public LeccionarioDTO findById(Long id) {
        return leccionarioRepository.findById(id).map(this::toDto).orElse(null);
    }

    public LeccionarioDTO save(LeccionarioDTO leccionario) {
        return toDto(leccionarioRepository.save(toEntity(leccionario)));
        
        
    }
    public LeccionarioDTO update(Long id, LeccionarioDTO leccionario) {
        return leccionarioRepository.findById(id)
                .map(existingLeccionario -> {
                    existingLeccionario.setTitulo(leccionario.getTitulo());
                    existingLeccionario.setDescripcion(leccionario.getDescripcion());
                    existingLeccionario.setFecha(leccionario.getFecha());
                    existingLeccionario.setCurso(leccionario.getCurso());
                    existingLeccionario.setEstado(leccionario.getEstado());
                    return toDto(leccionarioRepository.save(existingLeccionario));
                })
                .orElse(null);
    }

    public void delete(Long id) {
        LeccionarioDTO findLeccionario = findById(id);
        if (findLeccionario != null) {
            leccionarioRepository.deleteById(id);
        }else {
            throw new RuntimeException("Leccionario no encontrado con id: " + id);
        }
    }

    public LeccionarioDTO toDto(Leccionario leccionario) {
        LeccionarioDTO leccionarioDTO = new LeccionarioDTO();
        leccionarioDTO.setId(leccionario.getId());
        leccionarioDTO.setTitulo(leccionario.getTitulo());
        leccionarioDTO.setDescripcion(leccionario.getDescripcion());
        leccionarioDTO.setFecha(leccionario.getFecha());
        leccionarioDTO.setCurso(leccionario.getCurso());
        leccionarioDTO.setEstado(leccionario.getEstado());
        leccionarioDTO.setIdUsuario(leccionario.getIdUsuario());
        return leccionarioDTO;
    }
    public Leccionario toEntity(LeccionarioDTO leccionarioDTO) {
        Leccionario leccionario = new Leccionario();
        leccionario.setId(leccionarioDTO.getId());
        leccionario.setTitulo(leccionarioDTO.getTitulo());
        leccionario.setDescripcion(leccionarioDTO.getDescripcion());
        leccionario.setFecha(leccionarioDTO.getFecha());
        leccionario.setCurso(leccionarioDTO.getCurso());
        leccionario.setEstado(leccionarioDTO.getEstado());
        leccionario.setIdUsuario(leccionarioDTO.getIdUsuario());
        return leccionario;
    }
    
}
