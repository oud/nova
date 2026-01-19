package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.nova.domain.enumeration.ProcedureMotif;
import com.mycompany.nova.domain.enumeration.ProcedureStatut;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A StatutProcedure.
 */
@Table("statut_procedure")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class StatutProcedure implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("statut")
    private ProcedureStatut statut;

    @Column("motif")
    private ProcedureMotif motif;

    @Column("date_debut")
    private LocalDate dateDebut;

    @Column("date_fin")
    private LocalDate dateFin;

    @Column("commentaire")
    private String commentaire;

    @Column("motif_detail_clo_pro")
    private String motifDetailCloPro;

    @Column("flag_if_en_cours")
    private Boolean flagIfEnCours;

    @Column("flag_envoi_courrier")
    private Boolean flagEnvoiCourrier;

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
    @JsonIgnoreProperties(value = { "statuts", "echeanciers", "modePaiements", "dossier" }, allowSetters = true)
    private Procedure procedure;

    @Column("procedure_id")
    private Long procedureId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public StatutProcedure id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProcedureStatut getStatut() {
        return this.statut;
    }

    public StatutProcedure statut(ProcedureStatut statut) {
        this.setStatut(statut);
        return this;
    }

    public void setStatut(ProcedureStatut statut) {
        this.statut = statut;
    }

    public ProcedureMotif getMotif() {
        return this.motif;
    }

    public StatutProcedure motif(ProcedureMotif motif) {
        this.setMotif(motif);
        return this;
    }

    public void setMotif(ProcedureMotif motif) {
        this.motif = motif;
    }

    public LocalDate getDateDebut() {
        return this.dateDebut;
    }

    public StatutProcedure dateDebut(LocalDate dateDebut) {
        this.setDateDebut(dateDebut);
        return this;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return this.dateFin;
    }

    public StatutProcedure dateFin(LocalDate dateFin) {
        this.setDateFin(dateFin);
        return this;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getCommentaire() {
        return this.commentaire;
    }

    public StatutProcedure commentaire(String commentaire) {
        this.setCommentaire(commentaire);
        return this;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getMotifDetailCloPro() {
        return this.motifDetailCloPro;
    }

    public StatutProcedure motifDetailCloPro(String motifDetailCloPro) {
        this.setMotifDetailCloPro(motifDetailCloPro);
        return this;
    }

    public void setMotifDetailCloPro(String motifDetailCloPro) {
        this.motifDetailCloPro = motifDetailCloPro;
    }

    public Boolean getFlagIfEnCours() {
        return this.flagIfEnCours;
    }

    public StatutProcedure flagIfEnCours(Boolean flagIfEnCours) {
        this.setFlagIfEnCours(flagIfEnCours);
        return this;
    }

    public void setFlagIfEnCours(Boolean flagIfEnCours) {
        this.flagIfEnCours = flagIfEnCours;
    }

    public Boolean getFlagEnvoiCourrier() {
        return this.flagEnvoiCourrier;
    }

    public StatutProcedure flagEnvoiCourrier(Boolean flagEnvoiCourrier) {
        this.setFlagEnvoiCourrier(flagEnvoiCourrier);
        return this;
    }

    public void setFlagEnvoiCourrier(Boolean flagEnvoiCourrier) {
        this.flagEnvoiCourrier = flagEnvoiCourrier;
    }

    public String getCdAgent() {
        return this.cdAgent;
    }

    public StatutProcedure cdAgent(String cdAgent) {
        this.setCdAgent(cdAgent);
        return this;
    }

    public void setCdAgent(String cdAgent) {
        this.cdAgent = cdAgent;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public StatutProcedure userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public StatutProcedure timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public StatutProcedure userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public StatutProcedure timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public StatutProcedure numMaj(Integer numMaj) {
        this.setNumMaj(numMaj);
        return this;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public Procedure getProcedure() {
        return this.procedure;
    }

    public void setProcedure(Procedure procedure) {
        this.procedure = procedure;
        this.procedureId = procedure != null ? procedure.getId() : null;
    }

    public StatutProcedure procedure(Procedure procedure) {
        this.setProcedure(procedure);
        return this;
    }

    public Long getProcedureId() {
        return this.procedureId;
    }

    public void setProcedureId(Long procedure) {
        this.procedureId = procedure;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof StatutProcedure)) {
            return false;
        }
        return getId() != null && getId().equals(((StatutProcedure) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "StatutProcedure{" +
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
            "}";
    }
}
