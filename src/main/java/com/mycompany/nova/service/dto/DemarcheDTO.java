package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.DemarcheStatut;
import com.mycompany.nova.domain.enumeration.OrigineDemarche;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.Demarche} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DemarcheDTO implements Serializable {

    private Long id;

    private LocalDate date;

    private String numero;

    private OrigineDemarche origine;

    private DemarcheStatut statut;

    private String cdAgent;

    private String userCreation;

    private LocalTime timeCreation;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private DossierDTO dossier;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public OrigineDemarche getOrigine() {
        return origine;
    }

    public void setOrigine(OrigineDemarche origine) {
        this.origine = origine;
    }

    public DemarcheStatut getStatut() {
        return statut;
    }

    public void setStatut(DemarcheStatut statut) {
        this.statut = statut;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DemarcheDTO)) {
            return false;
        }

        DemarcheDTO demarcheDTO = (DemarcheDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, demarcheDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DemarcheDTO{" +
            "id=" + getId() +
            ", date='" + getDate() + "'" +
            ", numero='" + getNumero() + "'" +
            ", origine='" + getOrigine() + "'" +
            ", statut='" + getStatut() + "'" +
            ", cdAgent='" + getCdAgent() + "'" +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", dossier=" + getDossier() +
            "}";
    }
}
