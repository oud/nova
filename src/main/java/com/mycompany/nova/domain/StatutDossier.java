package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.nova.domain.enumeration.DossierStatut;
import com.mycompany.nova.domain.enumeration.StatutDossierMotif;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A StatutDossier.
 */
@Table("statut_dossier")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class StatutDossier implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("date_debut")
    private LocalTime dateDebut;

    @Column("date_fin")
    private LocalTime dateFin;

    @Column("code_statut")
    private DossierStatut codeStatut;

    @Column("motif")
    private StatutDossierMotif motif;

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

    public StatutDossier id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalTime getDateDebut() {
        return this.dateDebut;
    }

    public StatutDossier dateDebut(LocalTime dateDebut) {
        this.setDateDebut(dateDebut);
        return this;
    }

    public void setDateDebut(LocalTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalTime getDateFin() {
        return this.dateFin;
    }

    public StatutDossier dateFin(LocalTime dateFin) {
        this.setDateFin(dateFin);
        return this;
    }

    public void setDateFin(LocalTime dateFin) {
        this.dateFin = dateFin;
    }

    public DossierStatut getCodeStatut() {
        return this.codeStatut;
    }

    public StatutDossier codeStatut(DossierStatut codeStatut) {
        this.setCodeStatut(codeStatut);
        return this;
    }

    public void setCodeStatut(DossierStatut codeStatut) {
        this.codeStatut = codeStatut;
    }

    public StatutDossierMotif getMotif() {
        return this.motif;
    }

    public StatutDossier motif(StatutDossierMotif motif) {
        this.setMotif(motif);
        return this;
    }

    public void setMotif(StatutDossierMotif motif) {
        this.motif = motif;
    }

    public String getCdAgent() {
        return this.cdAgent;
    }

    public StatutDossier cdAgent(String cdAgent) {
        this.setCdAgent(cdAgent);
        return this;
    }

    public void setCdAgent(String cdAgent) {
        this.cdAgent = cdAgent;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public StatutDossier userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public StatutDossier timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public StatutDossier userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public StatutDossier timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public StatutDossier numMaj(Integer numMaj) {
        this.setNumMaj(numMaj);
        return this;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public Dossier getDossier() {
        return this.dossier;
    }

    public void setDossier(Dossier dossier) {
        this.dossier = dossier;
        this.dossierId = dossier != null ? dossier.getId() : null;
    }

    public StatutDossier dossier(Dossier dossier) {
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
        if (!(o instanceof StatutDossier)) {
            return false;
        }
        return getId() != null && getId().equals(((StatutDossier) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "StatutDossier{" +
            "id=" + getId() +
            ", dateDebut='" + getDateDebut() + "'" +
            ", dateFin='" + getDateFin() + "'" +
            ", codeStatut='" + getCodeStatut() + "'" +
            ", motif='" + getMotif() + "'" +
            ", cdAgent='" + getCdAgent() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            "}";
    }
}
