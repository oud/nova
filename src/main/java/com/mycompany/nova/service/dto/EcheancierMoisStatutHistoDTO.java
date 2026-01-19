package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.StatutEcheancierMois;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.EcheancierMoisStatutHisto} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EcheancierMoisStatutHistoDTO implements Serializable {

    private Long id;

    private StatutEcheancierMois cdStatut;

    private String userCreation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StatutEcheancierMois getCdStatut() {
        return cdStatut;
    }

    public void setCdStatut(StatutEcheancierMois cdStatut) {
        this.cdStatut = cdStatut;
    }

    public String getUserCreation() {
        return userCreation;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EcheancierMoisStatutHistoDTO)) {
            return false;
        }

        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO = (EcheancierMoisStatutHistoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, echeancierMoisStatutHistoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EcheancierMoisStatutHistoDTO{" +
            "id=" + getId() +
            ", cdStatut='" + getCdStatut() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            "}";
    }
}
