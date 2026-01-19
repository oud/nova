package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.EtudeSolvabilite;
import com.mycompany.nova.domain.MoisSolvabilite;
import com.mycompany.nova.service.dto.EtudeSolvabiliteDTO;
import com.mycompany.nova.service.dto.MoisSolvabiliteDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MoisSolvabilite} and its DTO {@link MoisSolvabiliteDTO}.
 */
@Mapper(componentModel = "spring")
public interface MoisSolvabiliteMapper extends EntityMapper<MoisSolvabiliteDTO, MoisSolvabilite> {
    @Mapping(target = "etudeSolvabilite", source = "etudeSolvabilite", qualifiedByName = "etudeSolvabiliteId")
    MoisSolvabiliteDTO toDto(MoisSolvabilite s);

    @Named("etudeSolvabiliteId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    EtudeSolvabiliteDTO toDtoEtudeSolvabiliteId(EtudeSolvabilite etudeSolvabilite);
}
