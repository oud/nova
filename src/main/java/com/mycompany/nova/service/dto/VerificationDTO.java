package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.MotifVerif;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.Verification} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VerificationDTO implements Serializable {

    private Long id;

    private MotifVerif motif;

    private LocalDate dateVerif;

    private LocalDate dateEligible;

    private Integer scoreVerif;

    private String codeAgentVerif;

    private String cdAgent;

    private String userCreation;

    private LocalTime timeCreation;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MotifVerif getMotif() {
        return motif;
    }

    public void setMotif(MotifVerif motif) {
        this.motif = motif;
    }

    public LocalDate getDateVerif() {
        return dateVerif;
    }

    public void setDateVerif(LocalDate dateVerif) {
        this.dateVerif = dateVerif;
    }

    public LocalDate getDateEligible() {
        return dateEligible;
    }

    public void setDateEligible(LocalDate dateEligible) {
        this.dateEligible = dateEligible;
    }

    public Integer getScoreVerif() {
        return scoreVerif;
    }

    public void setScoreVerif(Integer scoreVerif) {
        this.scoreVerif = scoreVerif;
    }

    public String getCodeAgentVerif() {
        return codeAgentVerif;
    }

    public void setCodeAgentVerif(String codeAgentVerif) {
        this.codeAgentVerif = codeAgentVerif;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VerificationDTO)) {
            return false;
        }

        VerificationDTO verificationDTO = (VerificationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, verificationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VerificationDTO{" +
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
