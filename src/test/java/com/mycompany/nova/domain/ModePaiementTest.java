package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.DossierTestSamples.*;
import static com.mycompany.nova.domain.ModePaiementTestSamples.*;
import static com.mycompany.nova.domain.ProcedureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ModePaiementTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ModePaiement.class);
        ModePaiement modePaiement1 = getModePaiementSample1();
        ModePaiement modePaiement2 = new ModePaiement();
        assertThat(modePaiement1).isNotEqualTo(modePaiement2);

        modePaiement2.setId(modePaiement1.getId());
        assertThat(modePaiement1).isEqualTo(modePaiement2);

        modePaiement2 = getModePaiementSample2();
        assertThat(modePaiement1).isNotEqualTo(modePaiement2);
    }

    @Test
    void dossierTest() {
        ModePaiement modePaiement = getModePaiementRandomSampleGenerator();
        Dossier dossierBack = getDossierRandomSampleGenerator();

        modePaiement.setDossier(dossierBack);
        assertThat(modePaiement.getDossier()).isEqualTo(dossierBack);

        modePaiement.dossier(null);
        assertThat(modePaiement.getDossier()).isNull();
    }

    @Test
    void procedureTest() {
        ModePaiement modePaiement = getModePaiementRandomSampleGenerator();
        Procedure procedureBack = getProcedureRandomSampleGenerator();

        modePaiement.setProcedure(procedureBack);
        assertThat(modePaiement.getProcedure()).isEqualTo(procedureBack);

        modePaiement.procedure(null);
        assertThat(modePaiement.getProcedure()).isNull();
    }
}
