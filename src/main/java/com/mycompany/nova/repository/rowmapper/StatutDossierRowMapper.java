package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.StatutDossier;
import com.mycompany.nova.domain.enumeration.DossierStatut;
import com.mycompany.nova.domain.enumeration.StatutDossierMotif;
import io.r2dbc.spi.Row;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link StatutDossier}, with proper type conversions.
 */
@Service
public class StatutDossierRowMapper implements BiFunction<Row, String, StatutDossier> {

    private final ColumnConverter converter;

    public StatutDossierRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link StatutDossier} stored in the database.
     */
    @Override
    public StatutDossier apply(Row row, String prefix) {
        StatutDossier entity = new StatutDossier();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setDateDebut(converter.fromRow(row, prefix + "_date_debut", LocalTime.class));
        entity.setDateFin(converter.fromRow(row, prefix + "_date_fin", LocalTime.class));
        entity.setCodeStatut(converter.fromRow(row, prefix + "_code_statut", DossierStatut.class));
        entity.setMotif(converter.fromRow(row, prefix + "_motif", StatutDossierMotif.class));
        entity.setCdAgent(converter.fromRow(row, prefix + "_cd_agent", String.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setDossierId(converter.fromRow(row, prefix + "_dossier_id", Long.class));
        return entity;
    }
}
