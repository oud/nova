package com.mycompany.nova.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.Beneficiaire} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class BeneficiaireDTO implements Serializable {

    private Long id;

    private BigDecimal montantBasePA;

    private LocalDate dateSortie;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private TitreExecutoireDTO titreExecutoire;

    private PersonneDTO personne;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMontantBasePA() {
        return montantBasePA;
    }

    public void setMontantBasePA(BigDecimal montantBasePA) {
        this.montantBasePA = montantBasePA;
    }

    public LocalDate getDateSortie() {
        return dateSortie;
    }

    public void setDateSortie(LocalDate dateSortie) {
        this.dateSortie = dateSortie;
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

    public TitreExecutoireDTO getTitreExecutoire() {
        return titreExecutoire;
    }

    public void setTitreExecutoire(TitreExecutoireDTO titreExecutoire) {
        this.titreExecutoire = titreExecutoire;
    }

    public PersonneDTO getPersonne() {
        return personne;
    }

    public void setPersonne(PersonneDTO personne) {
        this.personne = personne;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BeneficiaireDTO)) {
            return false;
        }

        BeneficiaireDTO beneficiaireDTO = (BeneficiaireDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, beneficiaireDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "BeneficiaireDTO{" +
            "id=" + getId() +
            ", montantBasePA=" + getMontantBasePA() +
            ", dateSortie='" + getDateSortie() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", titreExecutoire=" + getTitreExecutoire() +
            ", personne=" + getPersonne() +
            "}";
    }
}
