package pe.edu.upeu.exa1lp2.service.impl;

import pe.edu.upeu.exa1lp2.controller.exceptions.ResourceNotFoundException;
import pe.edu.upeu.exa1lp2.dto.MateriaDTO;
import pe.edu.upeu.exa1lp2.entity.Materia;
import pe.edu.upeu.exa1lp2.mappers.MateriaMapper;
import pe.edu.upeu.exa1lp2.repository.MateriaRepository;
import pe.edu.upeu.exa1lp2.service.service.MateriaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MateriaServiceImpl implements MateriaService {

    private final MateriaRepository materiaRepository;
    private final MateriaMapper materiaMapper;

    public MateriaServiceImpl(MateriaRepository materiaRepository, MateriaMapper materiaMapper) {
        this.materiaRepository = materiaRepository;
        this.materiaMapper = materiaMapper;
    }

    @Override
    public MateriaDTO create(MateriaDTO materiaDTO) throws ServiceException {
        try {
            Materia materia = materiaMapper.toEntity(materiaDTO);
            Materia materiaSaved = materiaRepository.save(materia);
            return materiaMapper.toDTO(materiaSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Materia: " + e.getMessage());
        }
    }

    @Override
    public MateriaDTO update(Long id, MateriaDTO materiaDTO) throws ServiceException {
        try {
            Materia materiaExistente = materiaRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe la materia con id: " + id));

            materiaExistente.setNombre(materiaDTO.getNombre());
            materiaExistente.setCodigo(materiaDTO.getCodigo());
            materiaExistente.setDescripcion(materiaDTO.getDescripcion());

            return materiaMapper.toDTO(materiaRepository.save(materiaExistente));
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar la materia: " + e.getMessage());
        }
    }

    @Override
    public MateriaDTO findById(Long id) throws ServiceException {
        try {
            Materia materia = materiaRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("No existe la materia con id: " + id));
            return materiaMapper.toDTO(materia);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer la materia con id " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!materiaRepository.existsById(id)) {
                throw new ServiceException("No existe la materia con id: " + id);
            }
            materiaRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar la materia con id " + id, e);
        }
    }

    @Override
    public List<MateriaDTO> findAll() throws ServiceException {
        try {
            return materiaMapper.toDTOs(materiaRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar las materias: " + e.getMessage());
        }
    }
}

