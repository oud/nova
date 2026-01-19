package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.CodeMotifAnnulationPenalite;
import com.mycompany.nova.domain.enumeration.CodeMotifRemisePenalite;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.Penalite} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PenaliteDTO implements Serializable {

    private Long id;

    private BigDecimal mtImplante;

    private BigDecimal mtRemise;

    private BigDecimal solde;

    private LocalDate dtPenalite;

    private LocalDate dtLimite;

    private LocalDate dtRecours;

    private CodeMotifRemisePenalite motifRemise;

    private String commentaireRemise;

    private LocalDate dtDecisionRemise;

    private Boolean accordRemise;

    private LocalDate dtAnnulation;

    private CodeMotifAnnulationPenalite motifAnnulation;

    private String commentaireAnnulation;

    private LocalDate dtAnnulationRemise;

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

    public BigDecimal getMtImplante() {
        return mtImplante;
    }

    public void setMtImplante(BigDecimal mtImplante) {
        this.mtImplante = mtImplante;
    }

    public BigDecimal getMtRemise() {
        return mtRemise;
    }

    public void setMtRemise(BigDecimal mtRemise) {
        this.mtRemise = mtRemise;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }

    public LocalDate getDtPenalite() {
        return dtPenalite;
    }

    public void setDtPenalite(LocalDate dtPenalite) {
        this.dtPenalite = dtPenalite;
    }

    public LocalDate getDtLimite() {
        return dtLimite;
    }

    public void setDtLimite(LocalDate dtLimite) {
        this.dtLimite = dtLimite;
    }

    public LocalDate getDtRecours() {
        return dtRecours;
    }

    public void setDtRecours(LocalDate dtRecours) {
        this.dtRecours = dtRecours;
    }

    public CodeMotifRemisePenalite getMotifRemise() {
        return motifRemise;
    }

    public void setMotifRemise(CodeMotifRemisePenalite motifRemise) {
        this.motifRemise = motifRemise;
    }

    public String getCommentaireRemise() {
        return commentaireRemise;
    }

    public void setCommentaireRemise(String commentaireRemise) {
        this.commentaireRemise = commentaireRemise;
    }

    public LocalDate getDtDecisionRemise() {
        return dtDecisionRemise;
    }

    public void setDtDecisionRemise(LocalDate dtDecisionRemise) {
        this.dtDecisionRemise = dtDecisionRemise;
    }

    public Boolean getAccordRemise() {
        return accordRemise;
    }

    public void setAccordRemise(Boolean accordRemise) {
        this.accordRemise = accordRemise;
    }

    public LocalDate getDtAnnulation() {
        return dtAnnulation;
    }

    public void setDtAnnulation(LocalDate dtAnnulation) {
        this.dtAnnulation = dtAnnulation;
    }

    public CodeMotifAnnulationPenalite getMotifAnnulation() {
        return motifAnnulation;
    }

    public void setMotifAnnulation(CodeMotifAnnulationPenalite motifAnnulation) {
        this.motifAnnulation = motifAnnulation;
    }

    public String getCommentaireAnnulation() {
        return commentaireAnnulation;
    }

    public void setCommentaireAnnulation(String commentaireAnnulation) {
        this.commentaireAnnulation = commentaireAnnulation;
    }

    public LocalDate getDtAnnulationRemise() {
        return dtAnnulationRemise;
    }

    public void setDtAnnulationRemise(LocalDate dtAnnulationRemise) {
        this.dtAnnulationRemise = dtAnnulationRemise;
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
        if (!(o instanceof PenaliteDTO)) {
            return false;
        }

        PenaliteDTO penaliteDTO = (PenaliteDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, penaliteDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PenaliteDTO{" +
            "id=" + getId() +
            ", mtImplante=" + getMtImplante() +
            ", mtRemise=" + getMtRemise() +
            ", solde=" + getSolde() +
            ", dtPenalite='" + getDtPenalite() + "'" +
            ", dtLimite='" + getDtLimite() + "'" +
            ", dtRecours='" + getDtRecours() + "'" +
            ", motifRemise='" + getMotifRemise() + "'" +
            ", commentaireRemise='" + getCommentaireRemise() + "'" +
            ", dtDecisionRemise='" + getDtDecisionRemise() + "'" +
            ", accordRemise='" + getAccordRemise() + "'" +
            ", dtAnnulation='" + getDtAnnulation() + "'" +
            ", motifAnnulation='" + getMotifAnnulation() + "'" +
            ", commentaireAnnulation='" + getCommentaireAnnulation() + "'" +
            ", dtAnnulationRemise='" + getDtAnnulationRemise() + "'" +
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
