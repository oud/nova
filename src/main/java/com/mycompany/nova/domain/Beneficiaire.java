package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A Beneficiaire.
 */
@Table("beneficiaire")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Beneficiaire implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("montant_base_pa")
    private BigDecimal montantBasePA;

    @Column("date_sortie")
    private LocalDate dateSortie;

    @Column("user_maj")
    private String userMaj;

    @Column("time_maj")
    private LocalTime timeMaj;

    @Column("num_maj")
    private Integer numMaj;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "dossier" }, allowSetters = true)
    private TitreExecutoire titreExecutoire;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "infosBancaires" }, allowSetters = true)
    private Personne personne;

    @Column("titre_executoire_id")
    private Long titreExecutoireId;

    @Column("personne_id")
    private Long personneId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Beneficiaire id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMontantBasePA() {
        return this.montantBasePA;
    }

    public Beneficiaire montantBasePA(BigDecimal montantBasePA) {
        this.setMontantBasePA(montantBasePA);
        return this;
    }

    public void setMontantBasePA(BigDecimal montantBasePA) {
        this.montantBasePA = montantBasePA != null ? montantBasePA.stripTrailingZeros() : null;
    }

    public LocalDate getDateSortie() {
        return this.dateSortie;
    }

    public Beneficiaire dateSortie(LocalDate dateSortie) {
        this.setDateSortie(dateSortie);
        return this;
    }

    public void setDateSortie(LocalDate dateSortie) {
        this.dateSortie = dateSortie;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public Beneficiaire userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public Beneficiaire timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public Beneficiaire numMaj(Integer numMaj) {
        this.setNumMaj(numMaj);
        return this;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public TitreExecutoire getTitreExecutoire() {
        return this.titreExecutoire;
    }

    public void setTitreExecutoire(TitreExecutoire titreExecutoire) {
        this.titreExecutoire = titreExecutoire;
        this.titreExecutoireId = titreExecutoire != null ? titreExecutoire.getId() : null;
    }

    public Beneficiaire titreExecutoire(TitreExecutoire titreExecutoire) {
        this.setTitreExecutoire(titreExecutoire);
        return this;
    }

    public Personne getPersonne() {
        return this.personne;
    }

    public void setPersonne(Personne personne) {
        this.personne = personne;
        this.personneId = personne != null ? personne.getId() : null;
    }

    public Beneficiaire personne(Personne personne) {
        this.setPersonne(personne);
        return this;
    }

    public Long getTitreExecutoireId() {
        return this.titreExecutoireId;
    }

    public void setTitreExecutoireId(Long titreExecutoire) {
        this.titreExecutoireId = titreExecutoire;
    }

    public Long getPersonneId() {
        return this.personneId;
    }

    public void setPersonneId(Long personne) {
        this.personneId = personne;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Beneficiaire)) {
            return false;
        }
        return getId() != null && getId().equals(((Beneficiaire) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Beneficiaire{" +
            "id=" + getId() +
            ", montantBasePA=" + getMontantBasePA() +
            ", dateSortie='" + getDateSortie() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            "}";
    }
}
