package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Dossier;
import com.mycompany.nova.domain.TitreExecutoire;
import com.mycompany.nova.service.dto.DossierDTO;
import com.mycompany.nova.service.dto.TitreExecutoireDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TitreExecutoire} and its DTO {@link TitreExecutoireDTO}.
 */
@Mapper(componentModel = "spring")
public interface TitreExecutoireMapper extends EntityMapper<TitreExecutoireDTO, TitreExecutoire> {
    @Mapping(target = "dossier", source = "dossier", qualifiedByName = "dossierId")
    TitreExecutoireDTO toDto(TitreExecutoire s);

    @Named("dossierId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DossierDTO toDtoDossierId(Dossier dossier);
}
