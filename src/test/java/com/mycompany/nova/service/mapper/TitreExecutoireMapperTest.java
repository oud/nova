package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.TitreExecutoireAsserts.*;
import static com.mycompany.nova.domain.TitreExecutoireTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TitreExecutoireMapperTest {

    private TitreExecutoireMapper titreExecutoireMapper;

    @BeforeEach
    void setUp() {
        titreExecutoireMapper = new TitreExecutoireMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTitreExecutoireSample1();
        var actual = titreExecutoireMapper.toEntity(titreExecutoireMapper.toDto(expected));
        assertTitreExecutoireAllPropertiesEquals(expected, actual);
    }
}
