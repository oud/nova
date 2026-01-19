package com.mycompany.nova.service.mapper;

import com.mycompany.nova.domain.EcheancierMoisStatutHisto;
import com.mycompany.nova.service.dto.EcheancierMoisStatutHistoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EcheancierMoisStatutHisto} and its DTO {@link EcheancierMoisStatutHistoDTO}.
 */
@Mapper(componentModel = "spring")
public interface EcheancierMoisStatutHistoMapper extends EntityMapper<EcheancierMoisStatutHistoDTO, EcheancierMoisStatutHisto> {}
