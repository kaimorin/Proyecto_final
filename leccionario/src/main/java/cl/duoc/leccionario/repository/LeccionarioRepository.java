package cl.duoc.leccionario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.duoc.leccionario.model.Leccionario;

public interface LeccionarioRepository extends JpaRepository<Leccionario, Long> {

}
