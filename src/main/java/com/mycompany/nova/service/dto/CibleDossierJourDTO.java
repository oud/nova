package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.CodeCible;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.CibleDossierJour} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CibleDossierJourDTO implements Serializable {

    private Long id;

    private CodeCible code;

    private String userMaj;

    private LocalTime majDate;

    private Integer numMaj;

    private DossierDTO dossier;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CodeCible getCode() {
        return code;
    }

    public void setCode(CodeCible code) {
        this.code = code;
    }

    public String getUserMaj() {
        return userMaj;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getMajDate() {
        return majDate;
    }

    public void setMajDate(LocalTime majDate) {
        this.majDate = majDate;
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
        if (!(o instanceof CibleDossierJourDTO)) {
            return false;
        }

        CibleDossierJourDTO cibleDossierJourDTO = (CibleDossierJourDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, cibleDossierJourDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CibleDossierJourDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", majDate='" + getMajDate() + "'" +
            ", numMaj=" + getNumMaj() +
            ", dossier=" + getDossier() +
            "}";
    }
}
