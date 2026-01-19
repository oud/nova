package com.mycompany.nova.service.mapper;

import static com.mycompany.nova.domain.VerificationAsserts.*;
import static com.mycompany.nova.domain.VerificationTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class VerificationMapperTest {

    private VerificationMapper verificationMapper;

    @BeforeEach
    void setUp() {
        verificationMapper = new VerificationMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getVerificationSample1();
        var actual = verificationMapper.toEntity(verificationMapper.toDto(expected));
        assertVerificationAllPropertiesEquals(expected, actual);
    }
}
