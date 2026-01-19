package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.EtudeSolvabiliteAsserts.*;
import static com.mycompany.nova.domain.EtudeSolvabiliteTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EtudeSolvabiliteMapperTest {

    private EtudeSolvabiliteMapper etudeSolvabiliteMapper;

    @BeforeEach
    void setUp() {
        etudeSolvabiliteMapper = new EtudeSolvabiliteMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEtudeSolvabiliteSample1();
        var actual = etudeSolvabiliteMapper.toEntity(etudeSolvabiliteMapper.toDto(expected));
        assertEtudeSolvabiliteAllPropertiesEquals(expected, actual);
    }
}
