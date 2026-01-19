package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.PersonneTestSamples.*;
import static com.mycompany.nova.domain.SituationProTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SituationProTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SituationPro.class);
        SituationPro situationPro1 = getSituationProSample1();
        SituationPro situationPro2 = new SituationPro();
        assertThat(situationPro1).isNotEqualTo(situationPro2);

        situationPro2.setId(situationPro1.getId());
        assertThat(situationPro1).isEqualTo(situationPro2);

        situationPro2 = getSituationProSample2();
        assertThat(situationPro1).isNotEqualTo(situationPro2);
    }

    @Test
    void debiteurTest() {
        SituationPro situationPro = getSituationProRandomSampleGenerator();
        Personne personneBack = getPersonneRandomSampleGenerator();

        situationPro.setDebiteur(personneBack);
        assertThat(situationPro.getDebiteur()).isEqualTo(personneBack);

        situationPro.debiteur(null);
        assertThat(situationPro.getDebiteur()).isNull();
    }
}
