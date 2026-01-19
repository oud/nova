package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Personne;
import com.mycompany.nova.domain.SituationPro;
import com.mycompany.nova.service.dto.PersonneDTO;
import com.mycompany.nova.service.dto.SituationProDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SituationPro} and its DTO {@link SituationProDTO}.
 */
@Mapper(componentModel = "spring")
public interface SituationProMapper extends EntityMapper<SituationProDTO, SituationPro> {
    @Mapping(target = "debiteur", source = "debiteur", qualifiedByName = "personneId")
    SituationProDTO toDto(SituationPro s);

    @Named("personneId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PersonneDTO toDtoPersonneId(Personne personne);
}
