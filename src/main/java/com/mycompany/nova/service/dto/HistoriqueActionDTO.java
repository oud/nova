package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.OrigineAction;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.HistoriqueAction} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HistoriqueActionDTO implements Serializable {

    private Long id;

    private String codeOrga;

    private String libelle;

    private String detail;

    private String valeurAv;

    private String valeurAp;

    private LocalTime date;

    private OrigineAction origine;

    private String cdAgent;

    private String userCreation;

    private LocalTime timeCreation;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private DossierDTO dossier;

    private DemarcheDTO demarche;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeOrga() {
        return codeOrga;
    }

    public void setCodeOrga(String codeOrga) {
        this.codeOrga = codeOrga;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public String getValeurAv() {
        return valeurAv;
    }

    public void setValeurAv(String valeurAv) {
        this.valeurAv = valeurAv;
    }

    public String getValeurAp() {
        return valeurAp;
    }

    public void setValeurAp(String valeurAp) {
        this.valeurAp = valeurAp;
    }

    public LocalTime getDate() {
        return date;
    }

    public void setDate(LocalTime date) {
        this.date = date;
    }

    public OrigineAction getOrigine() {
        return origine;
    }

    public void setOrigine(OrigineAction origine) {
        this.origine = origine;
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

    public DossierDTO getDossier() {
        return dossier;
    }

    public void setDossier(DossierDTO dossier) {
        this.dossier = dossier;
    }

    public DemarcheDTO getDemarche() {
        return demarche;
    }

    public void setDemarche(DemarcheDTO demarche) {
        this.demarche = demarche;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HistoriqueActionDTO)) {
            return false;
        }

        HistoriqueActionDTO historiqueActionDTO = (HistoriqueActionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, historiqueActionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HistoriqueActionDTO{" +
            "id=" + getId() +
            ", codeOrga='" + getCodeOrga() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", detail='" + getDetail() + "'" +
            ", valeurAv='" + getValeurAv() + "'" +
            ", valeurAp='" + getValeurAp() + "'" +
            ", date='" + getDate() + "'" +
            ", origine='" + getOrigine() + "'" +
            ", cdAgent='" + getCdAgent() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", dossier=" + getDossier() +
            ", demarche=" + getDemarche() +
            "}";
    }
}
