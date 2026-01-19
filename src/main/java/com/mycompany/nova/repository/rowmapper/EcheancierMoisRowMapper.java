package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.EcheancierMois;
import com.mycompany.nova.domain.enumeration.StatutEcheancierMois;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link EcheancierMois}, with proper type conversions.
 */
@Service
public class EcheancierMoisRowMapper implements BiFunction<Row, String, EcheancierMois> {

    private final ColumnConverter converter;

    public EcheancierMoisRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link EcheancierMois} stored in the database.
     */
    @Override
    public EcheancierMois apply(Row row, String prefix) {
        EcheancierMois entity = new EcheancierMois();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setMois(converter.fromRow(row, prefix + "_mois", LocalDate.class));
        entity.setCreancesVisiblesRecouvrees(converter.fromRow(row, prefix + "_creances_visibles_recouvrees", Boolean.class));
        entity.setCdStatutActuel(converter.fromRow(row, prefix + "_cd_statut_actuel", StatutEcheancierMois.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setEcheancierId(converter.fromRow(row, prefix + "_echeancier_id", Long.class));
        return entity;
    }
}
