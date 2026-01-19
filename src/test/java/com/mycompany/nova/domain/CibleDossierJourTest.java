package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.CibleDossierJourTestSamples.*;
import static com.mycompany.nova.domain.DossierTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CibleDossierJourTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CibleDossierJour.class);
        CibleDossierJour cibleDossierJour1 = getCibleDossierJourSample1();
        CibleDossierJour cibleDossierJour2 = new CibleDossierJour();
        assertThat(cibleDossierJour1).isNotEqualTo(cibleDossierJour2);

        cibleDossierJour2.setId(cibleDossierJour1.getId());
        assertThat(cibleDossierJour1).isEqualTo(cibleDossierJour2);

        cibleDossierJour2 = getCibleDossierJourSample2();
        assertThat(cibleDossierJour1).isNotEqualTo(cibleDossierJour2);
    }

    @Test
    void dossierTest() {
        CibleDossierJour cibleDossierJour = getCibleDossierJourRandomSampleGenerator();
        Dossier dossierBack = getDossierRandomSampleGenerator();

        cibleDossierJour.setDossier(dossierBack);
        assertThat(cibleDossierJour.getDossier()).isEqualTo(dossierBack);

        cibleDossierJour.dossier(null);
        assertThat(cibleDossierJour.getDossier()).isNull();
    }
}
