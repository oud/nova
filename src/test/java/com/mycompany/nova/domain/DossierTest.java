package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.CibleDossierJourTestSamples.*;
import static com.mycompany.nova.domain.DossierTestSamples.*;
import static com.mycompany.nova.domain.EtatDetteMoisTestSamples.*;
import static com.mycompany.nova.domain.EtudeSolvabiliteTestSamples.*;
import static com.mycompany.nova.domain.InfosBancairesHistoTestSamples.*;
import static com.mycompany.nova.domain.PenaliteTestSamples.*;
import static com.mycompany.nova.domain.PersonneTestSamples.*;
import static com.mycompany.nova.domain.ProcedureTestSamples.*;
import static com.mycompany.nova.domain.StatutDossierTestSamples.*;
import static com.mycompany.nova.domain.TitreExecutoireTestSamples.*;
import static com.mycompany.nova.domain.VerificationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class DossierTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Dossier.class);
        Dossier dossier1 = getDossierSample1();
        Dossier dossier2 = new Dossier();
        assertThat(dossier1).isNotEqualTo(dossier2);

        dossier2.setId(dossier1.getId());
        assertThat(dossier1).isEqualTo(dossier2);

        dossier2 = getDossierSample2();
        assertThat(dossier1).isNotEqualTo(dossier2);
    }

    @Test
    void verificationTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        Verification verificationBack = getVerificationRandomSampleGenerator();

        dossier.setVerification(verificationBack);
        assertThat(dossier.getVerification()).isEqualTo(verificationBack);

        dossier.verification(null);
        assertThat(dossier.getVerification()).isNull();
    }

    @Test
    void titreExecTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        TitreExecutoire titreExecutoireBack = getTitreExecutoireRandomSampleGenerator();

        dossier.addTitreExec(titreExecutoireBack);
        assertThat(dossier.getTitreExecs()).containsOnly(titreExecutoireBack);
        assertThat(titreExecutoireBack.getDossier()).isEqualTo(dossier);

        dossier.removeTitreExec(titreExecutoireBack);
        assertThat(dossier.getTitreExecs()).doesNotContain(titreExecutoireBack);
        assertThat(titreExecutoireBack.getDossier()).isNull();

        dossier.titreExecs(new HashSet<>(Set.of(titreExecutoireBack)));
        assertThat(dossier.getTitreExecs()).containsOnly(titreExecutoireBack);
        assertThat(titreExecutoireBack.getDossier()).isEqualTo(dossier);

        dossier.setTitreExecs(new HashSet<>());
        assertThat(dossier.getTitreExecs()).doesNotContain(titreExecutoireBack);
        assertThat(titreExecutoireBack.getDossier()).isNull();
    }

    @Test
    void statutTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        StatutDossier statutDossierBack = getStatutDossierRandomSampleGenerator();

        dossier.addStatut(statutDossierBack);
        assertThat(dossier.getStatuts()).containsOnly(statutDossierBack);
        assertThat(statutDossierBack.getDossier()).isEqualTo(dossier);

        dossier.removeStatut(statutDossierBack);
        assertThat(dossier.getStatuts()).doesNotContain(statutDossierBack);
        assertThat(statutDossierBack.getDossier()).isNull();

        dossier.statuts(new HashSet<>(Set.of(statutDossierBack)));
        assertThat(dossier.getStatuts()).containsOnly(statutDossierBack);
        assertThat(statutDossierBack.getDossier()).isEqualTo(dossier);

        dossier.setStatuts(new HashSet<>());
        assertThat(dossier.getStatuts()).doesNotContain(statutDossierBack);
        assertThat(statutDossierBack.getDossier()).isNull();
    }

    @Test
    void procedureTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        Procedure procedureBack = getProcedureRandomSampleGenerator();

        dossier.addProcedure(procedureBack);
        assertThat(dossier.getProcedures()).containsOnly(procedureBack);
        assertThat(procedureBack.getDossier()).isEqualTo(dossier);

        dossier.removeProcedure(procedureBack);
        assertThat(dossier.getProcedures()).doesNotContain(procedureBack);
        assertThat(procedureBack.getDossier()).isNull();

        dossier.procedures(new HashSet<>(Set.of(procedureBack)));
        assertThat(dossier.getProcedures()).containsOnly(procedureBack);
        assertThat(procedureBack.getDossier()).isEqualTo(dossier);

        dossier.setProcedures(new HashSet<>());
        assertThat(dossier.getProcedures()).doesNotContain(procedureBack);
        assertThat(procedureBack.getDossier()).isNull();
    }

    @Test
    void cibleTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        CibleDossierJour cibleDossierJourBack = getCibleDossierJourRandomSampleGenerator();

        dossier.addCible(cibleDossierJourBack);
        assertThat(dossier.getCibles()).containsOnly(cibleDossierJourBack);
        assertThat(cibleDossierJourBack.getDossier()).isEqualTo(dossier);

        dossier.removeCible(cibleDossierJourBack);
        assertThat(dossier.getCibles()).doesNotContain(cibleDossierJourBack);
        assertThat(cibleDossierJourBack.getDossier()).isNull();

        dossier.cibles(new HashSet<>(Set.of(cibleDossierJourBack)));
        assertThat(dossier.getCibles()).containsOnly(cibleDossierJourBack);
        assertThat(cibleDossierJourBack.getDossier()).isEqualTo(dossier);

        dossier.setCibles(new HashSet<>());
        assertThat(dossier.getCibles()).doesNotContain(cibleDossierJourBack);
        assertThat(cibleDossierJourBack.getDossier()).isNull();
    }

    @Test
    void etudeTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        EtudeSolvabilite etudeSolvabiliteBack = getEtudeSolvabiliteRandomSampleGenerator();

        dossier.addEtude(etudeSolvabiliteBack);
        assertThat(dossier.getEtudes()).containsOnly(etudeSolvabiliteBack);
        assertThat(etudeSolvabiliteBack.getDossier()).isEqualTo(dossier);

        dossier.removeEtude(etudeSolvabiliteBack);
        assertThat(dossier.getEtudes()).doesNotContain(etudeSolvabiliteBack);
        assertThat(etudeSolvabiliteBack.getDossier()).isNull();

        dossier.etudes(new HashSet<>(Set.of(etudeSolvabiliteBack)));
        assertThat(dossier.getEtudes()).containsOnly(etudeSolvabiliteBack);
        assertThat(etudeSolvabiliteBack.getDossier()).isEqualTo(dossier);

        dossier.setEtudes(new HashSet<>());
        assertThat(dossier.getEtudes()).doesNotContain(etudeSolvabiliteBack);
        assertThat(etudeSolvabiliteBack.getDossier()).isNull();
    }

    @Test
    void penaliteTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        Penalite penaliteBack = getPenaliteRandomSampleGenerator();

        dossier.addPenalite(penaliteBack);
        assertThat(dossier.getPenalites()).containsOnly(penaliteBack);
        assertThat(penaliteBack.getDossier()).isEqualTo(dossier);

        dossier.removePenalite(penaliteBack);
        assertThat(dossier.getPenalites()).doesNotContain(penaliteBack);
        assertThat(penaliteBack.getDossier()).isNull();

        dossier.penalites(new HashSet<>(Set.of(penaliteBack)));
        assertThat(dossier.getPenalites()).containsOnly(penaliteBack);
        assertThat(penaliteBack.getDossier()).isEqualTo(dossier);

        dossier.setPenalites(new HashSet<>());
        assertThat(dossier.getPenalites()).doesNotContain(penaliteBack);
        assertThat(penaliteBack.getDossier()).isNull();
    }

    @Test
    void infosBancairesHistoTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        InfosBancairesHisto infosBancairesHistoBack = getInfosBancairesHistoRandomSampleGenerator();

        dossier.addInfosBancairesHisto(infosBancairesHistoBack);
        assertThat(dossier.getInfosBancairesHistos()).containsOnly(infosBancairesHistoBack);
        assertThat(infosBancairesHistoBack.getDossier()).isEqualTo(dossier);

        dossier.removeInfosBancairesHisto(infosBancairesHistoBack);
        assertThat(dossier.getInfosBancairesHistos()).doesNotContain(infosBancairesHistoBack);
        assertThat(infosBancairesHistoBack.getDossier()).isNull();

        dossier.infosBancairesHistos(new HashSet<>(Set.of(infosBancairesHistoBack)));
        assertThat(dossier.getInfosBancairesHistos()).containsOnly(infosBancairesHistoBack);
        assertThat(infosBancairesHistoBack.getDossier()).isEqualTo(dossier);

        dossier.setInfosBancairesHistos(new HashSet<>());
        assertThat(dossier.getInfosBancairesHistos()).doesNotContain(infosBancairesHistoBack);
        assertThat(infosBancairesHistoBack.getDossier()).isNull();
    }

    @Test
    void defaillanceTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        EtatDetteMois etatDetteMoisBack = getEtatDetteMoisRandomSampleGenerator();

        dossier.addDefaillance(etatDetteMoisBack);
        assertThat(dossier.getDefaillances()).containsOnly(etatDetteMoisBack);
        assertThat(etatDetteMoisBack.getDossier()).isEqualTo(dossier);

        dossier.removeDefaillance(etatDetteMoisBack);
        assertThat(dossier.getDefaillances()).doesNotContain(etatDetteMoisBack);
        assertThat(etatDetteMoisBack.getDossier()).isNull();

        dossier.defaillances(new HashSet<>(Set.of(etatDetteMoisBack)));
        assertThat(dossier.getDefaillances()).containsOnly(etatDetteMoisBack);
        assertThat(etatDetteMoisBack.getDossier()).isEqualTo(dossier);

        dossier.setDefaillances(new HashSet<>());
        assertThat(dossier.getDefaillances()).doesNotContain(etatDetteMoisBack);
        assertThat(etatDetteMoisBack.getDossier()).isNull();
    }

    @Test
    void debiteurTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        Personne personneBack = getPersonneRandomSampleGenerator();

        dossier.setDebiteur(personneBack);
        assertThat(dossier.getDebiteur()).isEqualTo(personneBack);

        dossier.debiteur(null);
        assertThat(dossier.getDebiteur()).isNull();
    }

    @Test
    void creancierTest() {
        Dossier dossier = getDossierRandomSampleGenerator();
        Personne personneBack = getPersonneRandomSampleGenerator();

        dossier.setCreancier(personneBack);
        assertThat(dossier.getCreancier()).isEqualTo(personneBack);

        dossier.creancier(null);
        assertThat(dossier.getCreancier()).isNull();
    }
}
