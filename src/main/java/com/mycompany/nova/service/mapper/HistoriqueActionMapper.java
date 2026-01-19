package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Demarche;
import com.mycompany.nova.domain.Dossier;
import com.mycompany.nova.domain.HistoriqueAction;
import com.mycompany.nova.service.dto.DemarcheDTO;
import com.mycompany.nova.service.dto.DossierDTO;
import com.mycompany.nova.service.dto.HistoriqueActionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link HistoriqueAction} and its DTO {@link HistoriqueActionDTO}.
 */
@Mapper(componentModel = "spring")
public interface HistoriqueActionMapper extends EntityMapper<HistoriqueActionDTO, HistoriqueAction> {
    @Mapping(target = "dossier", source = "dossier", qualifiedByName = "dossierId")
    @Mapping(target = "demarche", source = "demarche", qualifiedByName = "demarcheId")
    HistoriqueActionDTO toDto(HistoriqueAction s);

    @Named("dossierId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DossierDTO toDtoDossierId(Dossier dossier);

    @Named("demarcheId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DemarcheDTO toDtoDemarcheId(Demarche demarche);
}
