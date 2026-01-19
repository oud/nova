package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.Verification;
import com.mycompany.nova.domain.enumeration.MotifVerif;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link Verification}, with proper type conversions.
 */
@Service
public class VerificationRowMapper implements BiFunction<Row, String, Verification> {

    private final ColumnConverter converter;

    public VerificationRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link Verification} stored in the database.
     */
    @Override
    public Verification apply(Row row, String prefix) {
        Verification entity = new Verification();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setMotif(converter.fromRow(row, prefix + "_motif", MotifVerif.class));
        entity.setDateVerif(converter.fromRow(row, prefix + "_date_verif", LocalDate.class));
        entity.setDateEligible(converter.fromRow(row, prefix + "_date_eligible", LocalDate.class));
        entity.setScoreVerif(converter.fromRow(row, prefix + "_score_verif", Integer.class));
        entity.setCodeAgentVerif(converter.fromRow(row, prefix + "_code_agent_verif", String.class));
        entity.setCdAgent(converter.fromRow(row, prefix + "_cd_agent", String.class));
        entity.setUserCreation(converter.fromRow(row, prefix + "_user_creation", String.class));
        entity.setTimeCreation(converter.fromRow(row, prefix + "_time_creation", LocalTime.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        return entity;
    }
}
