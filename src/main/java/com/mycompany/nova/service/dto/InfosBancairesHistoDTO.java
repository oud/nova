package com.mycompany.nova.service.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.InfosBancairesHisto} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class InfosBancairesHistoDTO implements Serializable {

    private Long id;

    private String titulaireCompteDebite;

    private String bic;

    private String iban;

    private String rumSepa;

    private LocalDate dtSignatureSepa;

    private String userCreation;

    private LocalTime timeCreation;

    private DossierDTO dossier;

    private PersonneDTO personne;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulaireCompteDebite() {
        return titulaireCompteDebite;
    }

    public void setTitulaireCompteDebite(String titulaireCompteDebite) {
        this.titulaireCompteDebite = titulaireCompteDebite;
    }

    public String getBic() {
        return bic;
    }

    public void setBic(String bic) {
        this.bic = bic;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getRumSepa() {
        return rumSepa;
    }

    public void setRumSepa(String rumSepa) {
        this.rumSepa = rumSepa;
    }

    public LocalDate getDtSignatureSepa() {
        return dtSignatureSepa;
    }

    public void setDtSignatureSepa(LocalDate dtSignatureSepa) {
        this.dtSignatureSepa = dtSignatureSepa;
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

    public DossierDTO getDossier() {
        return dossier;
    }

    public void setDossier(DossierDTO dossier) {
        this.dossier = dossier;
    }

    public PersonneDTO getPersonne() {
        return personne;
    }

    public void setPersonne(PersonneDTO personne) {
        this.personne = personne;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InfosBancairesHistoDTO)) {
            return false;
        }

        InfosBancairesHistoDTO infosBancairesHistoDTO = (InfosBancairesHistoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, infosBancairesHistoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "InfosBancairesHistoDTO{" +
            "id=" + getId() +
            ", titulaireCompteDebite='" + getTitulaireCompteDebite() + "'" +
            ", bic='" + getBic() + "'" +
            ", iban='" + getIban() + "'" +
            ", rumSepa='" + getRumSepa() + "'" +
            ", dtSignatureSepa='" + getDtSignatureSepa() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", dossier=" + getDossier() +
            ", personne=" + getPersonne() +
            "}";
    }
}
