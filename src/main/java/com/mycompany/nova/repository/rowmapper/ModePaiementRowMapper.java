package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.ModePaiement;
import com.mycompany.nova.domain.enumeration.ModalitePaiement;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link ModePaiement}, with proper type conversions.
 */
@Service
public class ModePaiementRowMapper implements BiFunction<Row, String, ModePaiement> {

    private final ColumnConverter converter;

    public ModePaiementRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link ModePaiement} stored in the database.
     */
    @Override
    public ModePaiement apply(Row row, String prefix) {
        ModePaiement entity = new ModePaiement();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setCode(converter.fromRow(row, prefix + "_code", ModalitePaiement.class));
        entity.setDateEffet(converter.fromRow(row, prefix + "_date_effet", LocalDate.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        entity.setDossierId(converter.fromRow(row, prefix + "_dossier_id", Long.class));
        entity.setProcedureId(converter.fromRow(row, prefix + "_procedure_id", Long.class));
        return entity;
    }
}
