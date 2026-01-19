package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.DossierTestSamples.*;
import static com.mycompany.nova.domain.InfosBancairesHistoTestSamples.*;
import static com.mycompany.nova.domain.PersonneTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InfosBancairesHistoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(InfosBancairesHisto.class);
        InfosBancairesHisto infosBancairesHisto1 = getInfosBancairesHistoSample1();
        InfosBancairesHisto infosBancairesHisto2 = new InfosBancairesHisto();
        assertThat(infosBancairesHisto1).isNotEqualTo(infosBancairesHisto2);

        infosBancairesHisto2.setId(infosBancairesHisto1.getId());
        assertThat(infosBancairesHisto1).isEqualTo(infosBancairesHisto2);

        infosBancairesHisto2 = getInfosBancairesHistoSample2();
        assertThat(infosBancairesHisto1).isNotEqualTo(infosBancairesHisto2);
    }

    @Test
    void dossierTest() {
        InfosBancairesHisto infosBancairesHisto = getInfosBancairesHistoRandomSampleGenerator();
        Dossier dossierBack = getDossierRandomSampleGenerator();

        infosBancairesHisto.setDossier(dossierBack);
        assertThat(infosBancairesHisto.getDossier()).isEqualTo(dossierBack);

        infosBancairesHisto.dossier(null);
        assertThat(infosBancairesHisto.getDossier()).isNull();
    }

    @Test
    void personneTest() {
        InfosBancairesHisto infosBancairesHisto = getInfosBancairesHistoRandomSampleGenerator();
        Personne personneBack = getPersonneRandomSampleGenerator();

        infosBancairesHisto.setPersonne(personneBack);
        assertThat(infosBancairesHisto.getPersonne()).isEqualTo(personneBack);

        infosBancairesHisto.personne(null);
        assertThat(infosBancairesHisto.getPersonne()).isNull();
    }
}
