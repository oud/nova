package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.Procedure;
import com.mycompany.nova.domain.enumeration.ProcedureNature;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link Procedure}, with proper type conversions.
 */
@Service
public class ProcedureRowMapper implements BiFunction<Row, String, Procedure> {

    private final ColumnConverter converter;

    public ProcedureRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link Procedure} stored in the database.
     */
    @Override
    public Procedure apply(Row row, String prefix) {
        Procedure entity = new Procedure();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setRang(converter.fromRow(row, prefix + "_rang", Integer.class));
        entity.setNature(converter.fromRow(row, prefix + "_nature", ProcedureNature.class));
        entity.setDateInit(converter.fromRow(row, prefix + "_date_init", LocalDate.class));
        entity.setDateSusp(converter.fromRow(row, prefix + "_date_susp", LocalDate.class));
        entity.setDateCloture(converter.fromRow(row, prefix + "_date_cloture", LocalDate.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setDossierId(converter.fromRow(row, prefix + "_dossier_id", Long.class));
        return entity;
    }
}
