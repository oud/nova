package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.CibleDossierJour;
import com.mycompany.nova.domain.enumeration.CodeCible;
import io.r2dbc.spi.Row;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link CibleDossierJour}, with proper type conversions.
 */
@Service
public class CibleDossierJourRowMapper implements BiFunction<Row, String, CibleDossierJour> {

    private final ColumnConverter converter;

    public CibleDossierJourRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link CibleDossierJour} stored in the database.
     */
    @Override
    public CibleDossierJour apply(Row row, String prefix) {
        CibleDossierJour entity = new CibleDossierJour();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setCode(converter.fromRow(row, prefix + "_code", CodeCible.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setMajDate(converter.fromRow(row, prefix + "_maj_date", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setDossierId(converter.fromRow(row, prefix + "_dossier_id", Long.class));
        return entity;
    }
}
