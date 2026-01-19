package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Echeancier;
import com.mycompany.nova.domain.EtatDetteCreance;
import com.mycompany.nova.service.dto.EcheancierDTO;
import com.mycompany.nova.service.dto.EtatDetteCreanceDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EtatDetteCreance} and its DTO {@link EtatDetteCreanceDTO}.
 */
@Mapper(componentModel = "spring")
public interface EtatDetteCreanceMapper extends EntityMapper<EtatDetteCreanceDTO, EtatDetteCreance> {
    @Mapping(target = "echeancier", source = "echeancier", qualifiedByName = "echeancierId")
    EtatDetteCreanceDTO toDto(EtatDetteCreance s);

    @Named("echeancierId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    EcheancierDTO toDtoEcheancierId(Echeancier echeancier);
}
