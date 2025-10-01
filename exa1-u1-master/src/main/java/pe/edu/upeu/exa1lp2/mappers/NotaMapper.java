package pe.edu.upeu.exa1lp2.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.upeu.exa1lp2.dto.NotaDTO;
import pe.edu.upeu.exa1lp2.entity.Nota;
import pe.edu.upeu.exa1lp2.mappers.base.BaseMappers;

@Mapper(componentModel = "spring")
public interface NotaMapper extends BaseMappers<Nota, NotaDTO> {

    // DTO → Entity: ignoramos estudiante y materia porque se asignan en el servicio
    @Mapping(target = "estudiante", ignore = true)
    @Mapping(target = "materia", ignore = true)
    Nota toEntity(NotaDTO notaDTO);

    // Entity → DTO: solo exportamos los IDs
    @Mapping(source = "estudiante.idEstudiante", target = "idEstudiante")
    @Mapping(source = "materia.idMateria", target = "idMateria")
    NotaDTO toDTO(Nota nota);
}

