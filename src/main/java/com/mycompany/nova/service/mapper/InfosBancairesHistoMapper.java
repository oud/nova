package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Dossier;
import com.mycompany.nova.domain.InfosBancairesHisto;
import com.mycompany.nova.domain.Personne;
import com.mycompany.nova.service.dto.DossierDTO;
import com.mycompany.nova.service.dto.InfosBancairesHistoDTO;
import com.mycompany.nova.service.dto.PersonneDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link InfosBancairesHisto} and its DTO {@link InfosBancairesHistoDTO}.
 */
@Mapper(componentModel = "spring")
public interface InfosBancairesHistoMapper extends EntityMapper<InfosBancairesHistoDTO, InfosBancairesHisto> {
    @Mapping(target = "dossier", source = "dossier", qualifiedByName = "dossierId")
    @Mapping(target = "personne", source = "personne", qualifiedByName = "personneId")
    InfosBancairesHistoDTO toDto(InfosBancairesHisto s);

    @Named("dossierId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DossierDTO toDtoDossierId(Dossier dossier);

    @Named("personneId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PersonneDTO toDtoPersonneId(Personne personne);
}
