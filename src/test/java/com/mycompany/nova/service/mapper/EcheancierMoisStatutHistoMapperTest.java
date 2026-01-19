package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.EcheancierMoisStatutHistoAsserts.*;
import static com.mycompany.nova.domain.EcheancierMoisStatutHistoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EcheancierMoisStatutHistoMapperTest {

    private EcheancierMoisStatutHistoMapper echeancierMoisStatutHistoMapper;

    @BeforeEach
    void setUp() {
        echeancierMoisStatutHistoMapper = new EcheancierMoisStatutHistoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEcheancierMoisStatutHistoSample1();
        var actual = echeancierMoisStatutHistoMapper.toEntity(echeancierMoisStatutHistoMapper.toDto(expected));
        assertEcheancierMoisStatutHistoAllPropertiesEquals(expected, actual);
    }
}
