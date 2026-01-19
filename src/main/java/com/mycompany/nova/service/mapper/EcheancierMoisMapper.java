package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Echeancier;
import com.mycompany.nova.domain.EcheancierMois;
import com.mycompany.nova.service.dto.EcheancierDTO;
import com.mycompany.nova.service.dto.EcheancierMoisDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EcheancierMois} and its DTO {@link EcheancierMoisDTO}.
 */
@Mapper(componentModel = "spring")
public interface EcheancierMoisMapper extends EntityMapper<EcheancierMoisDTO, EcheancierMois> {
    @Mapping(target = "echeancier", source = "echeancier", qualifiedByName = "echeancierId")
    EcheancierMoisDTO toDto(EcheancierMois s);

    @Named("echeancierId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    EcheancierDTO toDtoEcheancierId(Echeancier echeancier);
}
