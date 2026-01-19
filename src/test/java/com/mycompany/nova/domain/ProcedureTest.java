package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.DossierTestSamples.*;
import static com.mycompany.nova.domain.EcheancierTestSamples.*;
import static com.mycompany.nova.domain.ModePaiementTestSamples.*;
import static com.mycompany.nova.domain.ProcedureTestSamples.*;
import static com.mycompany.nova.domain.StatutProcedureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ProcedureTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Procedure.class);
        Procedure procedure1 = getProcedureSample1();
        Procedure procedure2 = new Procedure();
        assertThat(procedure1).isNotEqualTo(procedure2);

        procedure2.setId(procedure1.getId());
        assertThat(procedure1).isEqualTo(procedure2);

        procedure2 = getProcedureSample2();
        assertThat(procedure1).isNotEqualTo(procedure2);
    }

    @Test
    void statutTest() {
        Procedure procedure = getProcedureRandomSampleGenerator();
        StatutProcedure statutProcedureBack = getStatutProcedureRandomSampleGenerator();

        procedure.addStatut(statutProcedureBack);
        assertThat(procedure.getStatuts()).containsOnly(statutProcedureBack);
        assertThat(statutProcedureBack.getProcedure()).isEqualTo(procedure);

        procedure.removeStatut(statutProcedureBack);
        assertThat(procedure.getStatuts()).doesNotContain(statutProcedureBack);
        assertThat(statutProcedureBack.getProcedure()).isNull();

        procedure.statuts(new HashSet<>(Set.of(statutProcedureBack)));
        assertThat(procedure.getStatuts()).containsOnly(statutProcedureBack);
        assertThat(statutProcedureBack.getProcedure()).isEqualTo(procedure);

        procedure.setStatuts(new HashSet<>());
        assertThat(procedure.getStatuts()).doesNotContain(statutProcedureBack);
        assertThat(statutProcedureBack.getProcedure()).isNull();
    }

    @Test
    void echeancierTest() {
        Procedure procedure = getProcedureRandomSampleGenerator();
        Echeancier echeancierBack = getEcheancierRandomSampleGenerator();

        procedure.addEcheancier(echeancierBack);
        assertThat(procedure.getEcheanciers()).containsOnly(echeancierBack);
        assertThat(echeancierBack.getProcedure()).isEqualTo(procedure);

        procedure.removeEcheancier(echeancierBack);
        assertThat(procedure.getEcheanciers()).doesNotContain(echeancierBack);
        assertThat(echeancierBack.getProcedure()).isNull();

        procedure.echeanciers(new HashSet<>(Set.of(echeancierBack)));
        assertThat(procedure.getEcheanciers()).containsOnly(echeancierBack);
        assertThat(echeancierBack.getProcedure()).isEqualTo(procedure);

        procedure.setEcheanciers(new HashSet<>());
        assertThat(procedure.getEcheanciers()).doesNotContain(echeancierBack);
        assertThat(echeancierBack.getProcedure()).isNull();
    }

    @Test
    void modePaiementTest() {
        Procedure procedure = getProcedureRandomSampleGenerator();
        ModePaiement modePaiementBack = getModePaiementRandomSampleGenerator();

        procedure.addModePaiement(modePaiementBack);
        assertThat(procedure.getModePaiements()).containsOnly(modePaiementBack);
        assertThat(modePaiementBack.getProcedure()).isEqualTo(procedure);

        procedure.removeModePaiement(modePaiementBack);
        assertThat(procedure.getModePaiements()).doesNotContain(modePaiementBack);
        assertThat(modePaiementBack.getProcedure()).isNull();

        procedure.modePaiements(new HashSet<>(Set.of(modePaiementBack)));
        assertThat(procedure.getModePaiements()).containsOnly(modePaiementBack);
        assertThat(modePaiementBack.getProcedure()).isEqualTo(procedure);

        procedure.setModePaiements(new HashSet<>());
        assertThat(procedure.getModePaiements()).doesNotContain(modePaiementBack);
        assertThat(modePaiementBack.getProcedure()).isNull();
    }

    @Test
    void dossierTest() {
        Procedure procedure = getProcedureRandomSampleGenerator();
        Dossier dossierBack = getDossierRandomSampleGenerator();

        procedure.setDossier(dossierBack);
        assertThat(procedure.getDossier()).isEqualTo(dossierBack);

        procedure.dossier(null);
        assertThat(procedure.getDossier()).isNull();
    }
}
