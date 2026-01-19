package com.mycompany.nova.service.dto;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.EtudeSolvabilite} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EtudeSolvabiliteDTO implements Serializable {

    private Long id;

    private String userCreation;

    private LocalTime timeCreation;

    private DossierDTO dossier;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EtudeSolvabiliteDTO)) {
            return false;
        }

        EtudeSolvabiliteDTO etudeSolvabiliteDTO = (EtudeSolvabiliteDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, etudeSolvabiliteDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EtudeSolvabiliteDTO{" +
            "id=" + getId() +
            ", userCreation='" + getUserCreation() + "'" +
            ", timeCreation='" + getTimeCreation() + "'" +
            ", dossier=" + getDossier() +
            "}";
    }
}
