package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.EtudeSolvabiliteTestSamples.*;
import static com.mycompany.nova.domain.MoisSolvabiliteTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MoisSolvabiliteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MoisSolvabilite.class);
        MoisSolvabilite moisSolvabilite1 = getMoisSolvabiliteSample1();
        MoisSolvabilite moisSolvabilite2 = new MoisSolvabilite();
        assertThat(moisSolvabilite1).isNotEqualTo(moisSolvabilite2);

        moisSolvabilite2.setId(moisSolvabilite1.getId());
        assertThat(moisSolvabilite1).isEqualTo(moisSolvabilite2);

        moisSolvabilite2 = getMoisSolvabiliteSample2();
        assertThat(moisSolvabilite1).isNotEqualTo(moisSolvabilite2);
    }

    @Test
    void etudeSolvabiliteTest() {
        MoisSolvabilite moisSolvabilite = getMoisSolvabiliteRandomSampleGenerator();
        EtudeSolvabilite etudeSolvabiliteBack = getEtudeSolvabiliteRandomSampleGenerator();

        moisSolvabilite.setEtudeSolvabilite(etudeSolvabiliteBack);
        assertThat(moisSolvabilite.getEtudeSolvabilite()).isEqualTo(etudeSolvabiliteBack);

        moisSolvabilite.etudeSolvabilite(null);
        assertThat(moisSolvabilite.getEtudeSolvabilite()).isNull();
    }
}
