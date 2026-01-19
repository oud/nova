package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Echeancier;
import com.mycompany.nova.domain.EtudeSolvabilite;
import com.mycompany.nova.domain.Penalite;
import com.mycompany.nova.domain.Procedure;
import com.mycompany.nova.service.dto.EcheancierDTO;
import com.mycompany.nova.service.dto.EtudeSolvabiliteDTO;
import com.mycompany.nova.service.dto.PenaliteDTO;
import com.mycompany.nova.service.dto.ProcedureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Echeancier} and its DTO {@link EcheancierDTO}.
 */
@Mapper(componentModel = "spring")
public interface EcheancierMapper extends EntityMapper<EcheancierDTO, Echeancier> {
    @Mapping(target = "penalite", source = "penalite", qualifiedByName = "penaliteId")
    @Mapping(target = "etude", source = "etude", qualifiedByName = "etudeSolvabiliteId")
    @Mapping(target = "procedure", source = "procedure", qualifiedByName = "procedureId")
    EcheancierDTO toDto(Echeancier s);

    @Named("penaliteId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PenaliteDTO toDtoPenaliteId(Penalite penalite);

    @Named("etudeSolvabiliteId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    EtudeSolvabiliteDTO toDtoEtudeSolvabiliteId(EtudeSolvabilite etudeSolvabilite);

    @Named("procedureId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProcedureDTO toDtoProcedureId(Procedure procedure);
}
