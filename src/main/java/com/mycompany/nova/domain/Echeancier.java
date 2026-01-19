package com.mycompany.nova.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.nova.domain.enumeration.CodeMotifHorsDecret;
import com.mycompany.nova.domain.enumeration.MotifDette;
import com.mycompany.nova.domain.enumeration.TypeRemboursement;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * A Echeancier.
 */
@Table("echeancier")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Echeancier implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column("id")
    private Long id;

    @Column("montant_rav")
    private BigDecimal montantRAV;

    @Column("montant_penalite")
    private BigDecimal montantPenalite;

    @Column("montant_rfg")
    private BigDecimal montantRFG;

    @Column("code_motif")
    private MotifDette codeMotif;

    @Column("type_remboursement")
    private TypeRemboursement typeRemboursement;

    @Column("code_motif_hors_decret")
    private CodeMotifHorsDecret codeMotifHorsDecret;

    @Column("premier_versement")
    private Boolean premierVersement;

    @Column("dette_sup_bmaf")
    private Boolean detteSupBMAF;

    @Column("time_creation_echeancier")
    private LocalTime timeCreationEcheancier;

    @Column("user_maj")
    private String userMaj;

    @Column("time_maj")
    private LocalTime timeMaj;

    @Column("num_maj")
    private Integer numMaj;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "dossier" }, allowSetters = true)
    private Penalite penalite;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "mois", "dossier" }, allowSetters = true)
    private EtudeSolvabilite etude;

    @org.springframework.data.annotation.Transient
    @JsonIgnoreProperties(value = { "statuts", "echeanciers", "modePaiements", "dossier" }, allowSetters = true)
    private Procedure procedure;

    @Column("penalite_id")
    private Long penaliteId;

    @Column("etude_id")
    private Long etudeId;

    @Column("procedure_id")
    private Long procedureId;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Echeancier id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMontantRAV() {
        return this.montantRAV;
    }

    public Echeancier montantRAV(BigDecimal montantRAV) {
        this.setMontantRAV(montantRAV);
        return this;
    }

    public void setMontantRAV(BigDecimal montantRAV) {
        this.montantRAV = montantRAV != null ? montantRAV.stripTrailingZeros() : null;
    }

    public BigDecimal getMontantPenalite() {
        return this.montantPenalite;
    }

    public Echeancier montantPenalite(BigDecimal montantPenalite) {
        this.setMontantPenalite(montantPenalite);
        return this;
    }

    public void setMontantPenalite(BigDecimal montantPenalite) {
        this.montantPenalite = montantPenalite != null ? montantPenalite.stripTrailingZeros() : null;
    }

    public BigDecimal getMontantRFG() {
        return this.montantRFG;
    }

    public Echeancier montantRFG(BigDecimal montantRFG) {
        this.setMontantRFG(montantRFG);
        return this;
    }

    public void setMontantRFG(BigDecimal montantRFG) {
        this.montantRFG = montantRFG != null ? montantRFG.stripTrailingZeros() : null;
    }

    public MotifDette getCodeMotif() {
        return this.codeMotif;
    }

    public Echeancier codeMotif(MotifDette codeMotif) {
        this.setCodeMotif(codeMotif);
        return this;
    }

    public void setCodeMotif(MotifDette codeMotif) {
        this.codeMotif = codeMotif;
    }

    public TypeRemboursement getTypeRemboursement() {
        return this.typeRemboursement;
    }

    public Echeancier typeRemboursement(TypeRemboursement typeRemboursement) {
        this.setTypeRemboursement(typeRemboursement);
        return this;
    }

    public void setTypeRemboursement(TypeRemboursement typeRemboursement) {
        this.typeRemboursement = typeRemboursement;
    }

    public CodeMotifHorsDecret getCodeMotifHorsDecret() {
        return this.codeMotifHorsDecret;
    }

    public Echeancier codeMotifHorsDecret(CodeMotifHorsDecret codeMotifHorsDecret) {
        this.setCodeMotifHorsDecret(codeMotifHorsDecret);
        return this;
    }

    public void setCodeMotifHorsDecret(CodeMotifHorsDecret codeMotifHorsDecret) {
        this.codeMotifHorsDecret = codeMotifHorsDecret;
    }

    public Boolean getPremierVersement() {
        return this.premierVersement;
    }

    public Echeancier premierVersement(Boolean premierVersement) {
        this.setPremierVersement(premierVersement);
        return this;
    }

    public void setPremierVersement(Boolean premierVersement) {
        this.premierVersement = premierVersement;
    }

    public Boolean getDetteSupBMAF() {
        return this.detteSupBMAF;
    }

    public Echeancier detteSupBMAF(Boolean detteSupBMAF) {
        this.setDetteSupBMAF(detteSupBMAF);
        return this;
    }

    public void setDetteSupBMAF(Boolean detteSupBMAF) {
        this.detteSupBMAF = detteSupBMAF;
    }

    public LocalTime getTimeCreationEcheancier() {
        return this.timeCreationEcheancier;
    }

    public Echeancier timeCreationEcheancier(LocalTime timeCreationEcheancier) {
        this.setTimeCreationEcheancier(timeCreationEcheancier);
        return this;
    }

    public void setTimeCreationEcheancier(LocalTime timeCreationEcheancier) {
        this.timeCreationEcheancier = timeCreationEcheancier;
    }

    public String getUserMaj() {
        return this.userMaj;
    }

    public Echeancier userMaj(String userMaj) {
        this.setUserMaj(userMaj);
        return this;
    }

    public void setUserMaj(String userMaj) {
        this.userMaj = userMaj;
    }

    public LocalTime getTimeMaj() {
        return this.timeMaj;
    }

    public Echeancier timeMaj(LocalTime timeMaj) {
        this.setTimeMaj(timeMaj);
        return this;
    }

    public void setTimeMaj(LocalTime timeMaj) {
        this.timeMaj = timeMaj;
    }

    public Integer getNumMaj() {
        return this.numMaj;
    }

    public Echeancier numMaj(Integer numMaj) {
        this.setNumMaj(numMaj);
        return this;
    }

    public void setNumMaj(Integer numMaj) {
        this.numMaj = numMaj;
    }

    public Penalite getPenalite() {
        return this.penalite;
    }

    public void setPenalite(Penalite penalite) {
        this.penalite = penalite;
        this.penaliteId = penalite != null ? penalite.getId() : null;
    }

    public Echeancier penalite(Penalite penalite) {
        this.setPenalite(penalite);
        return this;
    }

    public EtudeSolvabilite getEtude() {
        return this.etude;
    }

    public void setEtude(EtudeSolvabilite etudeSolvabilite) {
        this.etude = etudeSolvabilite;
        this.etudeId = etudeSolvabilite != null ? etudeSolvabilite.getId() : null;
    }

    public Echeancier etude(EtudeSolvabilite etudeSolvabilite) {
        this.setEtude(etudeSolvabilite);
        return this;
    }

    public Procedure getProcedure() {
        return this.procedure;
    }

    public void setProcedure(Procedure procedure) {
        this.procedure = procedure;
        this.procedureId = procedure != null ? procedure.getId() : null;
    }

    public Echeancier procedure(Procedure procedure) {
        this.setProcedure(procedure);
        return this;
    }

    public Long getPenaliteId() {
        return this.penaliteId;
    }

    public void setPenaliteId(Long penalite) {
        this.penaliteId = penalite;
    }

    public Long getEtudeId() {
        return this.etudeId;
    }

    public void setEtudeId(Long etudeSolvabilite) {
        this.etudeId = etudeSolvabilite;
    }

    public Long getProcedureId() {
        return this.procedureId;
    }

    public void setProcedureId(Long procedure) {
        this.procedureId = procedure;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Echeancier)) {
            return false;
        }
        return getId() != null && getId().equals(((Echeancier) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Echeancier{" +
            "id=" + getId() +
            ", montantRAV=" + getMontantRAV() +
            ", montantPenalite=" + getMontantPenalite() +
            ", montantRFG=" + getMontantRFG() +
            ", codeMotif='" + getCodeMotif() + "'" +
            ", typeRemboursement='" + getTypeRemboursement() + "'" +
            ", codeMotifHorsDecret='" + getCodeMotifHorsDecret() + "'" +
            ", premierVersement='" + getPremierVersement() + "'" +
            ", detteSupBMAF='" + getDetteSupBMAF() + "'" +
            ", timeCreationEcheancier='" + getTimeCreationEcheancier() + "'" +
            ", userMaj='" + getUserMaj() + "'" +
            ", timeMaj='" + getTimeMaj() + "'" +
            ", numMaj=" + getNumMaj() +
            "}";
    }
}
