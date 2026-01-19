package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.PenaliteAsserts.*;
import static com.mycompany.nova.domain.PenaliteTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PenaliteMapperTest {

    private PenaliteMapper penaliteMapper;

    @BeforeEach
    void setUp() {
        penaliteMapper = new PenaliteMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPenaliteSample1();
        var actual = penaliteMapper.toEntity(penaliteMapper.toDto(expected));
        assertPenaliteAllPropertiesEquals(expected, actual);
    }
}
