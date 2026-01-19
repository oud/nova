package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Dossier;
import com.mycompany.nova.domain.ModePaiement;
import com.mycompany.nova.domain.Procedure;
import com.mycompany.nova.service.dto.DossierDTO;
import com.mycompany.nova.service.dto.ModePaiementDTO;
import com.mycompany.nova.service.dto.ProcedureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ModePaiement} and its DTO {@link ModePaiementDTO}.
 */
@Mapper(componentModel = "spring")
public interface ModePaiementMapper extends EntityMapper<ModePaiementDTO, ModePaiement> {
    @Mapping(target = "dossier", source = "dossier", qualifiedByName = "dossierId")
    @Mapping(target = "procedure", source = "procedure", qualifiedByName = "procedureId")
    ModePaiementDTO toDto(ModePaiement s);

    @Named("dossierId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DossierDTO toDtoDossierId(Dossier dossier);

    @Named("procedureId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProcedureDTO toDtoProcedureId(Procedure procedure);
}
