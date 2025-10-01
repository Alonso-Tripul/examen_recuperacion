package pe.edu.upeu.exa1lp2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.exa1lp2.entity.Estudiante;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
}

