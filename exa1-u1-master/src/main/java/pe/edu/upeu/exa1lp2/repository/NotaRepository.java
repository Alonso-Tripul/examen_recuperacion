package pe.edu.upeu.exa1lp2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.exa1lp2.entity.Nota;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotaRepository extends JpaRepository<Nota, Long> {

    // Buscar todas las notas de un estudiante
    @Query("SELECT n FROM Nota n JOIN FETCH n.materia WHERE n.estudiante.idEstudiante = :idEstudiante")
    List<Nota> findNotasByEstudiante(@Param("idEstudiante") Long idEstudiante);

    // Buscar una nota por estudiante y materia
    @Query("SELECT n FROM Nota n JOIN FETCH n.materia WHERE n.estudiante.idEstudiante = :idEstudiante AND n.materia.idMateria = :idMateria")
    Optional<Nota> findByEstudianteAndMateria(@Param("idEstudiante") Long idEstudiante, @Param("idMateria") Long idMateria);
}
