package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.ModalitePaiement;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.ModePaiement} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ModePaiementDTO implements Serializable {

    private Long id;

    private ModalitePaiement code;

    private LocalDate dateEffet;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private DossierDTO dossier;

    private ProcedureDTO procedure;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ModalitePaiement getCode() {
        return code;
    }

    public void setCode(ModalitePaiement code) {
        this.code = code;
    }

    public LocalDate getDateEffet() {
        return dateEffet;
    }

    public void setDateEffet(LocalDate dateEffet) {
        this.dateEffet = dateEffet;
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

    public ProcedureDTO getProcedure() {
        return procedure;
    }

    public void setProcedure(ProcedureDTO procedure) {
        this.procedure = procedure;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ModePaiementDTO)) {
            return false;
        }

        ModePaiementDTO modePaiementDTO = (ModePaiementDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, modePaiementDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ModePaiementDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", dateEffet='" + getDateEffet() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", dossier=" + getDossier() +
            ", procedure=" + getProcedure() +
            "}";
    }
}
