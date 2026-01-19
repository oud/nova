package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.EtudeSolvabilite;
import io.r2dbc.spi.Row;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link EtudeSolvabilite}, with proper type conversions.
 */
@Service
public class EtudeSolvabiliteRowMapper implements BiFunction<Row, String, EtudeSolvabilite> {

    private final ColumnConverter converter;

    public EtudeSolvabiliteRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link EtudeSolvabilite} stored in the database.
     */
    @Override
    public EtudeSolvabilite apply(Row row, String prefix) {
        EtudeSolvabilite entity = new EtudeSolvabilite();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setDossierId(converter.fromRow(row, prefix + "_dossier_id", Long.class));
        return entity;
    }
}
