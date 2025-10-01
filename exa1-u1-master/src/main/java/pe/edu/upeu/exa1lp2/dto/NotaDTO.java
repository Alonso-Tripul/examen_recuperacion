package pe.edu.upeu.exa1lp2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class NotaDTO {
    private Long idNota;
    private Double nota;
    private Long idEstudiante;
    private Long idMateria;
}
