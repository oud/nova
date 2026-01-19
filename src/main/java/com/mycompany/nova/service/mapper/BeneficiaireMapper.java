package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Beneficiaire;
import com.mycompany.nova.domain.Personne;
import com.mycompany.nova.domain.TitreExecutoire;
import com.mycompany.nova.service.dto.BeneficiaireDTO;
import com.mycompany.nova.service.dto.PersonneDTO;
import com.mycompany.nova.service.dto.TitreExecutoireDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Beneficiaire} and its DTO {@link BeneficiaireDTO}.
 */
@Mapper(componentModel = "spring")
public interface BeneficiaireMapper extends EntityMapper<BeneficiaireDTO, Beneficiaire> {
    @Mapping(target = "titreExecutoire", source = "titreExecutoire", qualifiedByName = "titreExecutoireId")
    @Mapping(target = "personne", source = "personne", qualifiedByName = "personneId")
    BeneficiaireDTO toDto(Beneficiaire s);

    @Named("titreExecutoireId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TitreExecutoireDTO toDtoTitreExecutoireId(TitreExecutoire titreExecutoire);

    @Named("personneId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PersonneDTO toDtoPersonneId(Personne personne);
}
