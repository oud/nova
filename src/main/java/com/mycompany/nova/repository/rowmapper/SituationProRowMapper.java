package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.SituationPro;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link SituationPro}, with proper type conversions.
 */
@Service
public class SituationProRowMapper implements BiFunction<Row, String, SituationPro> {

    private final ColumnConverter converter;

    public SituationProRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link SituationPro} stored in the database.
     */
    @Override
    public SituationPro apply(Row row, String prefix) {
        SituationPro entity = new SituationPro();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setDateDebut(converter.fromRow(row, prefix + "_date_debut", LocalDate.class));
        entity.setDateFin(converter.fromRow(row, prefix + "_date_fin", LocalDate.class));
        entity.setCode(converter.fromRow(row, prefix + "_code", String.class));
        entity.setCommentaire(converter.fromRow(row, prefix + "_commentaire", String.class));
        entity.setIdDebiteur(converter.fromRow(row, prefix + "_id_debiteur", Long.class));
        entity.setCdAgent(converter.fromRow(row, prefix + "_cd_agent", String.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setDebiteurId(converter.fromRow(row, prefix + "_debiteur_id", Long.class));
        return entity;
    }
}
