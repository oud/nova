package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.Penalite;
import com.mycompany.nova.domain.enumeration.CodeMotifAnnulationPenalite;
import com.mycompany.nova.domain.enumeration.CodeMotifRemisePenalite;
import io.r2dbc.spi.Row;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link Penalite}, with proper type conversions.
 */
@Service
public class PenaliteRowMapper implements BiFunction<Row, String, Penalite> {

    private final ColumnConverter converter;

    public PenaliteRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link Penalite} stored in the database.
     */
    @Override
    public Penalite apply(Row row, String prefix) {
        Penalite entity = new Penalite();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setMtImplante(converter.fromRow(row, prefix + "_mt_implante", BigDecimal.class));
        entity.setMtRemise(converter.fromRow(row, prefix + "_mt_remise", BigDecimal.class));
        entity.setSolde(converter.fromRow(row, prefix + "_solde", BigDecimal.class));
        entity.setDtPenalite(converter.fromRow(row, prefix + "_dt_penalite", LocalDate.class));
        entity.setDtLimite(converter.fromRow(row, prefix + "_dt_limite", LocalDate.class));
        entity.setDtRecours(converter.fromRow(row, prefix + "_dt_recours", LocalDate.class));
        entity.setMotifRemise(converter.fromRow(row, prefix + "_motif_remise", CodeMotifRemisePenalite.class));
        entity.setCommentaireRemise(converter.fromRow(row, prefix + "_commentaire_remise", String.class));
        entity.setDtDecisionRemise(converter.fromRow(row, prefix + "_dt_decision_remise", LocalDate.class));
        entity.setAccordRemise(converter.fromRow(row, prefix + "_accord_remise", Boolean.class));
        entity.setDtAnnulation(converter.fromRow(row, prefix + "_dt_annulation", LocalDate.class));
        entity.setMotifAnnulation(converter.fromRow(row, prefix + "_motif_annulation", CodeMotifAnnulationPenalite.class));
        entity.setCommentaireAnnulation(converter.fromRow(row, prefix + "_commentaire_annulation", String.class));
        entity.setDtAnnulationRemise(converter.fromRow(row, prefix + "_dt_annulation_remise", LocalDate.class));
        entity.setCdAgent(converter.fromRow(row, prefix + "_cd_agent", String.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setDossierId(converter.fromRow(row, prefix + "_dossier_id", Long.class));
        return entity;
    }
}
