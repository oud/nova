package com.mycompany.nova.domain;

import com.mycompany.nova.domain.enumeration.StatutEcheancierMois;
import java.io.Serial;
import java.io.Serializable;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A EcheancierMoisStatutHisto.
 */
@Table("echeancier_mois_statut_histo")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EcheancierMoisStatutHisto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("cd_statut")
    private StatutEcheancierMois cdStatut;

    @Column("user_creation")
    private String userCreation;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public EcheancierMoisStatutHisto id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StatutEcheancierMois getCdStatut() {
        return this.cdStatut;
    }

    public EcheancierMoisStatutHisto cdStatut(StatutEcheancierMois cdStatut) {
        this.setCdStatut(cdStatut);
        return this;
    }

    public void setCdStatut(StatutEcheancierMois cdStatut) {
        this.cdStatut = cdStatut;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public EcheancierMoisStatutHisto userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EcheancierMoisStatutHisto)) {
            return false;
        }
        return getId() != null && getId().equals(((EcheancierMoisStatutHisto) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EcheancierMoisStatutHisto{" +
            "id=" + getId() +
            ", cdStatut='" + getCdStatut() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            "}";
    }
}
