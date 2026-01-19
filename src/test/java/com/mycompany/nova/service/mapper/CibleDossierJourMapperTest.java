package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.CibleDossierJourAsserts.*;
import static com.mycompany.nova.domain.CibleDossierJourTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CibleDossierJourMapperTest {

    private CibleDossierJourMapper cibleDossierJourMapper;

    @BeforeEach
    void setUp() {
        cibleDossierJourMapper = new CibleDossierJourMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCibleDossierJourSample1();
        var actual = cibleDossierJourMapper.toEntity(cibleDossierJourMapper.toDto(expected));
        assertCibleDossierJourAllPropertiesEquals(expected, actual);
    }
}
