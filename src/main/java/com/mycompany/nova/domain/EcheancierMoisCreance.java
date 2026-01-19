package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A EcheancierMoisCreance.
 */
@Table("echeancier_mois_creance")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EcheancierMoisCreance implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("montant_attendu")
    private BigDecimal montantAttendu;

    @Column("user_creation")
    private String userCreation;

    @Column("time_creation")
    private LocalTime timeCreation;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "echeancier" }, allowSetters = true)
    private EcheancierMois echeancierMois;

    @Column("echeancier_mois_id")
    private Long echeancierMoisId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public EcheancierMoisCreance id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMontantAttendu() {
        return this.montantAttendu;
    }

    public EcheancierMoisCreance montantAttendu(BigDecimal montantAttendu) {
        this.setMontantAttendu(montantAttendu);
        return this;
    }

    public void setMontantAttendu(BigDecimal montantAttendu) {
        this.montantAttendu = montantAttendu != null ? montantAttendu.stripTrailingZeros() : null;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public EcheancierMoisCreance userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public EcheancierMoisCreance timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public EcheancierMois getEcheancierMois() {
        return this.echeancierMois;
    }

    public void setEcheancierMois(EcheancierMois echeancierMois) {
        this.echeancierMois = echeancierMois;
        this.echeancierMoisId = echeancierMois != null ? echeancierMois.getId() : null;
    }

    public EcheancierMoisCreance echeancierMois(EcheancierMois echeancierMois) {
        this.setEcheancierMois(echeancierMois);
        return this;
    }

    public Long getEcheancierMoisId() {
        return this.echeancierMoisId;
    }

    public void setEcheancierMoisId(Long echeancierMois) {
        this.echeancierMoisId = echeancierMois;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EcheancierMoisCreance)) {
            return false;
        }
        return getId() != null && getId().equals(((EcheancierMoisCreance) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EcheancierMoisCreance{" +
            "id=" + getId() +
            ", montantAttendu=" + getMontantAttendu() +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            "}";
    }
}
