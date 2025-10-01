package pe.edu.upeu.exa1lp2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EstudianteDTO {
    private Long idEstudiante;
    private String nombres;
    private String apellidos;
    private String direccion;
    private String telefono;
}
