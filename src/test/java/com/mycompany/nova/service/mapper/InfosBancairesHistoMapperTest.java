package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.InfosBancairesHistoAsserts.*;
import static com.mycompany.nova.domain.InfosBancairesHistoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InfosBancairesHistoMapperTest {

    private InfosBancairesHistoMapper infosBancairesHistoMapper;

    @BeforeEach
    void setUp() {
        infosBancairesHistoMapper = new InfosBancairesHistoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getInfosBancairesHistoSample1();
        var actual = infosBancairesHistoMapper.toEntity(infosBancairesHistoMapper.toDto(expected));
        assertInfosBancairesHistoAllPropertiesEquals(expected, actual);
    }
}
