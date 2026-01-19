package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.EtatDetteCreance;
import com.mycompany.nova.domain.enumeration.TypeCreance;
import io.r2dbc.spi.Row;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link EtatDetteCreance}, with proper type conversions.
 */
@Service
public class EtatDetteCreanceRowMapper implements BiFunction<Row, String, EtatDetteCreance> {

    private final ColumnConverter converter;

    public EtatDetteCreanceRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link EtatDetteCreance} stored in the database.
     */
    @Override
    public EtatDetteCreance apply(Row row, String prefix) {
        EtatDetteCreance entity = new EtatDetteCreance();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setTypeCreance(converter.fromRow(row, prefix + "_type_creance", TypeCreance.class));
        entity.setMontantRecouvreInitial(converter.fromRow(row, prefix + "_montant_recouvre_initial", BigDecimal.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setEcheancierId(converter.fromRow(row, prefix + "_echeancier_id", Long.class));
        return entity;
    }
}
