package pe.edu.upeu.exa1lp2.service.impl;

import pe.edu.upeu.exa1lp2.dto.EstudianteDTO;
import pe.edu.upeu.exa1lp2.entity.Estudiante;
import pe.edu.upeu.exa1lp2.mappers.EstudianteMapper;
import pe.edu.upeu.exa1lp2.repository.EstudianteRepository;
import pe.edu.upeu.exa1lp2.service.service.EstudianteService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final EstudianteMapper estudianteMapper;

    public EstudianteServiceImpl(EstudianteRepository estudianteRepository,
                                 EstudianteMapper estudianteMapper) {
        this.estudianteRepository = estudianteRepository;
        this.estudianteMapper = estudianteMapper;
    }

    @Override
    @Transactional
    public EstudianteDTO create(EstudianteDTO estudianteDTO) throws ServiceException {
        try {
            if (estudianteDTO == null) {
                throw new ServiceException("El DTO del estudiante no puede ser nulo");
            }
            if (estudianteDTO.getNombres() == null || estudianteDTO.getNombres().isBlank()) {
                throw new ServiceException("El nombre es requerido");
            }
            if (estudianteDTO.getApellidos() == null || estudianteDTO.getApellidos().isBlank()) {
                throw new ServiceException("El apellido es requerido");
            }

            Estudiante estudiante = estudianteMapper.toEntity(estudianteDTO);
            Estudiante estudianteSaved = estudianteRepository.save(estudiante);

            return estudianteMapper.toDTO(estudianteSaved);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al crear Estudiante: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public EstudianteDTO update(Long id, EstudianteDTO estudianteDTO) throws ServiceException {
        try {
            if (id == null) {
                throw new ServiceException("El ID no puede ser nulo");
            }
            if (estudianteDTO == null) {
                throw new ServiceException("El DTO del estudiante no puede ser nulo");
            }

            Estudiante estudianteExistente = estudianteRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe el estudiante con id: " + id));

            if (estudianteDTO.getNombres() != null) {
                estudianteExistente.setNombres(estudianteDTO.getNombres());
            }
            if (estudianteDTO.getApellidos() != null) {
                estudianteExistente.setApellidos(estudianteDTO.getApellidos());
            }
            if (estudianteDTO.getDireccion() != null) {
                estudianteExistente.setDireccion(estudianteDTO.getDireccion());
            }
            if (estudianteDTO.getTelefono() != null) {
                estudianteExistente.setTelefono(estudianteDTO.getTelefono());
            }

            Estudiante estudianteActualizado = estudianteRepository.save(estudianteExistente);
            return estudianteMapper.toDTO(estudianteActualizado);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el estudiante con id " + id + ": " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public EstudianteDTO findById(Long id) throws ServiceException {
        try {
            if (id == null) {
                throw new ServiceException("El ID no puede ser nulo");
            }

            Estudiante estudiante = estudianteRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe el estudiante con id: " + id));

            return estudianteMapper.toDTO(estudiante);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al buscar el estudiante con id " + id + ": " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) throws ServiceException {
        try {
            if (id == null) {
                throw new ServiceException("El ID no puede ser nulo");
            }

            if (!estudianteRepository.existsById(id)) {
                throw new ServiceException("No existe el estudiante con id: " + id);
            }

            estudianteRepository.deleteById(id);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el estudiante con id " + id + ": " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstudianteDTO> findAll() throws ServiceException {
        try {
            List<Estudiante> estudiantes = estudianteRepository.findAll();
            return estudianteMapper.toDTOs(estudiantes);

        } catch (Exception e) {
            throw new ServiceException("Error al listar los estudiantes: " + e.getMessage(), e);
        }
    }
}
