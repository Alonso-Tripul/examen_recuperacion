package pe.edu.upeu.exa1lp2.service.impl;

import pe.edu.upeu.exa1lp2.dto.NotaDTO;
import pe.edu.upeu.exa1lp2.entity.Estudiante;
import pe.edu.upeu.exa1lp2.entity.Materia;
import pe.edu.upeu.exa1lp2.entity.Nota;
import pe.edu.upeu.exa1lp2.mappers.NotaMapper;
import pe.edu.upeu.exa1lp2.repository.EstudianteRepository;
import pe.edu.upeu.exa1lp2.repository.MateriaRepository;
import pe.edu.upeu.exa1lp2.repository.NotaRepository;
import pe.edu.upeu.exa1lp2.service.service.NotaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotaServiceImpl implements NotaService {

    private final NotaRepository notaRepository;
    private final NotaMapper notaMapper;
    private final EstudianteRepository estudianteRepository;
    private final MateriaRepository materiaRepository;

    public NotaServiceImpl(NotaRepository notaRepository,
                           NotaMapper notaMapper,
                           EstudianteRepository estudianteRepository,
                           MateriaRepository materiaRepository) {
        this.notaRepository = notaRepository;
        this.notaMapper = notaMapper;
        this.estudianteRepository = estudianteRepository;
        this.materiaRepository = materiaRepository;
    }

    @Override
    public NotaDTO create(NotaDTO notaDTO) throws ServiceException {
        try {
            Nota nota = notaMapper.toEntity(notaDTO);

            // Relación con estudiante
            if (notaDTO.getEstudiante() != null && notaDTO.getEstudiante().getId() != null) {
                Estudiante estudiante = estudianteRepository.findById(notaDTO.getEstudiante().getId())
                        .orElseThrow(() -> new ServiceException("No existe el estudiante con id: " + notaDTO.getEstudiante().getId()));
                nota.setEstudiante(estudiante);
            }

            // Relación con materia
            if (notaDTO.getMateria() != null && notaDTO.getMateria().getId() != null) {
                Materia materia = materiaRepository.findById(notaDTO.getMateria().getId())
                        .orElseThrow(() -> new ServiceException("No existe la materia con id: " + notaDTO.getMateria().getId()));
                nota.setMateria(materia);
            }

            Nota notaSaved = notaRepository.save(nota);
            return notaMapper.toDTO(notaSaved);

        } catch (Exception e) {
            throw new ServiceException("Error al crear Nota: " + e.getMessage());
        }
    }

    @Override
    public NotaDTO update(Long id, NotaDTO notaDTO) throws ServiceException {
        try {
            Nota notaExistente = notaRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe la nota con id: " + id));

            // Actualizar campos básicos
            notaExistente.setNota1(notaDTO.getNota1());
            notaExistente.setNota2(notaDTO.getNota2());
            notaExistente.setNota3(notaDTO.getNota3());
            notaExistente.setPromedio(notaDTO.getPromedio());

            // Actualizar relaciones
            if (notaDTO.getEstudiante() != null && notaDTO.getEstudiante().getId() != null) {
                Estudiante estudiante = estudianteRepository.findById(notaDTO.getEstudiante().getId())
                        .orElseThrow(() -> new ServiceException("No existe el estudiante con id: " + notaDTO.getEstudiante().getId()));
                notaExistente.setEstudiante(estudiante);
            }

            if (notaDTO.getMateria() != null && notaDTO.getMateria().getId() != null) {
                Materia materia = materiaRepository.findById(notaDTO.getMateria().getId())
                        .orElseThrow(() -> new ServiceException("No existe la materia con id: " + notaDTO.getMateria().getId()));
                notaExistente.setMateria(materia);
            }

            Nota notaActualizada = notaRepository.save(notaExistente);
            return notaMapper.toDTO(notaActualizada);

        } catch (Exception e) {
            throw new ServiceException("Error al actualizar la nota: " + e.getMessage());
        }
    }

    @Override
    public NotaDTO findById(Long id) throws ServiceException {
        try {
            Nota nota = notaRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe la nota con id: " + id));
            return notaMapper.toDTO(nota);
        } catch (Exception e) {
            throw new ServiceException("Error al leer la nota con id " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!notaRepository.existsById(id)) {
                throw new ServiceException("No existe la nota con id: " + id);
            }
            notaRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar la nota con id " + id, e);
        }
    }

    @Override
    public List<NotaDTO> findAll() throws ServiceException {
        try {
            return notaMapper.toDTOs(notaRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar las notas: " + e.getMessage());
        }
    }
}
