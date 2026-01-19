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
 * A EtatDetteMois.
 */
@Table("etat_dette_mois")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EtatDetteMois implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("mois")
    private LocalDate mois;

    @Column("montant_pa_du")
    private BigDecimal montantPADu;

    @Column("montant_pa_verse")
    private BigDecimal montantPAVerse;

    @Column("montant_asfr")
    private BigDecimal montantASFR;

    @Column("asfr_saisie")
    private Boolean asfrSaisie;

    @Column("user_maj")
    private String userMaj;

    @Column("time_maj")
    private LocalTime timeMaj;

    @Column("num_maj")
    private Integer numMaj;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "penalite", "etude", "procedure" }, allowSetters = true)
    private Echeancier echeancier;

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

    @Column("echeancier_id")
    private Long echeancierId;

    @Column("dossier_id")
    private Long dossierId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public EtatDetteMois id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getMois() {
        return this.mois;
    }

    public EtatDetteMois mois(LocalDate mois) {
        this.setMois(mois);
        return this;
    }

    public void setMois(LocalDate mois) {
        this.mois = mois;
    }

    public BigDecimal getMontantPADu() {
        return this.montantPADu;
    }

    public EtatDetteMois montantPADu(BigDecimal montantPADu) {
        this.setMontantPADu(montantPADu);
        return this;
    }

    public void setMontantPADu(BigDecimal montantPADu) {
        this.montantPADu = montantPADu != null ? montantPADu.stripTrailingZeros() : null;
    }

    public BigDecimal getMontantPAVerse() {
        return this.montantPAVerse;
    }

    public EtatDetteMois montantPAVerse(BigDecimal montantPAVerse) {
        this.setMontantPAVerse(montantPAVerse);
        return this;
    }

    public void setMontantPAVerse(BigDecimal montantPAVerse) {
        this.montantPAVerse = montantPAVerse != null ? montantPAVerse.stripTrailingZeros() : null;
    }

    public BigDecimal getMontantASFR() {
        return this.montantASFR;
    }

    public EtatDetteMois montantASFR(BigDecimal montantASFR) {
        this.setMontantASFR(montantASFR);
        return this;
    }

    public void setMontantASFR(BigDecimal montantASFR) {
        this.montantASFR = montantASFR != null ? montantASFR.stripTrailingZeros() : null;
    }

    public Boolean getAsfrSaisie() {
        return this.asfrSaisie;
    }

    public EtatDetteMois asfrSaisie(Boolean asfrSaisie) {
        this.setAsfrSaisie(asfrSaisie);
        return this;
    }

    public void setAsfrSaisie(Boolean asfrSaisie) {
        this.asfrSaisie = asfrSaisie;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public EtatDetteMois userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public EtatDetteMois timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public EtatDetteMois numMaj(Integer numMaj) {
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

    public EtatDetteMois echeancier(Echeancier echeancier) {
        this.setEcheancier(echeancier);
        return this;
    }

    public Dossier getDossier() {
        return this.dossier;
    }

    public void setDossier(Dossier dossier) {
        this.dossier = dossier;
        this.dossierId = dossier != null ? dossier.getId() : null;
    }

    public EtatDetteMois dossier(Dossier dossier) {
        this.setDossier(dossier);
        return this;
    }

    public Long getEcheancierId() {
        return this.echeancierId;
    }

    public void setEcheancierId(Long echeancier) {
        this.echeancierId = echeancier;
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
        if (!(o instanceof EtatDetteMois)) {
            return false;
        }
        return getId() != null && getId().equals(((EtatDetteMois) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EtatDetteMois{" +
            "id=" + getId() +
            ", mois='" + getMois() + "'" +
            ", montantPADu=" + getMontantPADu() +
            ", montantPAVerse=" + getMontantPAVerse() +
            ", montantASFR=" + getMontantASFR() +
            ", asfrSaisie='" + getAsfrSaisie() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            "}";
    }
}
