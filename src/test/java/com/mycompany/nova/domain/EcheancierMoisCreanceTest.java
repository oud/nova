package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.EcheancierMoisCreanceTestSamples.*;
import static com.mycompany.nova.domain.EcheancierMoisTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EcheancierMoisCreanceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EcheancierMoisCreance.class);
        EcheancierMoisCreance echeancierMoisCreance1 = getEcheancierMoisCreanceSample1();
        EcheancierMoisCreance echeancierMoisCreance2 = new EcheancierMoisCreance();
        assertThat(echeancierMoisCreance1).isNotEqualTo(echeancierMoisCreance2);

        echeancierMoisCreance2.setId(echeancierMoisCreance1.getId());
        assertThat(echeancierMoisCreance1).isEqualTo(echeancierMoisCreance2);

        echeancierMoisCreance2 = getEcheancierMoisCreanceSample2();
        assertThat(echeancierMoisCreance1).isNotEqualTo(echeancierMoisCreance2);
    }

    @Test
    void echeancierMoisTest() {
        EcheancierMoisCreance echeancierMoisCreance = getEcheancierMoisCreanceRandomSampleGenerator();
        EcheancierMois echeancierMoisBack = getEcheancierMoisRandomSampleGenerator();

        echeancierMoisCreance.setEcheancierMois(echeancierMoisBack);
        assertThat(echeancierMoisCreance.getEcheancierMois()).isEqualTo(echeancierMoisBack);

        echeancierMoisCreance.echeancierMois(null);
        assertThat(echeancierMoisCreance.getEcheancierMois()).isNull();
    }
}
