package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Dossier;
import com.mycompany.nova.domain.Procedure;
import com.mycompany.nova.service.dto.DossierDTO;
import com.mycompany.nova.service.dto.ProcedureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Procedure} and its DTO {@link ProcedureDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProcedureMapper extends EntityMapper<ProcedureDTO, Procedure> {
    @Mapping(target = "dossier", source = "dossier", qualifiedByName = "dossierId")
    ProcedureDTO toDto(Procedure s);

    @Named("dossierId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DossierDTO toDtoDossierId(Dossier dossier);
}
