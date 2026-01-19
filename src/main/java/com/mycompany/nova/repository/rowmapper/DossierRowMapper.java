package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.Dossier;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link Dossier}, with proper type conversions.
 */
@Service
public class DossierRowMapper implements BiFunction<Row, String, Dossier> {

    private final ColumnConverter converter;

    public DossierRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link Dossier} stored in the database.
     */
    @Override
    public Dossier apply(Row row, String prefix) {
        Dossier entity = new Dossier();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setNumDossierNor(converter.fromRow(row, prefix + "_num_dossier_nor", String.class));
        entity.setNumeroDossierGAIA(converter.fromRow(row, prefix + "_numero_dossier_gaia", String.class));
        entity.setIdentifiantGAIA(converter.fromRow(row, prefix + "_identifiant_gaia", Long.class));
        entity.setDateReceptionNor(converter.fromRow(row, prefix + "_date_reception_nor", LocalDate.class));
        entity.setDateCreation(converter.fromRow(row, prefix + "_date_creation", LocalDate.class));
        entity.setDateTraitement(converter.fromRow(row, prefix + "_date_traitement", LocalDate.class));
        entity.setValidationDateNor(converter.fromRow(row, prefix + "_validation_date_nor", LocalTime.class));
        entity.setCodeOrga(converter.fromRow(row, prefix + "_code_orga", String.class));
        entity.setDosVerrou(converter.fromRow(row, prefix + "_dos_verrou", String.class));
        entity.setDateVerrou(converter.fromRow(row, prefix + "_date_verrou", LocalDate.class));
        entity.setDosEnAttente(converter.fromRow(row, prefix + "_dos_en_attente", String.class));
        entity.setAttentePA(converter.fromRow(row, prefix + "_attente_pa", Boolean.class));
        entity.setTeRetroactif(converter.fromRow(row, prefix + "_te_retroactif", Boolean.class));
        entity.setCdAgent(converter.fromRow(row, prefix + "_cd_agent", String.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setVerificationId(converter.fromRow(row, prefix + "_verification_id", Long.class));
        entity.setDebiteurId(converter.fromRow(row, prefix + "_debiteur_id", Long.class));
        entity.setCreancierId(converter.fromRow(row, prefix + "_creancier_id", Long.class));
        return entity;
    }
}
