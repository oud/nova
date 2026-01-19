package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.InfosBancairesHistoTestSamples.*;
import static com.mycompany.nova.domain.PersonneTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class PersonneTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Personne.class);
        Personne personne1 = getPersonneSample1();
        Personne personne2 = new Personne();
        assertThat(personne1).isNotEqualTo(personne2);

        personne2.setId(personne1.getId());
        assertThat(personne1).isEqualTo(personne2);

        personne2 = getPersonneSample2();
        assertThat(personne1).isNotEqualTo(personne2);
    }

    @Test
    void infosBancairesTest() {
        Personne personne = getPersonneRandomSampleGenerator();
        InfosBancairesHisto infosBancairesHistoBack = getInfosBancairesHistoRandomSampleGenerator();

        personne.addInfosBancaires(infosBancairesHistoBack);
        assertThat(personne.getInfosBancaires()).containsOnly(infosBancairesHistoBack);
        assertThat(infosBancairesHistoBack.getPersonne()).isEqualTo(personne);

        personne.removeInfosBancaires(infosBancairesHistoBack);
        assertThat(personne.getInfosBancaires()).doesNotContain(infosBancairesHistoBack);
        assertThat(infosBancairesHistoBack.getPersonne()).isNull();

        personne.infosBancaires(new HashSet<>(Set.of(infosBancairesHistoBack)));
        assertThat(personne.getInfosBancaires()).containsOnly(infosBancairesHistoBack);
        assertThat(infosBancairesHistoBack.getPersonne()).isEqualTo(personne);

        personne.setInfosBancaires(new HashSet<>());
        assertThat(personne.getInfosBancaires()).doesNotContain(infosBancairesHistoBack);
        assertThat(infosBancairesHistoBack.getPersonne()).isNull();
    }
}
