package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.EcheancierMoisStatutHisto;
import com.mycompany.nova.domain.enumeration.StatutEcheancierMois;
import io.r2dbc.spi.Row;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link EcheancierMoisStatutHisto}, with proper type conversions.
 */
@Service
public class EcheancierMoisStatutHistoRowMapper implements BiFunction<Row, String, EcheancierMoisStatutHisto> {

    private final ColumnConverter converter;

    public EcheancierMoisStatutHistoRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link EcheancierMoisStatutHisto} stored in the database.
     */
    @Override
    public EcheancierMoisStatutHisto apply(Row row, String prefix) {
        EcheancierMoisStatutHisto entity = new EcheancierMoisStatutHisto();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setCdStatut(converter.fromRow(row, prefix + "_cd_statut", StatutEcheancierMois.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        return entity;
    }
}
