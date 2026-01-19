package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Personne;
import com.mycompany.nova.service.dto.PersonneDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Personne} and its DTO {@link PersonneDTO}.
 */
@Mapper(componentModel = "spring")
public interface PersonneMapper extends EntityMapper<PersonneDTO, Personne> {}
