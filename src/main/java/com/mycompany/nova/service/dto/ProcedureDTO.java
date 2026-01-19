package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.ProcedureNature;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.Procedure} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcedureDTO implements Serializable {

    private Long id;

    private Integer rang;

    private ProcedureNature nature;

    private LocalDate dateInit;

    private LocalDate dateSusp;

    private LocalDate dateCloture;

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

    public Integer getRang() {
        return rang;
    }

    public void setRang(Integer rang) {
        this.rang = rang;
    }

    public ProcedureNature getNature() {
        return nature;
    }

    public void setNature(ProcedureNature nature) {
        this.nature = nature;
    }

    public LocalDate getDateInit() {
        return dateInit;
    }

    public void setDateInit(LocalDate dateInit) {
        this.dateInit = dateInit;
    }

    public LocalDate getDateSusp() {
        return dateSusp;
    }

    public void setDateSusp(LocalDate dateSusp) {
        this.dateSusp = dateSusp;
    }

    public LocalDate getDateCloture() {
        return dateCloture;
    }

    public void setDateCloture(LocalDate dateCloture) {
        this.dateCloture = dateCloture;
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
        if (!(o instanceof ProcedureDTO)) {
            return false;
        }

        ProcedureDTO procedureDTO = (ProcedureDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, procedureDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcedureDTO{" +
            "id=" + getId() +
            ", rang=" + getRang() +
            ", nature='" + getNature() + "'" +
            ", dateInit='" + getDateInit() + "'" +
            ", dateSusp='" + getDateSusp() + "'" +
            ", dateCloture='" + getDateCloture() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", dossier=" + getDossier() +
            "}";
    }
}
