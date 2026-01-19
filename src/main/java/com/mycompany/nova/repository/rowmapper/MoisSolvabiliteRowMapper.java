package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.MoisSolvabilite;
import com.mycompany.nova.domain.enumeration.CodeEtatSolvabilite;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link MoisSolvabilite}, with proper type conversions.
 */
@Service
public class MoisSolvabiliteRowMapper implements BiFunction<Row, String, MoisSolvabilite> {

    private final ColumnConverter converter;

    public MoisSolvabiliteRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link MoisSolvabilite} stored in the database.
     */
    @Override
    public MoisSolvabilite apply(Row row, String prefix) {
        MoisSolvabilite entity = new MoisSolvabilite();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setMois(converter.fromRow(row, prefix + "_mois", LocalDate.class));
        entity.setCodeEtat(converter.fromRow(row, prefix + "_code_etat", CodeEtatSolvabilite.class));
        entity.setCdAgent(converter.fromRow(row, prefix + "_cd_agent", String.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setEtudeSolvabiliteId(converter.fromRow(row, prefix + "_etude_solvabilite_id", Long.class));
        return entity;
    }
}
