package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.DemarcheTestSamples.*;
import static com.mycompany.nova.domain.DossierTestSamples.*;
import static com.mycompany.nova.domain.HistoriqueActionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class HistoriqueActionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(HistoriqueAction.class);
        HistoriqueAction historiqueAction1 = getHistoriqueActionSample1();
        HistoriqueAction historiqueAction2 = new HistoriqueAction();
        assertThat(historiqueAction1).isNotEqualTo(historiqueAction2);

        historiqueAction2.setId(historiqueAction1.getId());
        assertThat(historiqueAction1).isEqualTo(historiqueAction2);

        historiqueAction2 = getHistoriqueActionSample2();
        assertThat(historiqueAction1).isNotEqualTo(historiqueAction2);
    }

    @Test
    void dossierTest() {
        HistoriqueAction historiqueAction = getHistoriqueActionRandomSampleGenerator();
        Dossier dossierBack = getDossierRandomSampleGenerator();

        historiqueAction.setDossier(dossierBack);
        assertThat(historiqueAction.getDossier()).isEqualTo(dossierBack);

        historiqueAction.dossier(null);
        assertThat(historiqueAction.getDossier()).isNull();
    }

    @Test
    void demarcheTest() {
        HistoriqueAction historiqueAction = getHistoriqueActionRandomSampleGenerator();
        Demarche demarcheBack = getDemarcheRandomSampleGenerator();

        historiqueAction.setDemarche(demarcheBack);
        assertThat(historiqueAction.getDemarche()).isEqualTo(demarcheBack);

        historiqueAction.demarche(null);
        assertThat(historiqueAction.getDemarche()).isNull();
    }
}
