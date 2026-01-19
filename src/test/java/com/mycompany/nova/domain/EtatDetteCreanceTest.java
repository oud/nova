package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.EcheancierTestSamples.*;
import static com.mycompany.nova.domain.EtatDetteCreanceTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EtatDetteCreanceTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EtatDetteCreance.class);
        EtatDetteCreance etatDetteCreance1 = getEtatDetteCreanceSample1();
        EtatDetteCreance etatDetteCreance2 = new EtatDetteCreance();
        assertThat(etatDetteCreance1).isNotEqualTo(etatDetteCreance2);

        etatDetteCreance2.setId(etatDetteCreance1.getId());
        assertThat(etatDetteCreance1).isEqualTo(etatDetteCreance2);

        etatDetteCreance2 = getEtatDetteCreanceSample2();
        assertThat(etatDetteCreance1).isNotEqualTo(etatDetteCreance2);
    }

    @Test
    void echeancierTest() {
        EtatDetteCreance etatDetteCreance = getEtatDetteCreanceRandomSampleGenerator();
        Echeancier echeancierBack = getEcheancierRandomSampleGenerator();

        etatDetteCreance.setEcheancier(echeancierBack);
        assertThat(etatDetteCreance.getEcheancier()).isEqualTo(echeancierBack);

        etatDetteCreance.echeancier(null);
        assertThat(etatDetteCreance.getEcheancier()).isNull();
    }
}
