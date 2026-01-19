package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.Verification;
import com.mycompany.nova.service.dto.VerificationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Verification} and its DTO {@link VerificationDTO}.
 */
@Mapper(componentModel = "spring")
public interface VerificationMapper extends EntityMapper<VerificationDTO, Verification> {}
