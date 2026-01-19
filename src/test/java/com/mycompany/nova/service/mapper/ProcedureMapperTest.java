package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.ProcedureAsserts.*;
import static com.mycompany.nova.domain.ProcedureTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProcedureMapperTest {

    private ProcedureMapper procedureMapper;

    @BeforeEach
    void setUp() {
        procedureMapper = new ProcedureMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getProcedureSample1();
        var actual = procedureMapper.toEntity(procedureMapper.toDto(expected));
        assertProcedureAllPropertiesEquals(expected, actual);
    }
}
