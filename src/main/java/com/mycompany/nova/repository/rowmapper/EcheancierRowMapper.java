package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.Echeancier;
import com.mycompany.nova.domain.enumeration.CodeMotifHorsDecret;
import com.mycompany.nova.domain.enumeration.MotifDette;
import com.mycompany.nova.domain.enumeration.TypeRemboursement;
import io.r2dbc.spi.Row;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link Echeancier}, with proper type conversions.
 */
@Service
public class EcheancierRowMapper implements BiFunction<Row, String, Echeancier> {

    private final ColumnConverter converter;

    public EcheancierRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link Echeancier} stored in the database.
     */
    @Override
    public Echeancier apply(Row row, String prefix) {
        Echeancier entity = new Echeancier();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setMontantRAV(converter.fromRow(row, prefix + "_montant_rav", BigDecimal.class));
        entity.setMontantPenalite(converter.fromRow(row, prefix + "_montant_penalite", BigDecimal.class));
        entity.setMontantRFG(converter.fromRow(row, prefix + "_montant_rfg", BigDecimal.class));
        entity.setCodeMotif(converter.fromRow(row, prefix + "_code_motif", MotifDette.class));
        entity.setTypeRemboursement(converter.fromRow(row, prefix + "_type_remboursement", TypeRemboursement.class));
        entity.setCodeMotifHorsDecret(converter.fromRow(row, prefix + "_code_motif_hors_decret", CodeMotifHorsDecret.class));
        entity.setPremierVersement(converter.fromRow(row, prefix + "_premier_versement", Boolean.class));
        entity.setDetteSupBMAF(converter.fromRow(row, prefix + "_dette_sup_bmaf", Boolean.class));
        entity.setTimeCreationEcheancier(converter.fromRow(row, prefix + "_time_creation_echeancier", LocalTime.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setPenaliteId(converter.fromRow(row, prefix + "_penalite_id", Long.class));
        entity.setEtudeId(converter.fromRow(row, prefix + "_etude_id", Long.class));
        entity.setProcedureId(converter.fromRow(row, prefix + "_procedure_id", Long.class));
        return entity;
    }
}
