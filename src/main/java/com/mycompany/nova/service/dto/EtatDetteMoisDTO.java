package com.mycompany.nova.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.EtatDetteMois} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EtatDetteMoisDTO implements Serializable {

    private Long id;

    private LocalDate mois;

    private BigDecimal montantPADu;

    private BigDecimal montantPAVerse;

    private BigDecimal montantASFR;

    private Boolean asfrSaisie;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private EcheancierDTO echeancier;

    private DossierDTO dossier;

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

    public BigDecimal getMontantPADu() {
        return montantPADu;
    }

    public void setMontantPADu(BigDecimal montantPADu) {
        this.montantPADu = montantPADu;
    }

    public BigDecimal getMontantPAVerse() {
        return montantPAVerse;
    }

    public void setMontantPAVerse(BigDecimal montantPAVerse) {
        this.montantPAVerse = montantPAVerse;
    }

    public BigDecimal getMontantASFR() {
        return montantASFR;
    }

    public void setMontantASFR(BigDecimal montantASFR) {
        this.montantASFR = montantASFR;
    }

    public Boolean getAsfrSaisie() {
        return asfrSaisie;
    }

    public void setAsfrSaisie(Boolean asfrSaisie) {
        this.asfrSaisie = asfrSaisie;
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
        if (!(o instanceof EtatDetteMoisDTO)) {
            return false;
        }

        EtatDetteMoisDTO etatDetteMoisDTO = (EtatDetteMoisDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, etatDetteMoisDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EtatDetteMoisDTO{" +
            "id=" + getId() +
            ", mois='" + getMois() + "'" +
            ", montantPADu=" + getMontantPADu() +
            ", montantPAVerse=" + getMontantPAVerse() +
            ", montantASFR=" + getMontantASFR() +
            ", asfrSaisie='" + getAsfrSaisie() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", echeancier=" + getEcheancier() +
            ", dossier=" + getDossier() +
            "}";
    }
}
