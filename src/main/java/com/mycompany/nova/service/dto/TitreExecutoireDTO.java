package com.mycompany.nova.service.dto;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.TitreExecutoire} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TitreExecutoireDTO implements Serializable {

    private Long id;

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
        if (!(o instanceof TitreExecutoireDTO)) {
            return false;
        }

        TitreExecutoireDTO titreExecutoireDTO = (TitreExecutoireDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, titreExecutoireDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TitreExecutoireDTO{" +
            "id=" + getId() +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            ", dossier=" + getDossier() +
            "}";
    }
}
