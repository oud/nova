package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.CodeEtatSolvabilite;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.MoisSolvabilite} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MoisSolvabiliteDTO implements Serializable {

    private Long id;

    private LocalDate mois;

    private CodeEtatSolvabilite codeEtat;

    private String cdAgent;

    private String userCreation;

    private LocalTime timeCreation;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private EtudeSolvabiliteDTO etudeSolvabilite;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getMois() {
        return mois;
    }

    public void setMois(LocalDate mois) {
        this.mois = mois;
    }

    public CodeEtatSolvabilite getCodeEtat() {
        return codeEtat;
    }

    public void setCodeEtat(CodeEtatSolvabilite codeEtat) {
        this.codeEtat = codeEtat;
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

    public EtudeSolvabiliteDTO getEtudeSolvabilite() {
        return etudeSolvabilite;
    }

    public void setEtudeSolvabilite(EtudeSolvabiliteDTO etudeSolvabilite) {
        this.etudeSolvabilite = etudeSolvabilite;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MoisSolvabiliteDTO)) {
            return false;
        }

        MoisSolvabiliteDTO moisSolvabiliteDTO = (MoisSolvabiliteDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, moisSolvabiliteDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MoisSolvabiliteDTO{" +
            "id=" + getId() +
            ", mois='" + getMois() + "'" +
            ", codeEtat='" + getCodeEtat() + "'" +
            ", cdAgent='" + getCdAgent() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", etudeSolvabilite=" + getEtudeSolvabilite() +
            "}";
    }
}
