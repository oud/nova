package com.mycompany.nova.service.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.Dossier} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DossierDTO implements Serializable {

    private Long id;

    private String numDossierNor;

    private String numeroDossierGAIA;

    private Long identifiantGAIA;

    private LocalDate dateReceptionNor;

    private LocalDate dateCreation;

    private LocalDate dateTraitement;

    private LocalTime validationDateNor;

    private String codeOrga;

    private String dosVerrou;

    private LocalDate dateVerrou;

    private String dosEnAttente;

    private Boolean attentePA;

    private Boolean teRetroactif;

    private String cdAgent;

    private String userCreation;

    private LocalTime timeCreation;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private VerificationDTO verification;

    private PersonneDTO debiteur;

    private PersonneDTO creancier;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumDossierNor() {
        return numDossierNor;
    }

    public void setNumDossierNor(String numDossierNor) {
        this.numDossierNor = numDossierNor;
    }

    public String getNumeroDossierGAIA() {
        return numeroDossierGAIA;
    }

    public void setNumeroDossierGAIA(String numeroDossierGAIA) {
        this.numeroDossierGAIA = numeroDossierGAIA;
    }

    public Long getIdentifiantGAIA() {
        return identifiantGAIA;
    }

    public void setIdentifiantGAIA(Long identifiantGAIA) {
        this.identifiantGAIA = identifiantGAIA;
    }

    public LocalDate getDateReceptionNor() {
        return dateReceptionNor;
    }

    public void setDateReceptionNor(LocalDate dateReceptionNor) {
        this.dateReceptionNor = dateReceptionNor;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDate getDateTraitement() {
        return dateTraitement;
    }

    public void setDateTraitement(LocalDate dateTraitement) {
        this.dateTraitement = dateTraitement;
    }

    public LocalTime getValidationDateNor() {
        return validationDateNor;
    }

    public void setValidationDateNor(LocalTime validationDateNor) {
        this.validationDateNor = validationDateNor;
    }

    public String getCodeOrga() {
        return codeOrga;
    }

    public void setCodeOrga(String codeOrga) {
        this.codeOrga = codeOrga;
    }

    public String getDosVerrou() {
        return dosVerrou;
    }

    public void setDosVerrou(String dosVerrou) {
        this.dosVerrou = dosVerrou;
    }

    public LocalDate getDateVerrou() {
        return dateVerrou;
    }

    public void setDateVerrou(LocalDate dateVerrou) {
        this.dateVerrou = dateVerrou;
    }

    public String getDosEnAttente() {
        return dosEnAttente;
    }

    public void setDosEnAttente(String dosEnAttente) {
        this.dosEnAttente = dosEnAttente;
    }

    public Boolean getAttentePA() {
        return attentePA;
    }

    public void setAttentePA(Boolean attentePA) {
        this.attentePA = attentePA;
    }

    public Boolean getTeRetroactif() {
        return teRetroactif;
    }

    public void setTeRetroactif(Boolean teRetroactif) {
        this.teRetroactif = teRetroactif;
    }

    public String getCdAgent() {
        return cdAgent;
    }

    public void setCdAgent(String cdAgent) {
        this.cdAgent = cdAgent;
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

    public String getUserMaj() {
        return userMaj;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return timeMaj;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return numMaj;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public VerificationDTO getVerification() {
        return verification;
    }

    public void setVerification(VerificationDTO verification) {
        this.verification = verification;
    }

    public PersonneDTO getDebiteur() {
        return debiteur;
    }

    public void setDebiteur(PersonneDTO debiteur) {
        this.debiteur = debiteur;
    }

    public PersonneDTO getCreancier() {
        return creancier;
    }

    public void setCreancier(PersonneDTO creancier) {
        this.creancier = creancier;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DossierDTO)) {
            return false;
        }

        DossierDTO dossierDTO = (DossierDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, dossierDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DossierDTO{" +
            "id=" + getId() +
            ", numDossierNor='" + getNumDossierNor() + "'" +
            ", numeroDossierGAIA='" + getNumeroDossierGAIA() + "'" +
            ", identifiantGAIA=" + getIdentifiantGAIA() +
            ", dateReceptionNor='" + getDateReceptionNor() + "'" +
            ", dateCreation='" + getDateCreation() + "'" +
            ", dateTraitement='" + getDateTraitement() + "'" +
            ", validationDateNor='" + getValidationDateNor() + "'" +
            ", codeOrga='" + getCodeOrga() + "'" +
            ", dosVerrou='" + getDosVerrou() + "'" +
            ", dateVerrou='" + getDateVerrou() + "'" +
            ", dosEnAttente='" + getDosEnAttente() + "'" +
            ", attentePA='" + getAttentePA() + "'" +
            ", teRetroactif='" + getTeRetroactif() + "'" +
            ", cdAgent='" + getCdAgent() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", verification=" + getVerification() +
            ", debiteur=" + getDebiteur() +
            ", creancier=" + getCreancier() +
            "}";
    }
}
