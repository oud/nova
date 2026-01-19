package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.DossierTestSamples.*;
import static com.mycompany.nova.domain.EtudeSolvabiliteTestSamples.*;
import static com.mycompany.nova.domain.MoisSolvabiliteTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class EtudeSolvabiliteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EtudeSolvabilite.class);
        EtudeSolvabilite etudeSolvabilite1 = getEtudeSolvabiliteSample1();
        EtudeSolvabilite etudeSolvabilite2 = new EtudeSolvabilite();
        assertThat(etudeSolvabilite1).isNotEqualTo(etudeSolvabilite2);

        etudeSolvabilite2.setId(etudeSolvabilite1.getId());
        assertThat(etudeSolvabilite1).isEqualTo(etudeSolvabilite2);

        etudeSolvabilite2 = getEtudeSolvabiliteSample2();
        assertThat(etudeSolvabilite1).isNotEqualTo(etudeSolvabilite2);
    }

    @Test
    void moisTest() {
        EtudeSolvabilite etudeSolvabilite = getEtudeSolvabiliteRandomSampleGenerator();
        MoisSolvabilite moisSolvabiliteBack = getMoisSolvabiliteRandomSampleGenerator();

        etudeSolvabilite.addMois(moisSolvabiliteBack);
        assertThat(etudeSolvabilite.getMois()).containsOnly(moisSolvabiliteBack);
        assertThat(moisSolvabiliteBack.getEtudeSolvabilite()).isEqualTo(etudeSolvabilite);

        etudeSolvabilite.removeMois(moisSolvabiliteBack);
        assertThat(etudeSolvabilite.getMois()).doesNotContain(moisSolvabiliteBack);
        assertThat(moisSolvabiliteBack.getEtudeSolvabilite()).isNull();

        etudeSolvabilite.mois(new HashSet<>(Set.of(moisSolvabiliteBack)));
        assertThat(etudeSolvabilite.getMois()).containsOnly(moisSolvabiliteBack);
        assertThat(moisSolvabiliteBack.getEtudeSolvabilite()).isEqualTo(etudeSolvabilite);

        etudeSolvabilite.setMois(new HashSet<>());
        assertThat(etudeSolvabilite.getMois()).doesNotContain(moisSolvabiliteBack);
        assertThat(moisSolvabiliteBack.getEtudeSolvabilite()).isNull();
    }

    @Test
    void dossierTest() {
        EtudeSolvabilite etudeSolvabilite = getEtudeSolvabiliteRandomSampleGenerator();
        Dossier dossierBack = getDossierRandomSampleGenerator();

        etudeSolvabilite.setDossier(dossierBack);
        assertThat(etudeSolvabilite.getDossier()).isEqualTo(dossierBack);

        etudeSolvabilite.dossier(null);
        assertThat(etudeSolvabilite.getDossier()).isNull();
    }
}
