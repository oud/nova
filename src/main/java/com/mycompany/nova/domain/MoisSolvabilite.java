package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.nova.domain.enumeration.CodeEtatSolvabilite;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A MoisSolvabilite.
 */
@Table("mois_solvabilite")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MoisSolvabilite implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("mois")
    private LocalDate mois;

    @Column("code_etat")
    private CodeEtatSolvabilite codeEtat;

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
    @JsonIgnoreProperties(value = { "mois", "dossier" }, allowSetters = true)
    private EtudeSolvabilite etudeSolvabilite;

    @Column("etude_solvabilite_id")
    private Long etudeSolvabiliteId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MoisSolvabilite id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getMois() {
        return this.mois;
    }

    public MoisSolvabilite mois(LocalDate mois) {
        this.setMois(mois);
        return this;
    }

    public void setMois(LocalDate mois) {
        this.mois = mois;
    }

    public CodeEtatSolvabilite getCodeEtat() {
        return this.codeEtat;
    }

    public MoisSolvabilite codeEtat(CodeEtatSolvabilite codeEtat) {
        this.setCodeEtat(codeEtat);
        return this;
    }

    public void setCodeEtat(CodeEtatSolvabilite codeEtat) {
        this.codeEtat = codeEtat;
    }

    public String getCdAgent() {
        return this.cdAgent;
    }

    public MoisSolvabilite cdAgent(String cdAgent) {
        this.setCdAgent(cdAgent);
        return this;
    }

    public void setCdAgent(String cdAgent) {
        this.cdAgent = cdAgent;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public MoisSolvabilite userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public MoisSolvabilite timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public MoisSolvabilite userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public MoisSolvabilite timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public MoisSolvabilite numMaj(Integer numMaj) {
        this.setNumMaj(numMaj);
        return this;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public EtudeSolvabilite getEtudeSolvabilite() {
        return this.etudeSolvabilite;
    }

    public void setEtudeSolvabilite(EtudeSolvabilite etudeSolvabilite) {
        this.etudeSolvabilite = etudeSolvabilite;
        this.etudeSolvabiliteId = etudeSolvabilite != null ? etudeSolvabilite.getId() : null;
    }

    public MoisSolvabilite etudeSolvabilite(EtudeSolvabilite etudeSolvabilite) {
        this.setEtudeSolvabilite(etudeSolvabilite);
        return this;
    }

    public Long getEtudeSolvabiliteId() {
        return this.etudeSolvabiliteId;
    }

    public void setEtudeSolvabiliteId(Long etudeSolvabilite) {
        this.etudeSolvabiliteId = etudeSolvabilite;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MoisSolvabilite)) {
            return false;
        }
        return getId() != null && getId().equals(((MoisSolvabilite) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MoisSolvabilite{" +
            "id=" + getId() +
            ", mois='" + getMois() + "'" +
            ", codeEtat='" + getCodeEtat() + "'" +
            ", cdAgent='" + getCdAgent() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            "}";
    }
}
