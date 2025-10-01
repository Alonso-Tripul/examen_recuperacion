package pe.edu.upeu.exa1lp2.controller.general;

import pe.edu.upeu.exa1lp2.dto.MateriaDTO;
import pe.edu.upeu.exa1lp2.service.service.MateriaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/materias")
public class MateriaController {

    private final MateriaService materiaService;

    public MateriaController(MateriaService materiaService) {
        this.materiaService = materiaService;
    }

    @GetMapping
    public ResponseEntity<List<MateriaDTO>> findAll() {
        try {
            return ResponseEntity.ok(materiaService.findAll());
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<MateriaDTO> findById(@PathVariable Long id) {
        try {
            MateriaDTO materiaDTO = materiaService.findById(id);
            return ResponseEntity.ok(materiaDTO);
        } catch (ServiceException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<MateriaDTO> create(@RequestBody MateriaDTO materiaDTO) {
        try {
            MateriaDTO materiaCreada = materiaService.create(materiaDTO);
            return new ResponseEntity<>(materiaCreada, HttpStatus.CREATED);
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<MateriaDTO> update(@PathVariable Long id, @RequestBody MateriaDTO materiaDTO) {
        try {
            MateriaDTO materiaActualizada = materiaService.update(id, materiaDTO);
            return ResponseEntity.ok(materiaActualizada);
        } catch (ServiceException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            materiaService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (ServiceException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
