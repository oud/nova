package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.DossierTestSamples.*;
import static com.mycompany.nova.domain.StatutDossierTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class StatutDossierTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(StatutDossier.class);
        StatutDossier statutDossier1 = getStatutDossierSample1();
        StatutDossier statutDossier2 = new StatutDossier();
        assertThat(statutDossier1).isNotEqualTo(statutDossier2);

        statutDossier2.setId(statutDossier1.getId());
        assertThat(statutDossier1).isEqualTo(statutDossier2);

        statutDossier2 = getStatutDossierSample2();
        assertThat(statutDossier1).isNotEqualTo(statutDossier2);
    }

    @Test
    void dossierTest() {
        StatutDossier statutDossier = getStatutDossierRandomSampleGenerator();
        Dossier dossierBack = getDossierRandomSampleGenerator();

        statutDossier.setDossier(dossierBack);
        assertThat(statutDossier.getDossier()).isEqualTo(dossierBack);

        statutDossier.dossier(null);
        assertThat(statutDossier.getDossier()).isNull();
    }
}
