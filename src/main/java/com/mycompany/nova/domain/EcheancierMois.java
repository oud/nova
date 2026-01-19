package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.nova.domain.enumeration.StatutEcheancierMois;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A EcheancierMois.
 */
@Table("echeancier_mois")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EcheancierMois implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("mois")
    private LocalDate mois;

    @Column("creances_visibles_recouvrees")
    private Boolean creancesVisiblesRecouvrees;

    @Column("cd_statut_actuel")
    private StatutEcheancierMois cdStatutActuel;

    @Column("user_maj")
    private String userMaj;

    @Column("time_maj")
    private LocalTime timeMaj;

    @Column("num_maj")
    private Integer numMaj;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "penalite", "etude", "procedure" }, allowSetters = true)
    private Echeancier echeancier;

    @Column("echeancier_id")
    private Long echeancierId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public EcheancierMois id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getMois() {
        return this.mois;
    }

    public EcheancierMois mois(LocalDate mois) {
        this.setMois(mois);
        return this;
    }

    public void setMois(LocalDate mois) {
        this.mois = mois;
    }

    public Boolean getCreancesVisiblesRecouvrees() {
        return this.creancesVisiblesRecouvrees;
    }

    public EcheancierMois creancesVisiblesRecouvrees(Boolean creancesVisiblesRecouvrees) {
        this.setCreancesVisiblesRecouvrees(creancesVisiblesRecouvrees);
        return this;
    }

    public void setCreancesVisiblesRecouvrees(Boolean creancesVisiblesRecouvrees) {
        this.creancesVisiblesRecouvrees = creancesVisiblesRecouvrees;
    }

    public StatutEcheancierMois getCdStatutActuel() {
        return this.cdStatutActuel;
    }

    public EcheancierMois cdStatutActuel(StatutEcheancierMois cdStatutActuel) {
        this.setCdStatutActuel(cdStatutActuel);
        return this;
    }

    public void setCdStatutActuel(StatutEcheancierMois cdStatutActuel) {
        this.cdStatutActuel = cdStatutActuel;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public EcheancierMois userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public EcheancierMois timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public EcheancierMois numMaj(Integer numMaj) {
        this.setNumMaj(numMaj);
        return this;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public Echeancier getEcheancier() {
        return this.echeancier;
    }

    public void setEcheancier(Echeancier echeancier) {
        this.echeancier = echeancier;
        this.echeancierId = echeancier != null ? echeancier.getId() : null;
    }

    public EcheancierMois echeancier(Echeancier echeancier) {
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
        if (!(o instanceof EcheancierMois)) {
            return false;
        }
        return getId() != null && getId().equals(((EcheancierMois) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EcheancierMois{" +
            "id=" + getId() +
            ", mois='" + getMois() + "'" +
            ", creancesVisiblesRecouvrees='" + getCreancesVisiblesRecouvrees() + "'" +
            ", cdStatutActuel='" + getCdStatutActuel() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            "}";
    }
}
