package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.EcheancierAsserts.*;
import static com.mycompany.nova.domain.EcheancierTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EcheancierMapperTest {

    private EcheancierMapper echeancierMapper;

    @BeforeEach
    void setUp() {
        echeancierMapper = new EcheancierMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEcheancierSample1();
        var actual = echeancierMapper.toEntity(echeancierMapper.toDto(expected));
        assertEcheancierAllPropertiesEquals(expected, actual);
    }
}
