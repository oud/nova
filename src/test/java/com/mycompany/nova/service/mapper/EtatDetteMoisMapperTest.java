package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.EtatDetteMoisAsserts.*;
import static com.mycompany.nova.domain.EtatDetteMoisTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EtatDetteMoisMapperTest {

    private EtatDetteMoisMapper etatDetteMoisMapper;

    @BeforeEach
    void setUp() {
        etatDetteMoisMapper = new EtatDetteMoisMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEtatDetteMoisSample1();
        var actual = etatDetteMoisMapper.toEntity(etatDetteMoisMapper.toDto(expected));
        assertEtatDetteMoisAllPropertiesEquals(expected, actual);
    }
}
