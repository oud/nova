package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.EtatDetteMois;
import io.r2dbc.spi.Row;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link EtatDetteMois}, with proper type conversions.
 */
@Service
public class EtatDetteMoisRowMapper implements BiFunction<Row, String, EtatDetteMois> {

    private final ColumnConverter converter;

    public EtatDetteMoisRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link EtatDetteMois} stored in the database.
     */
    @Override
    public EtatDetteMois apply(Row row, String prefix) {
        EtatDetteMois entity = new EtatDetteMois();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setMois(converter.fromRow(row, prefix + "_mois", LocalDate.class));
        entity.setMontantPADu(converter.fromRow(row, prefix + "_montant_pa_du", BigDecimal.class));
        entity.setMontantPAVerse(converter.fromRow(row, prefix + "_montant_pa_verse", BigDecimal.class));
        entity.setMontantASFR(converter.fromRow(row, prefix + "_montant_asfr", BigDecimal.class));
        entity.setAsfrSaisie(converter.fromRow(row, prefix + "_asfr_saisie", Boolean.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setEcheancierId(converter.fromRow(row, prefix + "_echeancier_id", Long.class));
        entity.setDossierId(converter.fromRow(row, prefix + "_dossier_id", Long.class));
        return entity;
    }
}
