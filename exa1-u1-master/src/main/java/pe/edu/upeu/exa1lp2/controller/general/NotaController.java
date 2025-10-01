package pe.edu.upeu.exa1lp2.controller.general;

import pe.edu.upeu.exa1lp2.dto.NotaDTO;
import pe.edu.upeu.exa1lp2.service.service.NotaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notas")
@CrossOrigin(origins = "*")
public class NotaController {

    private static final Logger logger = LoggerFactory.getLogger(NotaController.class);

    private final NotaService notaService;

    public NotaController(NotaService notaService) {
        this.notaService = notaService;
    }

    @GetMapping
    public ResponseEntity<List<NotaDTO>> findAll() {
        try {
            logger.info("Obteniendo todas las notas");
            List<NotaDTO> notas = notaService.findAll();
            return ResponseEntity.ok(notas);
        } catch (ServiceException e) {
            logger.error("Error al obtener notas: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotaDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando nota con id: {}", id);
            NotaDTO notaDTO = notaService.findById(id);
            return ResponseEntity.ok(notaDTO);
        } catch (ServiceException e) {
            logger.warn("Nota no encontrada con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody NotaDTO notaDTO) {
        try {
            logger.info("Creando nueva nota");
            logger.debug("DTO recibido - nota: {}", notaDTO.getNota());

            if (notaDTO.getEstudiante() != null) {
                logger.debug("Estudiante ID: {}", notaDTO.getEstudiante().getId());
            }
            if (notaDTO.getMateria() != null) {
                logger.debug("Materia ID: {}", notaDTO.getMateria().getId());
            }

            // Validaciones básicas
            if (notaDTO.getNota() == null || notaDTO.getNota().compareTo(0.0) < 0 || notaDTO.getNota().compareTo(20.0) > 0) {
                return ResponseEntity.badRequest().body("La nota debe estar entre 0 y 20");
            }
            if (notaDTO.getEstudiante() == null || notaDTO.getEstudiante().getId() == null) {
                return ResponseEntity.badRequest().body("El estudiante es requerido");
            }
            if (notaDTO.getMateria() == null || notaDTO.getMateria().getId() == null) {
                return ResponseEntity.badRequest().body("La materia es requerida");
            }

            NotaDTO notaCreada = notaService.create(notaDTO);
            logger.info("Nota creada exitosamente con id: {}", notaCreada.getId());
            return new ResponseEntity<>(notaCreada, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear nota: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear nota: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody NotaDTO notaDTO) {
        try {
            logger.info("Actualizando nota con id: {}", id);

            if (notaDTO.getNota() != null && (notaDTO.getNota().compareTo(0.0) < 0 || notaDTO.getNota().compareTo(20.0) > 0)) {
                return ResponseEntity.badRequest().body("La nota debe estar entre 0 y 20");
            }

            NotaDTO notaActualizada = notaService.update(id, notaDTO);
            return ResponseEntity.ok(notaActualizada);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar nota con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando nota con id: {}", id);
            notaService.deleteById(id);
            logger.info("Nota eliminada exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar nota con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
