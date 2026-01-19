package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.nova.domain.enumeration.TypeCreance;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A EtatDetteCreance.
 */
@Table("etat_dette_creance")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EtatDetteCreance implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("type_creance")
    private TypeCreance typeCreance;

    @Column("montant_recouvre_initial")
    private BigDecimal montantRecouvreInitial;

    @Column("user_creation")
    private String userCreation;

    @Column("time_creation")
    private LocalTime timeCreation;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "penalite", "etude", "procedure" }, allowSetters = true)
    private Echeancier echeancier;

    @Column("echeancier_id")
    private Long echeancierId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public EtatDetteCreance id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TypeCreance getTypeCreance() {
        return this.typeCreance;
    }

    public EtatDetteCreance typeCreance(TypeCreance typeCreance) {
        this.setTypeCreance(typeCreance);
        return this;
    }

    public void setTypeCreance(TypeCreance typeCreance) {
        this.typeCreance = typeCreance;
    }

    public BigDecimal getMontantRecouvreInitial() {
        return this.montantRecouvreInitial;
    }

    public EtatDetteCreance montantRecouvreInitial(BigDecimal montantRecouvreInitial) {
        this.setMontantRecouvreInitial(montantRecouvreInitial);
        return this;
    }

    public void setMontantRecouvreInitial(BigDecimal montantRecouvreInitial) {
        this.montantRecouvreInitial = montantRecouvreInitial != null ? montantRecouvreInitial.stripTrailingZeros() : null;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public EtatDetteCreance userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public EtatDetteCreance timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public Echeancier getEcheancier() {
        return this.echeancier;
    }

    public void setEcheancier(Echeancier echeancier) {
        this.echeancier = echeancier;
        this.echeancierId = echeancier != null ? echeancier.getId() : null;
    }

    public EtatDetteCreance echeancier(Echeancier echeancier) {
        this.setEcheancier(echeancier);
        return this;
    }

    public Long getEcheancierId() {
        return this.echeancierId;
    }

    public void setEcheancierId(Long echeancier) {
        this.echeancierId = echeancier;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EtatDetteCreance)) {
            return false;
        }
        return getId() != null && getId().equals(((EtatDetteCreance) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EtatDetteCreance{" +
            "id=" + getId() +
            ", typeCreance='" + getTypeCreance() + "'" +
            ", montantRecouvreInitial=" + getMontantRecouvreInitial() +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            "}";
    }
}
