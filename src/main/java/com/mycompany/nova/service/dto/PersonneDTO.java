package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.OrganismeRattachement;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.Personne} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PersonneDTO implements Serializable {

    private Long id;

    private String nir;

    private String cleNir;

    private Integer numAllocCristal;

    private Integer numPersCristal;

    private String cdOrganisme;

    private OrganismeRattachement typeOrganisme;

    private Integer numInterneTiers;

    private Integer numTiers;

    private Integer rangFonctionTiers;

    private LocalDate dtdSitfam;

    private String cdSitfam;

    private String cdNationalite;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNir() {
        return nir;
    }

    public void setNir(String nir) {
        this.nir = nir;
    }

    public String getCleNir() {
        return cleNir;
    }

    public void setCleNir(String cleNir) {
        this.cleNir = cleNir;
    }

    public Integer getNumAllocCristal() {
        return numAllocCristal;
    }

    public void setNumAllocCristal(Integer numAllocCristal) {
        this.numAllocCristal = numAllocCristal;
    }

    public Integer getNumPersCristal() {
        return numPersCristal;
    }

    public void setNumPersCristal(Integer numPersCristal) {
        this.numPersCristal = numPersCristal;
    }

    public String getCdOrganisme() {
        return cdOrganisme;
    }

    public void setCdOrganisme(String cdOrganisme) {
        this.cdOrganisme = cdOrganisme;
    }

    public OrganismeRattachement getTypeOrganisme() {
        return typeOrganisme;
    }

    public void setTypeOrganisme(OrganismeRattachement typeOrganisme) {
        this.typeOrganisme = typeOrganisme;
    }

    public Integer getNumInterneTiers() {
        return numInterneTiers;
    }

    public void setNumInterneTiers(Integer numInterneTiers) {
        this.numInterneTiers = numInterneTiers;
    }

    public Integer getNumTiers() {
        return numTiers;
    }

    public void setNumTiers(Integer numTiers) {
        this.numTiers = numTiers;
    }

    public Integer getRangFonctionTiers() {
        return rangFonctionTiers;
    }

    public void setRangFonctionTiers(Integer rangFonctionTiers) {
        this.rangFonctionTiers = rangFonctionTiers;
    }

    public LocalDate getDtdSitfam() {
        return dtdSitfam;
    }

    public void setDtdSitfam(LocalDate dtdSitfam) {
        this.dtdSitfam = dtdSitfam;
    }

    public String getCdSitfam() {
        return cdSitfam;
    }

    public void setCdSitfam(String cdSitfam) {
        this.cdSitfam = cdSitfam;
    }

    public String getCdNationalite() {
        return cdNationalite;
    }

    public void setCdNationalite(String cdNationalite) {
        this.cdNationalite = cdNationalite;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PersonneDTO)) {
            return false;
        }

        PersonneDTO personneDTO = (PersonneDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, personneDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PersonneDTO{" +
            "id=" + getId() +
            ", nir='" + getNir() + "'" +
            ", cleNir='" + getCleNir() + "'" +
            ", numAllocCristal=" + getNumAllocCristal() +
            ", numPersCristal=" + getNumPersCristal() +
            ", cdOrganisme='" + getCdOrganisme() + "'" +
            ", typeOrganisme='" + getTypeOrganisme() + "'" +
            ", numInterneTiers=" + getNumInterneTiers() +
            ", numTiers=" + getNumTiers() +
            ", rangFonctionTiers=" + getRangFonctionTiers() +
            ", dtdSitfam='" + getDtdSitfam() + "'" +
            ", cdSitfam='" + getCdSitfam() + "'" +
            ", cdNationalite='" + getCdNationalite() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            "}";
    }
}
