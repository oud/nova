package com.mycompany.nova.domain;

import com.mycompany.nova.domain.enumeration.MotifVerif;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A Verification.
 */
@Table("verification")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Verification implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("motif")
    private MotifVerif motif;

    @Column("date_verif")
    private LocalDate dateVerif;

    @Column("date_eligible")
    private LocalDate dateEligible;

    @Column("score_verif")
    private Integer scoreVerif;

    @Column("code_agent_verif")
    private String codeAgentVerif;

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
    private Dossier dossier;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Verification id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MotifVerif getMotif() {
        return this.motif;
    }

    public Verification motif(MotifVerif motif) {
        this.setMotif(motif);
        return this;
    }

    public void setMotif(MotifVerif motif) {
        this.motif = motif;
    }

    public LocalDate getDateVerif() {
        return this.dateVerif;
    }

    public Verification dateVerif(LocalDate dateVerif) {
        this.setDateVerif(dateVerif);
        return this;
    }

    public void setDateVerif(LocalDate dateVerif) {
        this.dateVerif = dateVerif;
    }

    public LocalDate getDateEligible() {
        return this.dateEligible;
    }

    public Verification dateEligible(LocalDate dateEligible) {
        this.setDateEligible(dateEligible);
        return this;
    }

    public void setDateEligible(LocalDate dateEligible) {
        this.dateEligible = dateEligible;
    }

    public Integer getScoreVerif() {
        return this.scoreVerif;
    }

    public Verification scoreVerif(Integer scoreVerif) {
        this.setScoreVerif(scoreVerif);
        return this;
    }

    public void setScoreVerif(Integer scoreVerif) {
        this.scoreVerif = scoreVerif;
    }

    public String getCodeAgentVerif() {
        return this.codeAgentVerif;
    }

    public Verification codeAgentVerif(String codeAgentVerif) {
        this.setCodeAgentVerif(codeAgentVerif);
        return this;
    }

    public void setCodeAgentVerif(String codeAgentVerif) {
        this.codeAgentVerif = codeAgentVerif;
    }

    public String getCdAgent() {
        return this.cdAgent;
    }

    public Verification cdAgent(String cdAgent) {
        this.setCdAgent(cdAgent);
        return this;
    }

    public void setCdAgent(String cdAgent) {
        this.cdAgent = cdAgent;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public Verification userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public Verification timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public Verification userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public Verification timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public Verification numMaj(Integer numMaj) {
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
        if (this.dossier != null) {
            this.dossier.setVerification(null);
        }
        if (dossier != null) {
            dossier.setVerification(this);
        }
        this.dossier = dossier;
    }

    public Verification dossier(Dossier dossier) {
        this.setDossier(dossier);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Verification)) {
            return false;
        }
        return getId() != null && getId().equals(((Verification) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Verification{" +
            "id=" + getId() +
            ", motif='" + getMotif() + "'" +
            ", dateVerif='" + getDateVerif() + "'" +
            ", dateEligible='" + getDateEligible() + "'" +
            ", scoreVerif=" + getScoreVerif() +
            ", codeAgentVerif='" + getCodeAgentVerif() + "'" +
            ", cdAgent='" + getCdAgent() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            "}";
    }
}
