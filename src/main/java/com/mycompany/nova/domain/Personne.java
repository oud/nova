package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.nova.domain.enumeration.OrganismeRattachement;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A Personne.
 */
@Table("personne")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Personne implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("nir")
    private String nir;

    @Column("cle_nir")
    private String cleNir;

    @Column("num_alloc_cristal")
    private Integer numAllocCristal;

    @Column("num_pers_cristal")
    private Integer numPersCristal;

    @Column("cd_organisme")
    private String cdOrganisme;

    @Column("type_organisme")
    private OrganismeRattachement typeOrganisme;

    @Column("num_interne_tiers")
    private Integer numInterneTiers;

    @Column("num_tiers")
    private Integer numTiers;

    @Column("rang_fonction_tiers")
    private Integer rangFonctionTiers;

    @Column("dtd_sitfam")
    private LocalDate dtdSitfam;

    @Column("cd_sitfam")
    private String cdSitfam;

    @Column("cd_nationalite")
    private String cdNationalite;

    @Column("user_maj")
    private String userMaj;

    @Column("time_maj")
    private LocalTime timeMaj;

    @Column("num_maj")
    private Integer numMaj;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "dossier", "personne" }, allowSetters = true)
    private Set<InfosBancairesHisto> infosBancaires = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Personne id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNir() {
        return this.nir;
    }

    public Personne nir(String nir) {
        this.setNir(nir);
        return this;
    }

    public void setNir(String nir) {
        this.nir = nir;
    }

    public String getCleNir() {
        return this.cleNir;
    }

    public Personne cleNir(String cleNir) {
        this.setCleNir(cleNir);
        return this;
    }

    public void setCleNir(String cleNir) {
        this.cleNir = cleNir;
    }

    public Integer getNumAllocCristal() {
        return this.numAllocCristal;
    }

    public Personne numAllocCristal(Integer numAllocCristal) {
        this.setNumAllocCristal(numAllocCristal);
        return this;
    }

    public void setNumAllocCristal(Integer numAllocCristal) {
        this.numAllocCristal = numAllocCristal;
    }

    public Integer getNumPersCristal() {
        return this.numPersCristal;
    }

    public Personne numPersCristal(Integer numPersCristal) {
        this.setNumPersCristal(numPersCristal);
        return this;
    }

    public void setNumPersCristal(Integer numPersCristal) {
        this.numPersCristal = numPersCristal;
    }

    public String getCdOrganisme() {
        return this.cdOrganisme;
    }

    public Personne cdOrganisme(String cdOrganisme) {
        this.setCdOrganisme(cdOrganisme);
        return this;
    }

    public void setCdOrganisme(String cdOrganisme) {
        this.cdOrganisme = cdOrganisme;
    }

    public OrganismeRattachement getTypeOrganisme() {
        return this.typeOrganisme;
    }

    public Personne typeOrganisme(OrganismeRattachement typeOrganisme) {
        this.setTypeOrganisme(typeOrganisme);
        return this;
    }

    public void setTypeOrganisme(OrganismeRattachement typeOrganisme) {
        this.typeOrganisme = typeOrganisme;
    }

    public Integer getNumInterneTiers() {
        return this.numInterneTiers;
    }

    public Personne numInterneTiers(Integer numInterneTiers) {
        this.setNumInterneTiers(numInterneTiers);
        return this;
    }

    public void setNumInterneTiers(Integer numInterneTiers) {
        this.numInterneTiers = numInterneTiers;
    }

    public Integer getNumTiers() {
        return this.numTiers;
    }

    public Personne numTiers(Integer numTiers) {
        this.setNumTiers(numTiers);
        return this;
    }

    public void setNumTiers(Integer numTiers) {
        this.numTiers = numTiers;
    }

    public Integer getRangFonctionTiers() {
        return this.rangFonctionTiers;
    }

    public Personne rangFonctionTiers(Integer rangFonctionTiers) {
        this.setRangFonctionTiers(rangFonctionTiers);
        return this;
    }

    public void setRangFonctionTiers(Integer rangFonctionTiers) {
        this.rangFonctionTiers = rangFonctionTiers;
    }

    public LocalDate getDtdSitfam() {
        return this.dtdSitfam;
    }

    public Personne dtdSitfam(LocalDate dtdSitfam) {
        this.setDtdSitfam(dtdSitfam);
        return this;
    }

    public void setDtdSitfam(LocalDate dtdSitfam) {
        this.dtdSitfam = dtdSitfam;
    }

    public String getCdSitfam() {
        return this.cdSitfam;
    }

    public Personne cdSitfam(String cdSitfam) {
        this.setCdSitfam(cdSitfam);
        return this;
    }

    public void setCdSitfam(String cdSitfam) {
        this.cdSitfam = cdSitfam;
    }

    public String getCdNationalite() {
        return this.cdNationalite;
    }

    public Personne cdNationalite(String cdNationalite) {
        this.setCdNationalite(cdNationalite);
        return this;
    }

    public void setCdNationalite(String cdNationalite) {
        this.cdNationalite = cdNationalite;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public Personne userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public Personne timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public Personne numMaj(Integer numMaj) {
        this.setNumMaj(numMaj);
        return this;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public Set<InfosBancairesHisto> getInfosBancaires() {
        return this.infosBancaires;
    }

    public void setInfosBancaires(Set<InfosBancairesHisto> infosBancairesHistos) {
        if (this.infosBancaires != null) {
            this.infosBancaires.forEach(i -> i.setPersonne(null));
        }
        if (infosBancairesHistos != null) {
            infosBancairesHistos.forEach(i -> i.setPersonne(this));
        }
        this.infosBancaires = infosBancairesHistos;
    }

    public Personne infosBancaires(Set<InfosBancairesHisto> infosBancairesHistos) {
        this.setInfosBancaires(infosBancairesHistos);
        return this;
    }

    public Personne addInfosBancaires(InfosBancairesHisto infosBancairesHisto) {
        this.infosBancaires.add(infosBancairesHisto);
        infosBancairesHisto.setPersonne(this);
        return this;
    }

    public Personne removeInfosBancaires(InfosBancairesHisto infosBancairesHisto) {
        this.infosBancaires.remove(infosBancairesHisto);
        infosBancairesHisto.setPersonne(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Personne)) {
            return false;
        }
        return getId() != null && getId().equals(((Personne) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Personne{" +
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
