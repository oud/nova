package com.mycompany.nova.service.dto;

import com.mycompany.nova.domain.enumeration.CodeMotifHorsDecret;
import com.mycompany.nova.domain.enumeration.MotifDette;
import com.mycompany.nova.domain.enumeration.TypeRemboursement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.nova.domain.Echeancier} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EcheancierDTO implements Serializable {

    private Long id;

    private BigDecimal montantRAV;

    private BigDecimal montantPenalite;

    private BigDecimal montantRFG;

    private MotifDette codeMotif;

    private TypeRemboursement typeRemboursement;

    private CodeMotifHorsDecret codeMotifHorsDecret;

    private Boolean premierVersement;

    private Boolean detteSupBMAF;

    private LocalTime timeCreationEcheancier;

    private String userMaj;

    private LocalTime timeMaj;

    private Integer numMaj;

    private PenaliteDTO penalite;

    private EtudeSolvabiliteDTO etude;

    private ProcedureDTO procedure;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMontantRAV() {
        return montantRAV;
    }

    public void setMontantRAV(BigDecimal montantRAV) {
        this.montantRAV = montantRAV;
    }

    public BigDecimal getMontantPenalite() {
        return montantPenalite;
    }

    public void setMontantPenalite(BigDecimal montantPenalite) {
        this.montantPenalite = montantPenalite;
    }

    public BigDecimal getMontantRFG() {
        return montantRFG;
    }

    public void setMontantRFG(BigDecimal montantRFG) {
        this.montantRFG = montantRFG;
    }

    public MotifDette getCodeMotif() {
        return codeMotif;
    }

    public void setCodeMotif(MotifDette codeMotif) {
        this.codeMotif = codeMotif;
    }

    public TypeRemboursement getTypeRemboursement() {
        return typeRemboursement;
    }

    public void setTypeRemboursement(TypeRemboursement typeRemboursement) {
        this.typeRemboursement = typeRemboursement;
    }

    public CodeMotifHorsDecret getCodeMotifHorsDecret() {
        return codeMotifHorsDecret;
    }

    public void setCodeMotifHorsDecret(CodeMotifHorsDecret codeMotifHorsDecret) {
        this.codeMotifHorsDecret = codeMotifHorsDecret;
    }

    public Boolean getPremierVersement() {
        return premierVersement;
    }

    public void setPremierVersement(Boolean premierVersement) {
        this.premierVersement = premierVersement;
    }

    public Boolean getDetteSupBMAF() {
        return detteSupBMAF;
    }

    public void setDetteSupBMAF(Boolean detteSupBMAF) {
        this.detteSupBMAF = detteSupBMAF;
    }

    public LocalTime getTimeCreationEcheancier() {
        return timeCreationEcheancier;
    }

    public void setTimeCreationEcheancier(LocalTime timeCreationEcheancier) {
        this.timeCreationEcheancier = timeCreationEcheancier;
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

    public PenaliteDTO getPenalite() {
        return penalite;
    }

    public void setPenalite(PenaliteDTO penalite) {
        this.penalite = penalite;
    }

    public EtudeSolvabiliteDTO getEtude() {
        return etude;
    }

    public void setEtude(EtudeSolvabiliteDTO etude) {
        this.etude = etude;
    }

    public ProcedureDTO getProcedure() {
        return procedure;
    }

    public void setProcedure(ProcedureDTO procedure) {
        this.procedure = procedure;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EcheancierDTO)) {
            return false;
        }

        EcheancierDTO echeancierDTO = (EcheancierDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, echeancierDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EcheancierDTO{" +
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
            ", penalite=" + getPenalite() +
            ", etude=" + getEtude() +
            ", procedure=" + getProcedure() +
            "}";
    }
}
