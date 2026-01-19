package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.HistoriqueAction;
import com.mycompany.nova.domain.enumeration.OrigineAction;
import io.r2dbc.spi.Row;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link HistoriqueAction}, with proper type conversions.
 */
@Service
public class HistoriqueActionRowMapper implements BiFunction<Row, String, HistoriqueAction> {

    private final ColumnConverter converter;

    public HistoriqueActionRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link HistoriqueAction} stored in the database.
     */
    @Override
    public HistoriqueAction apply(Row row, String prefix) {
        HistoriqueAction entity = new HistoriqueAction();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setCodeOrga(converter.fromRow(row, prefix + "_code_orga", String.class));
        entity.setLibelle(converter.fromRow(row, prefix + "_libelle", String.class));
        entity.setDetail(converter.fromRow(row, prefix + "_detail", String.class));
        entity.setValeurAv(converter.fromRow(row, prefix + "_valeur_av", String.class));
        entity.setValeurAp(converter.fromRow(row, prefix + "_valeur_ap", String.class));
        entity.setDate(converter.fromRow(row, prefix + "_date", LocalTime.class));
        entity.setOrigine(converter.fromRow(row, prefix + "_origine", OrigineAction.class));
        entity.setCdAgent(converter.fromRow(row, prefix + "_cd_agent", String.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setDossierId(converter.fromRow(row, prefix + "_dossier_id", Long.class));
        entity.setDemarcheId(converter.fromRow(row, prefix + "_demarche_id", Long.class));
        return entity;
    }
}
