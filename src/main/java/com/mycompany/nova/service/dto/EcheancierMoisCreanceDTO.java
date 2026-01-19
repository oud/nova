package com.mycompany.nova.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.EcheancierMoisCreance} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EcheancierMoisCreanceDTO implements Serializable {

    private Long id;

    private BigDecimal montantAttendu;

    private String userCreation;

    private LocalTime timeCreation;

    private EcheancierMoisDTO echeancierMois;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMontantAttendu() {
        return montantAttendu;
    }

    public void setMontantAttendu(BigDecimal montantAttendu) {
        this.montantAttendu = montantAttendu;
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

    public EcheancierMoisDTO getEcheancierMois() {
        return echeancierMois;
    }

    public void setEcheancierMois(EcheancierMoisDTO echeancierMois) {
        this.echeancierMois = echeancierMois;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EcheancierMoisCreanceDTO)) {
            return false;
        }

        EcheancierMoisCreanceDTO echeancierMoisCreanceDTO = (EcheancierMoisCreanceDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, echeancierMoisCreanceDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EcheancierMoisCreanceDTO{" +
            "id=" + getId() +
            ", montantAttendu=" + getMontantAttendu() +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", echeancierMois=" + getEcheancierMois() +
            "}";
    }
}
