package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.EcheancierTestSamples.*;
import static com.mycompany.nova.domain.EtudeSolvabiliteTestSamples.*;
import static com.mycompany.nova.domain.PenaliteTestSamples.*;
import static com.mycompany.nova.domain.ProcedureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EcheancierTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Echeancier.class);
        Echeancier echeancier1 = getEcheancierSample1();
        Echeancier echeancier2 = new Echeancier();
        assertThat(echeancier1).isNotEqualTo(echeancier2);

        echeancier2.setId(echeancier1.getId());
        assertThat(echeancier1).isEqualTo(echeancier2);

        echeancier2 = getEcheancierSample2();
        assertThat(echeancier1).isNotEqualTo(echeancier2);
    }

    @Test
    void penaliteTest() {
        Echeancier echeancier = getEcheancierRandomSampleGenerator();
        Penalite penaliteBack = getPenaliteRandomSampleGenerator();

        echeancier.setPenalite(penaliteBack);
        assertThat(echeancier.getPenalite()).isEqualTo(penaliteBack);

        echeancier.penalite(null);
        assertThat(echeancier.getPenalite()).isNull();
    }

    @Test
    void etudeTest() {
        Echeancier echeancier = getEcheancierRandomSampleGenerator();
        EtudeSolvabilite etudeSolvabiliteBack = getEtudeSolvabiliteRandomSampleGenerator();

        echeancier.setEtude(etudeSolvabiliteBack);
        assertThat(echeancier.getEtude()).isEqualTo(etudeSolvabiliteBack);

        echeancier.etude(null);
        assertThat(echeancier.getEtude()).isNull();
    }

    @Test
    void procedureTest() {
        Echeancier echeancier = getEcheancierRandomSampleGenerator();
        Procedure procedureBack = getProcedureRandomSampleGenerator();

        echeancier.setProcedure(procedureBack);
        assertThat(echeancier.getProcedure()).isEqualTo(procedureBack);

        echeancier.procedure(null);
        assertThat(echeancier.getProcedure()).isNull();
    }
}
