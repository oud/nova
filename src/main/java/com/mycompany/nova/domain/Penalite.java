package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.nova.domain.enumeration.CodeMotifAnnulationPenalite;
import com.mycompany.nova.domain.enumeration.CodeMotifRemisePenalite;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A Penalite.
 */
@Table("penalite")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Penalite implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("mt_implante")
    private BigDecimal mtImplante;

    @Column("mt_remise")
    private BigDecimal mtRemise;

    @Column("solde")
    private BigDecimal solde;

    @Column("dt_penalite")
    private LocalDate dtPenalite;

    @Column("dt_limite")
    private LocalDate dtLimite;

    @Column("dt_recours")
    private LocalDate dtRecours;

    @Column("motif_remise")
    private CodeMotifRemisePenalite motifRemise;

    @Column("commentaire_remise")
    private String commentaireRemise;

    @Column("dt_decision_remise")
    private LocalDate dtDecisionRemise;

    @Column("accord_remise")
    private Boolean accordRemise;

    @Column("dt_annulation")
    private LocalDate dtAnnulation;

    @Column("motif_annulation")
    private CodeMotifAnnulationPenalite motifAnnulation;

    @Column("commentaire_annulation")
    private String commentaireAnnulation;

    @Column("dt_annulation_remise")
    private LocalDate dtAnnulationRemise;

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

    public Penalite id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMtImplante() {
        return this.mtImplante;
    }

    public Penalite mtImplante(BigDecimal mtImplante) {
        this.setMtImplante(mtImplante);
        return this;
    }

    public void setMtImplante(BigDecimal mtImplante) {
        this.mtImplante = mtImplante != null ? mtImplante.stripTrailingZeros() : null;
    }

    public BigDecimal getMtRemise() {
        return this.mtRemise;
    }

    public Penalite mtRemise(BigDecimal mtRemise) {
        this.setMtRemise(mtRemise);
        return this;
    }

    public void setMtRemise(BigDecimal mtRemise) {
        this.mtRemise = mtRemise != null ? mtRemise.stripTrailingZeros() : null;
    }

    public BigDecimal getSolde() {
        return this.solde;
    }

    public Penalite solde(BigDecimal solde) {
        this.setSolde(solde);
        return this;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde != null ? solde.stripTrailingZeros() : null;
    }

    public LocalDate getDtPenalite() {
        return this.dtPenalite;
    }

    public Penalite dtPenalite(LocalDate dtPenalite) {
        this.setDtPenalite(dtPenalite);
        return this;
    }

    public void setDtPenalite(LocalDate dtPenalite) {
        this.dtPenalite = dtPenalite;
    }

    public LocalDate getDtLimite() {
        return this.dtLimite;
    }

    public Penalite dtLimite(LocalDate dtLimite) {
        this.setDtLimite(dtLimite);
        return this;
    }

    public void setDtLimite(LocalDate dtLimite) {
        this.dtLimite = dtLimite;
    }

    public LocalDate getDtRecours() {
        return this.dtRecours;
    }

    public Penalite dtRecours(LocalDate dtRecours) {
        this.setDtRecours(dtRecours);
        return this;
    }

    public void setDtRecours(LocalDate dtRecours) {
        this.dtRecours = dtRecours;
    }

    public CodeMotifRemisePenalite getMotifRemise() {
        return this.motifRemise;
    }

    public Penalite motifRemise(CodeMotifRemisePenalite motifRemise) {
        this.setMotifRemise(motifRemise);
        return this;
    }

    public void setMotifRemise(CodeMotifRemisePenalite motifRemise) {
        this.motifRemise = motifRemise;
    }

    public String getCommentaireRemise() {
        return this.commentaireRemise;
    }

    public Penalite commentaireRemise(String commentaireRemise) {
        this.setCommentaireRemise(commentaireRemise);
        return this;
    }

    public void setCommentaireRemise(String commentaireRemise) {
        this.commentaireRemise = commentaireRemise;
    }

    public LocalDate getDtDecisionRemise() {
        return this.dtDecisionRemise;
    }

    public Penalite dtDecisionRemise(LocalDate dtDecisionRemise) {
        this.setDtDecisionRemise(dtDecisionRemise);
        return this;
    }

    public void setDtDecisionRemise(LocalDate dtDecisionRemise) {
        this.dtDecisionRemise = dtDecisionRemise;
    }

    public Boolean getAccordRemise() {
        return this.accordRemise;
    }

    public Penalite accordRemise(Boolean accordRemise) {
        this.setAccordRemise(accordRemise);
        return this;
    }

    public void setAccordRemise(Boolean accordRemise) {
        this.accordRemise = accordRemise;
    }

    public LocalDate getDtAnnulation() {
        return this.dtAnnulation;
    }

    public Penalite dtAnnulation(LocalDate dtAnnulation) {
        this.setDtAnnulation(dtAnnulation);
        return this;
    }

    public void setDtAnnulation(LocalDate dtAnnulation) {
        this.dtAnnulation = dtAnnulation;
    }

    public CodeMotifAnnulationPenalite getMotifAnnulation() {
        return this.motifAnnulation;
    }

    public Penalite motifAnnulation(CodeMotifAnnulationPenalite motifAnnulation) {
        this.setMotifAnnulation(motifAnnulation);
        return this;
    }

    public void setMotifAnnulation(CodeMotifAnnulationPenalite motifAnnulation) {
        this.motifAnnulation = motifAnnulation;
    }

    public String getCommentaireAnnulation() {
        return this.commentaireAnnulation;
    }

    public Penalite commentaireAnnulation(String commentaireAnnulation) {
        this.setCommentaireAnnulation(commentaireAnnulation);
        return this;
    }

    public void setCommentaireAnnulation(String commentaireAnnulation) {
        this.commentaireAnnulation = commentaireAnnulation;
    }

    public LocalDate getDtAnnulationRemise() {
        return this.dtAnnulationRemise;
    }

    public Penalite dtAnnulationRemise(LocalDate dtAnnulationRemise) {
        this.setDtAnnulationRemise(dtAnnulationRemise);
        return this;
    }

    public void setDtAnnulationRemise(LocalDate dtAnnulationRemise) {
        this.dtAnnulationRemise = dtAnnulationRemise;
    }

    public String getCdAgent() {
        return this.cdAgent;
    }

    public Penalite cdAgent(String cdAgent) {
        this.setCdAgent(cdAgent);
        return this;
    }

    public void setCdAgent(String cdAgent) {
        this.cdAgent = cdAgent;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public Penalite userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public Penalite timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public Penalite userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public Penalite timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public Penalite numMaj(Integer numMaj) {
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

    public Penalite dossier(Dossier dossier) {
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
        if (!(o instanceof Penalite)) {
            return false;
        }
        return getId() != null && getId().equals(((Penalite) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Penalite{" +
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
            "}";
    }
}
