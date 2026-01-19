package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.MoisSolvabiliteAsserts.*;
import static com.mycompany.nova.domain.MoisSolvabiliteTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MoisSolvabiliteMapperTest {

    private MoisSolvabiliteMapper moisSolvabiliteMapper;

    @BeforeEach
    void setUp() {
        moisSolvabiliteMapper = new MoisSolvabiliteMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMoisSolvabiliteSample1();
        var actual = moisSolvabiliteMapper.toEntity(moisSolvabiliteMapper.toDto(expected));
        assertMoisSolvabiliteAllPropertiesEquals(expected, actual);
    }
}
