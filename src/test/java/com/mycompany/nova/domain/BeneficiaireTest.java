package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.BeneficiaireTestSamples.*;
import static com.mycompany.nova.domain.PersonneTestSamples.*;
import static com.mycompany.nova.domain.TitreExecutoireTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class BeneficiaireTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Beneficiaire.class);
        Beneficiaire beneficiaire1 = getBeneficiaireSample1();
        Beneficiaire beneficiaire2 = new Beneficiaire();
        assertThat(beneficiaire1).isNotEqualTo(beneficiaire2);

        beneficiaire2.setId(beneficiaire1.getId());
        assertThat(beneficiaire1).isEqualTo(beneficiaire2);

        beneficiaire2 = getBeneficiaireSample2();
        assertThat(beneficiaire1).isNotEqualTo(beneficiaire2);
    }

    @Test
    void titreExecutoireTest() {
        Beneficiaire beneficiaire = getBeneficiaireRandomSampleGenerator();
        TitreExecutoire titreExecutoireBack = getTitreExecutoireRandomSampleGenerator();

        beneficiaire.setTitreExecutoire(titreExecutoireBack);
        assertThat(beneficiaire.getTitreExecutoire()).isEqualTo(titreExecutoireBack);

        beneficiaire.titreExecutoire(null);
        assertThat(beneficiaire.getTitreExecutoire()).isNull();
    }

    @Test
    void personneTest() {
        Beneficiaire beneficiaire = getBeneficiaireRandomSampleGenerator();
        Personne personneBack = getPersonneRandomSampleGenerator();

        beneficiaire.setPersonne(personneBack);
        assertThat(beneficiaire.getPersonne()).isEqualTo(personneBack);

        beneficiaire.personne(null);
        assertThat(beneficiaire.getPersonne()).isNull();
    }
}
