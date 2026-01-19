package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.Demarche;
import com.mycompany.nova.domain.enumeration.DemarcheStatut;
import com.mycompany.nova.domain.enumeration.OrigineDemarche;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link Demarche}, with proper type conversions.
 */
@Service
public class DemarcheRowMapper implements BiFunction<Row, String, Demarche> {

    private final ColumnConverter converter;

    public DemarcheRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link Demarche} stored in the database.
     */
    @Override
    public Demarche apply(Row row, String prefix) {
        Demarche entity = new Demarche();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setDate(converter.fromRow(row, prefix + "_date", LocalDate.class));
        entity.setNumero(converter.fromRow(row, prefix + "_numero", String.class));
        entity.setOrigine(converter.fromRow(row, prefix + "_origine", OrigineDemarche.class));
        entity.setStatut(converter.fromRow(row, prefix + "_statut", DemarcheStatut.class));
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
