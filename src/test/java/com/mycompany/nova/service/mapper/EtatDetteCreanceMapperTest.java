package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.EtatDetteCreanceAsserts.*;
import static com.mycompany.nova.domain.EtatDetteCreanceTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EtatDetteCreanceMapperTest {

    private EtatDetteCreanceMapper etatDetteCreanceMapper;

    @BeforeEach
    void setUp() {
        etatDetteCreanceMapper = new EtatDetteCreanceMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEtatDetteCreanceSample1();
        var actual = etatDetteCreanceMapper.toEntity(etatDetteCreanceMapper.toDto(expected));
        assertEtatDetteCreanceAllPropertiesEquals(expected, actual);
    }
}
