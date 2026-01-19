package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.nova.domain.enumeration.ProcedureNature;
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
 * A Procedure.
 */
@Table("procedure")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Procedure implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("rang")
    private Integer rang;

    @Column("nature")
    private ProcedureNature nature;

    @Column("date_init")
    private LocalDate dateInit;

    @Column("date_susp")
    private LocalDate dateSusp;

    @Column("date_cloture")
    private LocalDate dateCloture;

    @Column("user_maj")
    private String userMaj;

    @Column("time_maj")
    private LocalTime timeMaj;

    @Column("num_maj")
    private Integer numMaj;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "procedure" }, allowSetters = true)
    private Set<StatutProcedure> statuts = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "penalite", "etude", "procedure" }, allowSetters = true)
    private Set<Echeancier> echeanciers = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "dossier", "procedure" }, allowSetters = true)
    private Set<ModePaiement> modePaiements = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(
        value = {
            "verification",
            "titreExecs",
            "statuts",
            "procedures",
            "cibles",
            "etudes",
            "penalites",
            "infosBancairesHistos",
            "defaillances",
            "debiteur",
            "creancier",
        },
        allowSetters = true
    )
    private Dossier dossier;

    @Column("dossier_id")
    private Long dossierId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Procedure id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRang() {
        return this.rang;
    }

    public Procedure rang(Integer rang) {
        this.setRang(rang);
        return this;
    }

    public void setRang(Integer rang) {
        this.rang = rang;
    }

    public ProcedureNature getNature() {
        return this.nature;
    }

    public Procedure nature(ProcedureNature nature) {
        this.setNature(nature);
        return this;
    }

    public void setNature(ProcedureNature nature) {
        this.nature = nature;
    }

    public LocalDate getDateInit() {
        return this.dateInit;
    }

    public Procedure dateInit(LocalDate dateInit) {
        this.setDateInit(dateInit);
        return this;
    }

    public void setDateInit(LocalDate dateInit) {
        this.dateInit = dateInit;
    }

    public LocalDate getDateSusp() {
        return this.dateSusp;
    }

    public Procedure dateSusp(LocalDate dateSusp) {
        this.setDateSusp(dateSusp);
        return this;
    }

    public void setDateSusp(LocalDate dateSusp) {
        this.dateSusp = dateSusp;
    }

    public LocalDate getDateCloture() {
        return this.dateCloture;
    }

    public Procedure dateCloture(LocalDate dateCloture) {
        this.setDateCloture(dateCloture);
        return this;
    }

    public void setDateCloture(LocalDate dateCloture) {
        this.dateCloture = dateCloture;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public Procedure userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public Procedure timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public Procedure numMaj(Integer numMaj) {
        this.setNumMaj(numMaj);
        return this;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public Set<StatutProcedure> getStatuts() {
        return this.statuts;
    }

    public void setStatuts(Set<StatutProcedure> statutProcedures) {
        if (this.statuts != null) {
            this.statuts.forEach(i -> i.setProcedure(null));
        }
        if (statutProcedures != null) {
            statutProcedures.forEach(i -> i.setProcedure(this));
        }
        this.statuts = statutProcedures;
    }

    public Procedure statuts(Set<StatutProcedure> statutProcedures) {
        this.setStatuts(statutProcedures);
        return this;
    }

    public Procedure addStatut(StatutProcedure statutProcedure) {
        this.statuts.add(statutProcedure);
        statutProcedure.setProcedure(this);
        return this;
    }

    public Procedure removeStatut(StatutProcedure statutProcedure) {
        this.statuts.remove(statutProcedure);
        statutProcedure.setProcedure(null);
        return this;
    }

    public Set<Echeancier> getEcheanciers() {
        return this.echeanciers;
    }

    public void setEcheanciers(Set<Echeancier> echeanciers) {
        if (this.echeanciers != null) {
            this.echeanciers.forEach(i -> i.setProcedure(null));
        }
        if (echeanciers != null) {
            echeanciers.forEach(i -> i.setProcedure(this));
        }
        this.echeanciers = echeanciers;
    }

    public Procedure echeanciers(Set<Echeancier> echeanciers) {
        this.setEcheanciers(echeanciers);
        return this;
    }

    public Procedure addEcheancier(Echeancier echeancier) {
        this.echeanciers.add(echeancier);
        echeancier.setProcedure(this);
        return this;
    }

    public Procedure removeEcheancier(Echeancier echeancier) {
        this.echeanciers.remove(echeancier);
        echeancier.setProcedure(null);
        return this;
    }

    public Set<ModePaiement> getModePaiements() {
        return this.modePaiements;
    }

    public void setModePaiements(Set<ModePaiement> modePaiements) {
        if (this.modePaiements != null) {
            this.modePaiements.forEach(i -> i.setProcedure(null));
        }
        if (modePaiements != null) {
            modePaiements.forEach(i -> i.setProcedure(this));
        }
        this.modePaiements = modePaiements;
    }

    public Procedure modePaiements(Set<ModePaiement> modePaiements) {
        this.setModePaiements(modePaiements);
        return this;
    }

    public Procedure addModePaiement(ModePaiement modePaiement) {
        this.modePaiements.add(modePaiement);
        modePaiement.setProcedure(this);
        return this;
    }

    public Procedure removeModePaiement(ModePaiement modePaiement) {
        this.modePaiements.remove(modePaiement);
        modePaiement.setProcedure(null);
        return this;
    }

    public Dossier getDossier() {
        return this.dossier;
    }

    public void setDossier(Dossier dossier) {
        this.dossier = dossier;
        this.dossierId = dossier != null ? dossier.getId() : null;
    }

    public Procedure dossier(Dossier dossier) {
        this.setDossier(dossier);
        return this;
    }

    public Long getDossierId() {
        return this.dossierId;
    }

    public void setDossierId(Long dossier) {
        this.dossierId = dossier;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Procedure)) {
            return false;
        }
        return getId() != null && getId().equals(((Procedure) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Procedure{" +
            "id=" + getId() +
            ", rang=" + getRang() +
            ", nature='" + getNature() + "'" +
            ", dateInit='" + getDateInit() + "'" +
            ", dateSusp='" + getDateSusp() + "'" +
            ", dateCloture='" + getDateCloture() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            "}";
    }
}
