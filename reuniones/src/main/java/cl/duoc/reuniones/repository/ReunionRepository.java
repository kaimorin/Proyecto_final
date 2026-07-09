package cl.duoc.reuniones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.reuniones.model.Reunion;
@Repository
public interface ReunionRepository extends JpaRepository<Reunion, Long> {

}
