package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.StatutEcheancierMois;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.EcheancierMois} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EcheancierMoisDTO implements Serializable {

    private Long id;

    private LocalDate mois;

    private Boolean creancesVisiblesRecouvrees;

    private StatutEcheancierMois cdStatutActuel;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private EcheancierDTO echeancier;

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

    public Boolean getCreancesVisiblesRecouvrees() {
        return creancesVisiblesRecouvrees;
    }

    public void setCreancesVisiblesRecouvrees(Boolean creancesVisiblesRecouvrees) {
        this.creancesVisiblesRecouvrees = creancesVisiblesRecouvrees;
    }

    public StatutEcheancierMois getCdStatutActuel() {
        return cdStatutActuel;
    }

    public void setCdStatutActuel(StatutEcheancierMois cdStatutActuel) {
        this.cdStatutActuel = cdStatutActuel;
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

    public EcheancierDTO getEcheancier() {
        return echeancier;
    }

    public void setEcheancier(EcheancierDTO echeancier) {
        this.echeancier = echeancier;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EcheancierMoisDTO)) {
            return false;
        }

        EcheancierMoisDTO echeancierMoisDTO = (EcheancierMoisDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, echeancierMoisDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EcheancierMoisDTO{" +
            "id=" + getId() +
            ", mois='" + getMois() + "'" +
            ", creancesVisiblesRecouvrees='" + getCreancesVisiblesRecouvrees() + "'" +
            ", cdStatutActuel='" + getCdStatutActuel() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", echeancier=" + getEcheancier() +
            "}";
    }
}
