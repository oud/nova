package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.EcheancierMoisTestSamples.*;
import static com.mycompany.nova.domain.EcheancierTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EcheancierMoisTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EcheancierMois.class);
        EcheancierMois echeancierMois1 = getEcheancierMoisSample1();
        EcheancierMois echeancierMois2 = new EcheancierMois();
        assertThat(echeancierMois1).isNotEqualTo(echeancierMois2);

        echeancierMois2.setId(echeancierMois1.getId());
        assertThat(echeancierMois1).isEqualTo(echeancierMois2);

        echeancierMois2 = getEcheancierMoisSample2();
        assertThat(echeancierMois1).isNotEqualTo(echeancierMois2);
    }

    @Test
    void echeancierTest() {
        EcheancierMois echeancierMois = getEcheancierMoisRandomSampleGenerator();
        Echeancier echeancierBack = getEcheancierRandomSampleGenerator();

        echeancierMois.setEcheancier(echeancierBack);
        assertThat(echeancierMois.getEcheancier()).isEqualTo(echeancierBack);

        echeancierMois.echeancier(null);
        assertThat(echeancierMois.getEcheancier()).isNull();
    }
}
