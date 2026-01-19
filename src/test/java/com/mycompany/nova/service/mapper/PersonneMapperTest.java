package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.PersonneAsserts.*;
import static com.mycompany.nova.domain.PersonneTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PersonneMapperTest {

    private PersonneMapper personneMapper;

    @BeforeEach
    void setUp() {
        personneMapper = new PersonneMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPersonneSample1();
        var actual = personneMapper.toEntity(personneMapper.toDto(expected));
        assertPersonneAllPropertiesEquals(expected, actual);
    }
}
