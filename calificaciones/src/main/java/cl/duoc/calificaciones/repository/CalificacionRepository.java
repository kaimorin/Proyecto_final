package cl.duoc.calificaciones.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.duoc.calificaciones.model.Calificacion;

public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {

}
