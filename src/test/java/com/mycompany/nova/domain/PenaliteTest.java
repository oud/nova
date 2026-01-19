package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.DossierTestSamples.*;
import static com.mycompany.nova.domain.PenaliteTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PenaliteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Penalite.class);
        Penalite penalite1 = getPenaliteSample1();
        Penalite penalite2 = new Penalite();
        assertThat(penalite1).isNotEqualTo(penalite2);

        penalite2.setId(penalite1.getId());
        assertThat(penalite1).isEqualTo(penalite2);

        penalite2 = getPenaliteSample2();
        assertThat(penalite1).isNotEqualTo(penalite2);
    }

    @Test
    void dossierTest() {
        Penalite penalite = getPenaliteRandomSampleGenerator();
        Dossier dossierBack = getDossierRandomSampleGenerator();

        penalite.setDossier(dossierBack);
        assertThat(penalite.getDossier()).isEqualTo(dossierBack);

        penalite.dossier(null);
        assertThat(penalite.getDossier()).isNull();
    }
}
