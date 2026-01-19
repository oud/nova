package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.Beneficiaire;
import io.r2dbc.spi.Row;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link Beneficiaire}, with proper type conversions.
 */
@Service
public class BeneficiaireRowMapper implements BiFunction<Row, String, Beneficiaire> {

    private final ColumnConverter converter;

    public BeneficiaireRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link Beneficiaire} stored in the database.
     */
    @Override
    public Beneficiaire apply(Row row, String prefix) {
        Beneficiaire entity = new Beneficiaire();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setMontantBasePA(converter.fromRow(row, prefix + "_montant_base_pa", BigDecimal.class));
        entity.setDateSortie(converter.fromRow(row, prefix + "_date_sortie", LocalDate.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setTitreExecutoireId(converter.fromRow(row, prefix + "_titre_executoire_id", Long.class));
        entity.setPersonneId(converter.fromRow(row, prefix + "_personne_id", Long.class));
        return entity;
    }
}
