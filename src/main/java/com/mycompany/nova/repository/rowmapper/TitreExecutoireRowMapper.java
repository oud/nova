package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.TitreExecutoire;
import io.r2dbc.spi.Row;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link TitreExecutoire}, with proper type conversions.
 */
@Service
public class TitreExecutoireRowMapper implements BiFunction<Row, String, TitreExecutoire> {

    private final ColumnConverter converter;

    public TitreExecutoireRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link TitreExecutoire} stored in the database.
     */
    @Override
    public TitreExecutoire apply(Row row, String prefix) {
        TitreExecutoire entity = new TitreExecutoire();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setDossierId(converter.fromRow(row, prefix + "_dossier_id", Long.class));
        return entity;
    }
}
