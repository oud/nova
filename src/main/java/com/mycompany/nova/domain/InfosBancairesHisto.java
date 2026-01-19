package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A InfosBancairesHisto.
 */
@Table("infos_bancaires_histo")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class InfosBancairesHisto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("titulaire_compte_debite")
    private String titulaireCompteDebite;

    @Column("bic")
    private String bic;

    @Column("iban")
    private String iban;

    @Column("rum_sepa")
    private String rumSepa;

    @Column("dt_signature_sepa")
    private LocalDate dtSignatureSepa;

    @Column("user_creation")
    private String userCreation;

    @Column("time_creation")
    private LocalTime timeCreation;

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

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "infosBancaires" }, allowSetters = true)
    private Personne personne;

    @Column("dossier_id")
    private Long dossierId;

    @Column("personne_id")
    private Long personneId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public InfosBancairesHisto id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulaireCompteDebite() {
        return this.titulaireCompteDebite;
    }

    public InfosBancairesHisto titulaireCompteDebite(String titulaireCompteDebite) {
        this.setTitulaireCompteDebite(titulaireCompteDebite);
        return this;
    }

    public void setTitulaireCompteDebite(String titulaireCompteDebite) {
        this.titulaireCompteDebite = titulaireCompteDebite;
    }

    public String getBic() {
        return this.bic;
    }

    public InfosBancairesHisto bic(String bic) {
        this.setBic(bic);
        return this;
    }

    public void setBic(String bic) {
        this.bic = bic;
    }

    public String getIban() {
        return this.iban;
    }

    public InfosBancairesHisto iban(String iban) {
        this.setIban(iban);
        return this;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getRumSepa() {
        return this.rumSepa;
    }

    public InfosBancairesHisto rumSepa(String rumSepa) {
        this.setRumSepa(rumSepa);
        return this;
    }

    public void setRumSepa(String rumSepa) {
        this.rumSepa = rumSepa;
    }

    public LocalDate getDtSignatureSepa() {
        return this.dtSignatureSepa;
    }

    public InfosBancairesHisto dtSignatureSepa(LocalDate dtSignatureSepa) {
        this.setDtSignatureSepa(dtSignatureSepa);
        return this;
    }

    public void setDtSignatureSepa(LocalDate dtSignatureSepa) {
        this.dtSignatureSepa = dtSignatureSepa;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public InfosBancairesHisto userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public InfosBancairesHisto timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public Dossier getDossier() {
        return this.dossier;
    }

    public void setDossier(Dossier dossier) {
        this.dossier = dossier;
        this.dossierId = dossier != null ? dossier.getId() : null;
    }

    public InfosBancairesHisto dossier(Dossier dossier) {
        this.setDossier(dossier);
        return this;
    }

    public Personne getPersonne() {
        return this.personne;
    }

    public void setPersonne(Personne personne) {
        this.personne = personne;
        this.personneId = personne != null ? personne.getId() : null;
    }

    public InfosBancairesHisto personne(Personne personne) {
        this.setPersonne(personne);
        return this;
    }

    public Long getDossierId() {
        return this.dossierId;
    }

    public void setDossierId(Long dossier) {
        this.dossierId = dossier;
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
        if (!(o instanceof InfosBancairesHisto)) {
            return false;
        }
        return getId() != null && getId().equals(((InfosBancairesHisto) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "InfosBancairesHisto{" +
            "id=" + getId() +
            ", titulaireCompteDebite='" + getTitulaireCompteDebite() + "'" +
            ", bic='" + getBic() + "'" +
            ", iban='" + getIban() + "'" +
            ", rumSepa='" + getRumSepa() + "'" +
            ", dtSignatureSepa='" + getDtSignatureSepa() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            "}";
    }
}
