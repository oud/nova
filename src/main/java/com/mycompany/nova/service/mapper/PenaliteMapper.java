package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Dossier;
import com.mycompany.nova.domain.Penalite;
import com.mycompany.nova.service.dto.DossierDTO;
import com.mycompany.nova.service.dto.PenaliteDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Penalite} and its DTO {@link PenaliteDTO}.
 */
@Mapper(componentModel = "spring")
public interface PenaliteMapper extends EntityMapper<PenaliteDTO, Penalite> {
    @Mapping(target = "dossier", source = "dossier", qualifiedByName = "dossierId")
    PenaliteDTO toDto(Penalite s);

    @Named("dossierId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DossierDTO toDtoDossierId(Dossier dossier);
}
