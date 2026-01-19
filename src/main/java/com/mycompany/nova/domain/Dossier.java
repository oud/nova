package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A Dossier.
 */
@Table("dossier")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Dossier implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("num_dossier_nor")
    private String numDossierNor;

    @Column("numero_dossier_gaia")
    private String numeroDossierGAIA;

    @Column("identifiant_gaia")
    private Long identifiantGAIA;

    @Column("date_reception_nor")
    private LocalDate dateReceptionNor;

    @Column("date_creation")
    private LocalDate dateCreation;

    @Column("date_traitement")
    private LocalDate dateTraitement;

    @Column("validation_date_nor")
    private LocalTime validationDateNor;

    @Column("code_orga")
    private String codeOrga;

    @Column("dos_verrou")
    private String dosVerrou;

    @Column("date_verrou")
    private LocalDate dateVerrou;

    @Column("dos_en_attente")
    private String dosEnAttente;

    @Column("attente_pa")
    private Boolean attentePA;

    @Column("te_retroactif")
    private Boolean teRetroactif;

    @Column("cd_agent")
    private String cdAgent;

    @Column("user_creation")
    private String userCreation;

    @Column("time_creation")
    private LocalTime timeCreation;

    @Column("user_maj")
    private String userMaj;

    @Column("time_maj")
    private LocalTime timeMaj;

    @Column("num_maj")
    private Integer numMaj;

    @org.springframework.data.annotation.Transient
    private Verification verification;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "dossier" }, allowSetters = true)
    private Set<TitreExecutoire> titreExecs = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "dossier" }, allowSetters = true)
    private Set<StatutDossier> statuts = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "statuts", "echeanciers", "modePaiements", "dossier" }, allowSetters = true)
    private Set<Procedure> procedures = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "dossier" }, allowSetters = true)
    private Set<CibleDossierJour> cibles = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "mois", "dossier" }, allowSetters = true)
    private Set<EtudeSolvabilite> etudes = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "dossier" }, allowSetters = true)
    private Set<Penalite> penalites = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "dossier", "personne" }, allowSetters = true)
    private Set<InfosBancairesHisto> infosBancairesHistos = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "echeancier", "dossier" }, allowSetters = true)
    private Set<EtatDetteMois> defaillances = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "infosBancaires" }, allowSetters = true)
    private Personne debiteur;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "infosBancaires" }, allowSetters = true)
    private Personne creancier;

    @Column("verification_id")
    private Long verificationId;

    @Column("debiteur_id")
    private Long debiteurId;

    @Column("creancier_id")
    private Long creancierId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Dossier id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumDossierNor() {
        return this.numDossierNor;
    }

    public Dossier numDossierNor(String numDossierNor) {
        this.setNumDossierNor(numDossierNor);
        return this;
    }

    public void setNumDossierNor(String numDossierNor) {
        this.numDossierNor = numDossierNor;
    }

    public String getNumeroDossierGAIA() {
        return this.numeroDossierGAIA;
    }

    public Dossier numeroDossierGAIA(String numeroDossierGAIA) {
        this.setNumeroDossierGAIA(numeroDossierGAIA);
        return this;
    }

    public void setNumeroDossierGAIA(String numeroDossierGAIA) {
        this.numeroDossierGAIA = numeroDossierGAIA;
    }

    public Long getIdentifiantGAIA() {
        return this.identifiantGAIA;
    }

    public Dossier identifiantGAIA(Long identifiantGAIA) {
        this.setIdentifiantGAIA(identifiantGAIA);
        return this;
    }

    public void setIdentifiantGAIA(Long identifiantGAIA) {
        this.identifiantGAIA = identifiantGAIA;
    }

    public LocalDate getDateReceptionNor() {
        return this.dateReceptionNor;
    }

    public Dossier dateReceptionNor(LocalDate dateReceptionNor) {
        this.setDateReceptionNor(dateReceptionNor);
        return this;
    }

    public void setDateReceptionNor(LocalDate dateReceptionNor) {
        this.dateReceptionNor = dateReceptionNor;
    }

    public LocalDate getDateCreation() {
        return this.dateCreation;
    }

    public Dossier dateCreation(LocalDate dateCreation) {
        this.setDateCreation(dateCreation);
        return this;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDate getDateTraitement() {
        return this.dateTraitement;
    }

    public Dossier dateTraitement(LocalDate dateTraitement) {
        this.setDateTraitement(dateTraitement);
        return this;
    }

    public void setDateTraitement(LocalDate dateTraitement) {
        this.dateTraitement = dateTraitement;
    }

    public LocalTime getValidationDateNor() {
        return this.validationDateNor;
    }

    public Dossier validationDateNor(LocalTime validationDateNor) {
        this.setValidationDateNor(validationDateNor);
        return this;
    }

    public void setValidationDateNor(LocalTime validationDateNor) {
        this.validationDateNor = validationDateNor;
    }

    public String getCodeOrga() {
        return this.codeOrga;
    }

    public Dossier codeOrga(String codeOrga) {
        this.setCodeOrga(codeOrga);
        return this;
    }

    public void setCodeOrga(String codeOrga) {
        this.codeOrga = codeOrga;
    }

    public String getDosVerrou() {
        return this.dosVerrou;
    }

    public Dossier dosVerrou(String dosVerrou) {
        this.setDosVerrou(dosVerrou);
        return this;
    }

    public void setDosVerrou(String dosVerrou) {
        this.dosVerrou = dosVerrou;
    }

    public LocalDate getDateVerrou() {
        return this.dateVerrou;
    }

    public Dossier dateVerrou(LocalDate dateVerrou) {
        this.setDateVerrou(dateVerrou);
        return this;
    }

    public void setDateVerrou(LocalDate dateVerrou) {
        this.dateVerrou = dateVerrou;
    }

    public String getDosEnAttente() {
        return this.dosEnAttente;
    }

    public Dossier dosEnAttente(String dosEnAttente) {
        this.setDosEnAttente(dosEnAttente);
        return this;
    }

    public void setDosEnAttente(String dosEnAttente) {
        this.dosEnAttente = dosEnAttente;
    }

    public Boolean getAttentePA() {
        return this.attentePA;
    }

    public Dossier attentePA(Boolean attentePA) {
        this.setAttentePA(attentePA);
        return this;
    }

    public void setAttentePA(Boolean attentePA) {
        this.attentePA = attentePA;
    }

    public Boolean getTeRetroactif() {
        return this.teRetroactif;
    }

    public Dossier teRetroactif(Boolean teRetroactif) {
        this.setTeRetroactif(teRetroactif);
        return this;
    }

    public void setTeRetroactif(Boolean teRetroactif) {
        this.teRetroactif = teRetroactif;
    }

    public String getCdAgent() {
        return this.cdAgent;
    }

    public Dossier cdAgent(String cdAgent) {
        this.setCdAgent(cdAgent);
        return this;
    }

    public void setCdAgent(String cdAgent) {
        this.cdAgent = cdAgent;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public Dossier userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public Dossier timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public Dossier userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public Dossier timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public Dossier numMaj(Integer numMaj) {
        this.setNumMaj(numMaj);
        return this;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public Verification getVerification() {
        return this.verification;
    }

    public void setVerification(Verification verification) {
        this.verification = verification;
        this.verificationId = verification != null ? verification.getId() : null;
    }

    public Dossier verification(Verification verification) {
        this.setVerification(verification);
        return this;
    }

    public Set<TitreExecutoire> getTitreExecs() {
        return this.titreExecs;
    }

    public void setTitreExecs(Set<TitreExecutoire> titreExecutoires) {
        if (this.titreExecs != null) {
            this.titreExecs.forEach(i -> i.setDossier(null));
        }
        if (titreExecutoires != null) {
            titreExecutoires.forEach(i -> i.setDossier(this));
        }
        this.titreExecs = titreExecutoires;
    }

    public Dossier titreExecs(Set<TitreExecutoire> titreExecutoires) {
        this.setTitreExecs(titreExecutoires);
        return this;
    }

    public Dossier addTitreExec(TitreExecutoire titreExecutoire) {
        this.titreExecs.add(titreExecutoire);
        titreExecutoire.setDossier(this);
        return this;
    }

    public Dossier removeTitreExec(TitreExecutoire titreExecutoire) {
        this.titreExecs.remove(titreExecutoire);
        titreExecutoire.setDossier(null);
        return this;
    }

    public Set<StatutDossier> getStatuts() {
        return this.statuts;
    }

    public void setStatuts(Set<StatutDossier> statutDossiers) {
        if (this.statuts != null) {
            this.statuts.forEach(i -> i.setDossier(null));
        }
        if (statutDossiers != null) {
            statutDossiers.forEach(i -> i.setDossier(this));
        }
        this.statuts = statutDossiers;
    }

    public Dossier statuts(Set<StatutDossier> statutDossiers) {
        this.setStatuts(statutDossiers);
        return this;
    }

    public Dossier addStatut(StatutDossier statutDossier) {
        this.statuts.add(statutDossier);
        statutDossier.setDossier(this);
        return this;
    }

    public Dossier removeStatut(StatutDossier statutDossier) {
        this.statuts.remove(statutDossier);
        statutDossier.setDossier(null);
        return this;
    }

    public Set<Procedure> getProcedures() {
        return this.procedures;
    }

    public void setProcedures(Set<Procedure> procedures) {
        if (this.procedures != null) {
            this.procedures.forEach(i -> i.setDossier(null));
        }
        if (procedures != null) {
            procedures.forEach(i -> i.setDossier(this));
        }
        this.procedures = procedures;
    }

    public Dossier procedures(Set<Procedure> procedures) {
        this.setProcedures(procedures);
        return this;
    }

    public Dossier addProcedure(Procedure procedure) {
        this.procedures.add(procedure);
        procedure.setDossier(this);
        return this;
    }

    public Dossier removeProcedure(Procedure procedure) {
        this.procedures.remove(procedure);
        procedure.setDossier(null);
        return this;
    }

    public Set<CibleDossierJour> getCibles() {
        return this.cibles;
    }

    public void setCibles(Set<CibleDossierJour> cibleDossierJours) {
        if (this.cibles != null) {
            this.cibles.forEach(i -> i.setDossier(null));
        }
        if (cibleDossierJours != null) {
            cibleDossierJours.forEach(i -> i.setDossier(this));
        }
        this.cibles = cibleDossierJours;
    }

    public Dossier cibles(Set<CibleDossierJour> cibleDossierJours) {
        this.setCibles(cibleDossierJours);
        return this;
    }

    public Dossier addCible(CibleDossierJour cibleDossierJour) {
        this.cibles.add(cibleDossierJour);
        cibleDossierJour.setDossier(this);
        return this;
    }

    public Dossier removeCible(CibleDossierJour cibleDossierJour) {
        this.cibles.remove(cibleDossierJour);
        cibleDossierJour.setDossier(null);
        return this;
    }

    public Set<EtudeSolvabilite> getEtudes() {
        return this.etudes;
    }

    public void setEtudes(Set<EtudeSolvabilite> etudeSolvabilites) {
        if (this.etudes != null) {
            this.etudes.forEach(i -> i.setDossier(null));
        }
        if (etudeSolvabilites != null) {
            etudeSolvabilites.forEach(i -> i.setDossier(this));
        }
        this.etudes = etudeSolvabilites;
    }

    public Dossier etudes(Set<EtudeSolvabilite> etudeSolvabilites) {
        this.setEtudes(etudeSolvabilites);
        return this;
    }

    public Dossier addEtude(EtudeSolvabilite etudeSolvabilite) {
        this.etudes.add(etudeSolvabilite);
        etudeSolvabilite.setDossier(this);
        return this;
    }

    public Dossier removeEtude(EtudeSolvabilite etudeSolvabilite) {
        this.etudes.remove(etudeSolvabilite);
        etudeSolvabilite.setDossier(null);
        return this;
    }

    public Set<Penalite> getPenalites() {
        return this.penalites;
    }

    public void setPenalites(Set<Penalite> penalites) {
        if (this.penalites != null) {
            this.penalites.forEach(i -> i.setDossier(null));
        }
        if (penalites != null) {
            penalites.forEach(i -> i.setDossier(this));
        }
        this.penalites = penalites;
    }

    public Dossier penalites(Set<Penalite> penalites) {
        this.setPenalites(penalites);
        return this;
    }

    public Dossier addPenalite(Penalite penalite) {
        this.penalites.add(penalite);
        penalite.setDossier(this);
        return this;
    }

    public Dossier removePenalite(Penalite penalite) {
        this.penalites.remove(penalite);
        penalite.setDossier(null);
        return this;
    }

    public Set<InfosBancairesHisto> getInfosBancairesHistos() {
        return this.infosBancairesHistos;
    }

    public void setInfosBancairesHistos(Set<InfosBancairesHisto> infosBancairesHistos) {
        if (this.infosBancairesHistos != null) {
            this.infosBancairesHistos.forEach(i -> i.setDossier(null));
        }
        if (infosBancairesHistos != null) {
            infosBancairesHistos.forEach(i -> i.setDossier(this));
        }
        this.infosBancairesHistos = infosBancairesHistos;
    }

    public Dossier infosBancairesHistos(Set<InfosBancairesHisto> infosBancairesHistos) {
        this.setInfosBancairesHistos(infosBancairesHistos);
        return this;
    }

    public Dossier addInfosBancairesHisto(InfosBancairesHisto infosBancairesHisto) {
        this.infosBancairesHistos.add(infosBancairesHisto);
        infosBancairesHisto.setDossier(this);
        return this;
    }

    public Dossier removeInfosBancairesHisto(InfosBancairesHisto infosBancairesHisto) {
        this.infosBancairesHistos.remove(infosBancairesHisto);
        infosBancairesHisto.setDossier(null);
        return this;
    }

    public Set<EtatDetteMois> getDefaillances() {
        return this.defaillances;
    }

    public void setDefaillances(Set<EtatDetteMois> etatDetteMois) {
        if (this.defaillances != null) {
            this.defaillances.forEach(i -> i.setDossier(null));
        }
        if (etatDetteMois != null) {
            etatDetteMois.forEach(i -> i.setDossier(this));
        }
        this.defaillances = etatDetteMois;
    }

    public Dossier defaillances(Set<EtatDetteMois> etatDetteMois) {
        this.setDefaillances(etatDetteMois);
        return this;
    }

    public Dossier addDefaillance(EtatDetteMois etatDetteMois) {
        this.defaillances.add(etatDetteMois);
        etatDetteMois.setDossier(this);
        return this;
    }

    public Dossier removeDefaillance(EtatDetteMois etatDetteMois) {
        this.defaillances.remove(etatDetteMois);
        etatDetteMois.setDossier(null);
        return this;
    }

    public Personne getDebiteur() {
        return this.debiteur;
    }

    public void setDebiteur(Personne personne) {
        this.debiteur = personne;
        this.debiteurId = personne != null ? personne.getId() : null;
    }

    public Dossier debiteur(Personne personne) {
        this.setDebiteur(personne);
        return this;
    }

    public Personne getCreancier() {
        return this.creancier;
    }

    public void setCreancier(Personne personne) {
        this.creancier = personne;
        this.creancierId = personne != null ? personne.getId() : null;
    }

    public Dossier creancier(Personne personne) {
        this.setCreancier(personne);
        return this;
    }

    public Long getVerificationId() {
        return this.verificationId;
    }

    public void setVerificationId(Long verification) {
        this.verificationId = verification;
    }

    public Long getDebiteurId() {
        return this.debiteurId;
    }

    public void setDebiteurId(Long personne) {
        this.debiteurId = personne;
    }

    public Long getCreancierId() {
        return this.creancierId;
    }

    public void setCreancierId(Long personne) {
        this.creancierId = personne;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Dossier)) {
            return false;
        }
        return getId() != null && getId().equals(((Dossier) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Dossier{" +
            "id=" + getId() +
            ", numDossierNor='" + getNumDossierNor() + "'" +
            ", numeroDossierGAIA='" + getNumeroDossierGAIA() + "'" +
            ", identifiantGAIA=" + getIdentifiantGAIA() +
            ", dateReceptionNor='" + getDateReceptionNor() + "'" +
            ", dateCreation='" + getDateCreation() + "'" +
            ", dateTraitement='" + getDateTraitement() + "'" +
            ", validationDateNor='" + getValidationDateNor() + "'" +
            ", codeOrga='" + getCodeOrga() + "'" +
            ", dosVerrou='" + getDosVerrou() + "'" +
            ", dateVerrou='" + getDateVerrou() + "'" +
            ", dosEnAttente='" + getDosEnAttente() + "'" +
            ", attentePA='" + getAttentePA() + "'" +
            ", teRetroactif='" + getTeRetroactif() + "'" +
            ", cdAgent='" + getCdAgent() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            "}";
    }
}
