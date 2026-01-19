package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.EcheancierMoisStatutHistoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EcheancierMoisStatutHistoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EcheancierMoisStatutHisto.class);
        EcheancierMoisStatutHisto echeancierMoisStatutHisto1 = getEcheancierMoisStatutHistoSample1();
        EcheancierMoisStatutHisto echeancierMoisStatutHisto2 = new EcheancierMoisStatutHisto();
        assertThat(echeancierMoisStatutHisto1).isNotEqualTo(echeancierMoisStatutHisto2);

        echeancierMoisStatutHisto2.setId(echeancierMoisStatutHisto1.getId());
        assertThat(echeancierMoisStatutHisto1).isEqualTo(echeancierMoisStatutHisto2);

        echeancierMoisStatutHisto2 = getEcheancierMoisStatutHistoSample2();
        assertThat(echeancierMoisStatutHisto1).isNotEqualTo(echeancierMoisStatutHisto2);
    }
}
