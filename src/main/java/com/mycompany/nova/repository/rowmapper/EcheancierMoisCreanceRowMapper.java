package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.EcheancierMoisCreance;
import io.r2dbc.spi.Row;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link EcheancierMoisCreance}, with proper type conversions.
 */
@Service
public class EcheancierMoisCreanceRowMapper implements BiFunction<Row, String, EcheancierMoisCreance> {

    private final ColumnConverter converter;

    public EcheancierMoisCreanceRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link EcheancierMoisCreance} stored in the database.
     */
    @Override
    public EcheancierMoisCreance apply(Row row, String prefix) {
        EcheancierMoisCreance entity = new EcheancierMoisCreance();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setMontantAttendu(converter.fromRow(row, prefix + "_montant_attendu", BigDecimal.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setEcheancierMoisId(converter.fromRow(row, prefix + "_echeancier_mois_id", Long.class));
        return entity;
    }
}
