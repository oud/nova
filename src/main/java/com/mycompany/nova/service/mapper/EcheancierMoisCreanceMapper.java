package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.EcheancierMois;
import com.mycompany.nova.domain.EcheancierMoisCreance;
import com.mycompany.nova.service.dto.EcheancierMoisCreanceDTO;
import com.mycompany.nova.service.dto.EcheancierMoisDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EcheancierMoisCreance} and its DTO {@link EcheancierMoisCreanceDTO}.
 */
@Mapper(componentModel = "spring")
public interface EcheancierMoisCreanceMapper extends EntityMapper<EcheancierMoisCreanceDTO, EcheancierMoisCreance> {
    @Mapping(target = "echeancierMois", source = "echeancierMois", qualifiedByName = "echeancierMoisId")
    EcheancierMoisCreanceDTO toDto(EcheancierMoisCreance s);

    @Named("echeancierMoisId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    EcheancierMoisDTO toDtoEcheancierMoisId(EcheancierMois echeancierMois);
}
