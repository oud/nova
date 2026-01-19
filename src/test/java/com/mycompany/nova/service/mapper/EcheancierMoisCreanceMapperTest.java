package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.EcheancierMoisCreanceAsserts.*;
import static com.mycompany.nova.domain.EcheancierMoisCreanceTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EcheancierMoisCreanceMapperTest {

    private EcheancierMoisCreanceMapper echeancierMoisCreanceMapper;

    @BeforeEach
    void setUp() {
        echeancierMoisCreanceMapper = new EcheancierMoisCreanceMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEcheancierMoisCreanceSample1();
        var actual = echeancierMoisCreanceMapper.toEntity(echeancierMoisCreanceMapper.toDto(expected));
        assertEcheancierMoisCreanceAllPropertiesEquals(expected, actual);
    }
}
