package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.StatutProcedure;
import com.mycompany.nova.domain.enumeration.ProcedureMotif;
import com.mycompany.nova.domain.enumeration.ProcedureStatut;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link StatutProcedure}, with proper type conversions.
 */
@Service
public class StatutProcedureRowMapper implements BiFunction<Row, String, StatutProcedure> {

    private final ColumnConverter converter;

    public StatutProcedureRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link StatutProcedure} stored in the database.
     */
    @Override
    public StatutProcedure apply(Row row, String prefix) {
        StatutProcedure entity = new StatutProcedure();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setStatut(converter.fromRow(row, prefix + "_statut", ProcedureStatut.class));
        entity.setMotif(converter.fromRow(row, prefix + "_motif", ProcedureMotif.class));
        entity.setDateDebut(converter.fromRow(row, prefix + "_date_debut", LocalDate.class));
        entity.setDateFin(converter.fromRow(row, prefix + "_date_fin", LocalDate.class));
        entity.setCommentaire(converter.fromRow(row, prefix + "_commentaire", String.class));
        entity.setMotifDetailCloPro(converter.fromRow(row, prefix + "_motif_detail_clo_pro", String.class));
        entity.setFlagIfEnCours(converter.fromRow(row, prefix + "_flag_if_en_cours", Boolean.class));
        entity.setFlagEnvoiCourrier(converter.fromRow(row, prefix + "_flag_envoi_courrier", Boolean.class));
        entity.setCdAgent(converter.fromRow(row, prefix + "_cd_agent", String.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setProcedureId(converter.fromRow(row, prefix + "_procedure_id", Long.class));
        return entity;
    }
}
