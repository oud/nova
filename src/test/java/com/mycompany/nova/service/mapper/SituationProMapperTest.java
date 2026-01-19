package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.SituationProAsserts.*;
import static com.mycompany.nova.domain.SituationProTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SituationProMapperTest {

    private SituationProMapper situationProMapper;

    @BeforeEach
    void setUp() {
        situationProMapper = new SituationProMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSituationProSample1();
        var actual = situationProMapper.toEntity(situationProMapper.toDto(expected));
        assertSituationProAllPropertiesEquals(expected, actual);
    }
}
