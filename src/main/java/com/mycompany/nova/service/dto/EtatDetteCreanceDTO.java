package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.TypeCreance;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.EtatDetteCreance} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EtatDetteCreanceDTO implements Serializable {

    private Long id;

    private TypeCreance typeCreance;

    private BigDecimal montantRecouvreInitial;

    private String userCreation;

    private LocalTime timeCreation;

    private EcheancierDTO echeancier;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TypeCreance getTypeCreance() {
        return typeCreance;
    }

    public void setTypeCreance(TypeCreance typeCreance) {
        this.typeCreance = typeCreance;
    }

    public BigDecimal getMontantRecouvreInitial() {
        return montantRecouvreInitial;
    }

    public void setMontantRecouvreInitial(BigDecimal montantRecouvreInitial) {
        this.montantRecouvreInitial = montantRecouvreInitial;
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
        if (!(o instanceof EtatDetteCreanceDTO)) {
            return false;
        }

        EtatDetteCreanceDTO etatDetteCreanceDTO = (EtatDetteCreanceDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, etatDetteCreanceDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EtatDetteCreanceDTO{" +
            "id=" + getId() +
            ", typeCreance='" + getTypeCreance() + "'" +
            ", montantRecouvreInitial=" + getMontantRecouvreInitial() +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", echeancier=" + getEcheancier() +
            "}";
    }
}
