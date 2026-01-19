package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.nova.domain.enumeration.OrigineAction;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A HistoriqueAction.
 */
@Table("historique_action")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HistoriqueAction implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("code_orga")
    private String codeOrga;

    @Column("libelle")
    private String libelle;

    @Column("detail")
    private String detail;

    @Column("valeur_av")
    private String valeurAv;

    @Column("valeur_ap")
    private String valeurAp;

    @Column("date")
    private LocalTime date;

    @Column("origine")
    private OrigineAction origine;

    @Column("cd_agent")
    private String cdAgent;

    @Column("user_creation")
    private String userCreation;

    @Column("time_creation")
    private LocalTime timeCreation;

    @Column("user_maj")
    private String userMaj;

    @Column("time_maj")
    private LocalTime timeMaj;

    @Column("num_maj")
    private Integer numMaj;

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

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "dossier" }, allowSetters = true)
    private Demarche demarche;

    @Column("dossier_id")
    private Long dossierId;

    @Column("demarche_id")
    private Long demarcheId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public HistoriqueAction id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeOrga() {
        return this.codeOrga;
    }

    public HistoriqueAction codeOrga(String codeOrga) {
        this.setCodeOrga(codeOrga);
        return this;
    }

    public void setCodeOrga(String codeOrga) {
        this.codeOrga = codeOrga;
    }

    public String getLibelle() {
        return this.libelle;
    }

    public HistoriqueAction libelle(String libelle) {
        this.setLibelle(libelle);
        return this;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDetail() {
        return this.detail;
    }

    public HistoriqueAction detail(String detail) {
        this.setDetail(detail);
        return this;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public String getValeurAv() {
        return this.valeurAv;
    }

    public HistoriqueAction valeurAv(String valeurAv) {
        this.setValeurAv(valeurAv);
        return this;
    }

    public void setValeurAv(String valeurAv) {
        this.valeurAv = valeurAv;
    }

    public String getValeurAp() {
        return this.valeurAp;
    }

    public HistoriqueAction valeurAp(String valeurAp) {
        this.setValeurAp(valeurAp);
        return this;
    }

    public void setValeurAp(String valeurAp) {
        this.valeurAp = valeurAp;
    }

    public LocalTime getDate() {
        return this.date;
    }

    public HistoriqueAction date(LocalTime date) {
        this.setDate(date);
        return this;
    }

    public void setDate(LocalTime date) {
        this.date = date;
    }

    public OrigineAction getOrigine() {
        return this.origine;
    }

    public HistoriqueAction origine(OrigineAction origine) {
        this.setOrigine(origine);
        return this;
    }

    public void setOrigine(OrigineAction origine) {
        this.origine = origine;
    }

    public String getCdAgent() {
        return this.cdAgent;
    }

    public HistoriqueAction cdAgent(String cdAgent) {
        this.setCdAgent(cdAgent);
        return this;
    }

    public void setCdAgent(String cdAgent) {
        this.cdAgent = cdAgent;
    }

    public String getUserCreation() {
        return this.userCreation;
    }

    public HistoriqueAction userCreation(String userCreation) {
        this.setUserCreation(userCreation);
        return this;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }

    public LocalTime getTimeCreation() {
        return this.timeCreation;
    }

    public HistoriqueAction timeCreation(LocalTime timeCreation) {
        this.setTimeCreation(timeCreation);
        return this;
    }

    public void setTimeCreation(LocalTime timeCreation) {
        this.timeCreation = timeCreation;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public HistoriqueAction userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public HistoriqueAction timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public HistoriqueAction numMaj(Integer numMaj) {
        this.setNumMaj(numMaj);
        return this;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public Dossier getDossier() {
        return this.dossier;
    }

    public void setDossier(Dossier dossier) {
        this.dossier = dossier;
        this.dossierId = dossier != null ? dossier.getId() : null;
    }

    public HistoriqueAction dossier(Dossier dossier) {
        this.setDossier(dossier);
        return this;
    }

    public Demarche getDemarche() {
        return this.demarche;
    }

    public void setDemarche(Demarche demarche) {
        this.demarche = demarche;
        this.demarcheId = demarche != null ? demarche.getId() : null;
    }

    public HistoriqueAction demarche(Demarche demarche) {
        this.setDemarche(demarche);
        return this;
    }

    public Long getDossierId() {
        return this.dossierId;
    }

    public void setDossierId(Long dossier) {
        this.dossierId = dossier;
    }

    public Long getDemarcheId() {
        return this.demarcheId;
    }

    public void setDemarcheId(Long demarche) {
        this.demarcheId = demarche;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HistoriqueAction)) {
            return false;
        }
        return getId() != null && getId().equals(((HistoriqueAction) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HistoriqueAction{" +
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
            "}";
    }
}
