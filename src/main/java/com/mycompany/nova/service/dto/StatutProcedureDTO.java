package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.ProcedureMotif;
import com.mycompany.nova.domain.enumeration.ProcedureStatut;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.StatutProcedure} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class StatutProcedureDTO implements Serializable {

    private Long id;

    private ProcedureStatut statut;

    private ProcedureMotif motif;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private String commentaire;

    private String motifDetailCloPro;

    private Boolean flagIfEnCours;

    private Boolean flagEnvoiCourrier;

    private String cdAgent;

    private String userCreation;

    private LocalTime timeCreation;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private ProcedureDTO procedure;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProcedureStatut getStatut() {
        return statut;
    }

    public void setStatut(ProcedureStatut statut) {
        this.statut = statut;
    }

    public ProcedureMotif getMotif() {
        return motif;
    }

    public void setMotif(ProcedureMotif motif) {
        this.motif = motif;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getMotifDetailCloPro() {
        return motifDetailCloPro;
    }

    public void setMotifDetailCloPro(String motifDetailCloPro) {
        this.motifDetailCloPro = motifDetailCloPro;
    }

    public Boolean getFlagIfEnCours() {
        return flagIfEnCours;
    }

    public void setFlagIfEnCours(Boolean flagIfEnCours) {
        this.flagIfEnCours = flagIfEnCours;
    }

    public Boolean getFlagEnvoiCourrier() {
        return flagEnvoiCourrier;
    }

    public void setFlagEnvoiCourrier(Boolean flagEnvoiCourrier) {
        this.flagEnvoiCourrier = flagEnvoiCourrier;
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

    public ProcedureDTO getProcedure() {
        return procedure;
    }

    public void setProcedure(ProcedureDTO procedure) {
        this.procedure = procedure;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof StatutProcedureDTO)) {
            return false;
        }

        StatutProcedureDTO statutProcedureDTO = (StatutProcedureDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, statutProcedureDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "StatutProcedureDTO{" +
            "id=" + getId() +
            ", statut='" + getStatut() + "'" +
            ", motif='" + getMotif() + "'" +
            ", dateDebut='" + getDateDebut() + "'" +
            ", dateFin='" + getDateFin() + "'" +
            ", commentaire='" + getCommentaire() + "'" +
            ", motifDetailCloPro='" + getMotifDetailCloPro() + "'" +
            ", flagIfEnCours='" + getFlagIfEnCours() + "'" +
            ", flagEnvoiCourrier='" + getFlagEnvoiCourrier() + "'" +
            ", cdAgent='" + getCdAgent() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", procedure=" + getProcedure() +
            "}";
    }
}
