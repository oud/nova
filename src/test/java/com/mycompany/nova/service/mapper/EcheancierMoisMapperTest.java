package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.EcheancierMoisAsserts.*;
import static com.mycompany.nova.domain.EcheancierMoisTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EcheancierMoisMapperTest {

    private EcheancierMoisMapper echeancierMoisMapper;

    @BeforeEach
    void setUp() {
        echeancierMoisMapper = new EcheancierMoisMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEcheancierMoisSample1();
        var actual = echeancierMoisMapper.toEntity(echeancierMoisMapper.toDto(expected));
        assertEcheancierMoisAllPropertiesEquals(expected, actual);
    }
}
