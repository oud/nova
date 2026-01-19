package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.DossierStatut;
import com.mycompany.nova.domain.enumeration.StatutDossierMotif;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.StatutDossier} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class StatutDossierDTO implements Serializable {

    private Long id;

    private LocalTime dateDebut;

    private LocalTime dateFin;

    private DossierStatut codeStatut;

    private StatutDossierMotif motif;

    private String cdAgent;

    private String userCreation;

    private LocalTime timeCreation;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private DossierDTO dossier;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalTime dateFin) {
        this.dateFin = dateFin;
    }

    public DossierStatut getCodeStatut() {
        return codeStatut;
    }

    public void setCodeStatut(DossierStatut codeStatut) {
        this.codeStatut = codeStatut;
    }

    public StatutDossierMotif getMotif() {
        return motif;
    }

    public void setMotif(StatutDossierMotif motif) {
        this.motif = motif;
    }

    public String getCdAgent() {
        return cdAgent;
    }

    public void setCdAgent(String cdAgent) {
        this.cdAgent = cdAgent;
    }

    public String getUserCreation() {
        return userCreation;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return timeCreation;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public String getUserMaj() {
        return userMaj;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return timeMaj;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return numMaj;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public DossierDTO getDossier() {
        return dossier;
    }

    public void setDossier(DossierDTO dossier) {
        this.dossier = dossier;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof StatutDossierDTO)) {
            return false;
        }

        StatutDossierDTO statutDossierDTO = (StatutDossierDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, statutDossierDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "StatutDossierDTO{" +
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
            ", dossier=" + getDossier() +
            "}";
    }
}
