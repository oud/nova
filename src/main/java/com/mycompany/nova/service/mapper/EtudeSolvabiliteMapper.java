package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Dossier;
import com.mycompany.nova.domain.EtudeSolvabilite;
import com.mycompany.nova.service.dto.DossierDTO;
import com.mycompany.nova.service.dto.EtudeSolvabiliteDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EtudeSolvabilite} and its DTO {@link EtudeSolvabiliteDTO}.
 */
@Mapper(componentModel = "spring")
public interface EtudeSolvabiliteMapper extends EntityMapper<EtudeSolvabiliteDTO, EtudeSolvabilite> {
    @Mapping(target = "dossier", source = "dossier", qualifiedByName = "dossierId")
    EtudeSolvabiliteDTO toDto(EtudeSolvabilite s);

    @Named("dossierId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DossierDTO toDtoDossierId(Dossier dossier);
}
