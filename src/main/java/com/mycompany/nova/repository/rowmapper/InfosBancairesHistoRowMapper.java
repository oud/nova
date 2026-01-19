package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.InfosBancairesHisto;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link InfosBancairesHisto}, with proper type conversions.
 */
@Service
public class InfosBancairesHistoRowMapper implements BiFunction<Row, String, InfosBancairesHisto> {

    private final ColumnConverter converter;

    public InfosBancairesHistoRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link InfosBancairesHisto} stored in the database.
     */
    @Override
    public InfosBancairesHisto apply(Row row, String prefix) {
        InfosBancairesHisto entity = new InfosBancairesHisto();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setTitulaireCompteDebite(converter.fromRow(row, prefix + "_titulaire_compte_debite", String.class));
        entity.setBic(converter.fromRow(row, prefix + "_bic", String.class));
        entity.setIban(converter.fromRow(row, prefix + "_iban", String.class));
        entity.setRumSepa(converter.fromRow(row, prefix + "_rum_sepa", String.class));
        entity.setDtSignatureSepa(converter.fromRow(row, prefix + "_dt_signature_sepa", LocalDate.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setDossierId(converter.fromRow(row, prefix + "_dossier_id", Long.class));
        entity.setPersonneId(converter.fromRow(row, prefix + "_personne_id", Long.class));
        return entity;
    }
}
