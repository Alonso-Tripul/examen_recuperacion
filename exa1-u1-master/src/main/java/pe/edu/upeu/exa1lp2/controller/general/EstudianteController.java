package pe.edu.upeu.exa1lp2.controller.general;

import pe.edu.upeu.exa1lp2.dto.EstudianteDTO;
import pe.edu.upeu.exa1lp2.service.service.EstudianteService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public ResponseEntity<List<EstudianteDTO>> findAll() {
        try {
            return ResponseEntity.ok(estudianteService.findAll());
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstudianteDTO> findById(@PathVariable Long id) {
        try {
            EstudianteDTO estudianteDTO = estudianteService.findById(id);
            return ResponseEntity.ok(estudianteDTO);
        } catch (ServiceException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<EstudianteDTO> create(@RequestBody EstudianteDTO estudianteDTO) {
        try {
            EstudianteDTO estudianteCreado = estudianteService.create(estudianteDTO);
            return new ResponseEntity<>(estudianteCreado, HttpStatus.CREATED);
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstudianteDTO> update(@PathVariable Long id, @RequestBody EstudianteDTO estudianteDTO) {
        try {
            System.out.println("Actualizando estudiante ID: " + id);
            System.out.println("Datos recibidos: " + estudianteDTO);

            EstudianteDTO estudianteActualizado = estudianteService.update(id, estudianteDTO);
            return ResponseEntity.ok(estudianteActualizado);

        } catch (ServiceException e) {
            if (e.getMessage().contains("No existe el estudiante")) {
                return ResponseEntity.notFound().build();
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            estudianteService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (ServiceException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

