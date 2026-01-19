package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A EtudeSolvabilite.
 */
@Table("etude_solvabilite")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EtudeSolvabilite implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("user_creation")
    private String userCreation;

    @Column("time_creation")
    private LocalTime timeCreation;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "etudeSolvabilite" }, allowSetters = true)
    private Set<MoisSolvabilite> mois = new HashSet<>();

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(
        value = {
            "verification",
            "titreExecs",
            "statuts",
            "procedures",
            "cibles",
            "etudes",
            "penalites",
            "infosBancairesHistos",
            "defaillances",
            "debiteur",
            "creancier",
        },
        allowSetters = true
    )
    private Dossier dossier;

    @Column("dossier_id")
    private Long dossierId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public EtudeSolvabilite id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public EtudeSolvabilite userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public EtudeSolvabilite timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public Set<MoisSolvabilite> getMois() {
        return this.mois;
    }

    public void setMois(Set<MoisSolvabilite> moisSolvabilites) {
        if (this.mois != null) {
            this.mois.forEach(i -> i.setEtudeSolvabilite(null));
        }
        if (moisSolvabilites != null) {
            moisSolvabilites.forEach(i -> i.setEtudeSolvabilite(this));
        }
        this.mois = moisSolvabilites;
    }

    public EtudeSolvabilite mois(Set<MoisSolvabilite> moisSolvabilites) {
        this.setMois(moisSolvabilites);
        return this;
    }

    public EtudeSolvabilite addMois(MoisSolvabilite moisSolvabilite) {
        this.mois.add(moisSolvabilite);
        moisSolvabilite.setEtudeSolvabilite(this);
        return this;
    }

    public EtudeSolvabilite removeMois(MoisSolvabilite moisSolvabilite) {
        this.mois.remove(moisSolvabilite);
        moisSolvabilite.setEtudeSolvabilite(null);
        return this;
    }

    public Dossier getDossier() {
        return this.dossier;
    }

    public void setDossier(Dossier dossier) {
        this.dossier = dossier;
        this.dossierId = dossier != null ? dossier.getId() : null;
    }

    public EtudeSolvabilite dossier(Dossier dossier) {
        this.setDossier(dossier);
        return this;
    }

    public Long getDossierId() {
        return this.dossierId;
    }

    public void setDossierId(Long dossier) {
        this.dossierId = dossier;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EtudeSolvabilite)) {
            return false;
        }
        return getId() != null && getId().equals(((EtudeSolvabilite) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EtudeSolvabilite{" +
            "id=" + getId() +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            "}";
    }
}
