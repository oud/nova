package com.mycompany.nova.repository.rowmapper;

import com.mycompany.nova.domain.Personne;
import com.mycompany.nova.domain.enumeration.OrganismeRattachement;
import io.r2dbc.spi.Row;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.BiFunction;
import org.springframework.stereotype.Service;

/**
 * Converter between {@link Row} to {@link Personne}, with proper type conversions.
 */
@Service
public class PersonneRowMapper implements BiFunction<Row, String, Personne> {

    private final ColumnConverter converter;

    public PersonneRowMapper(ColumnConverter converter) {
        this.converter = converter;
    }

    /**
     * Take a {@link Row} and a column prefix, and extract all the fields.
     * @return the {@link Personne} stored in the database.
     */
    @Override
    public Personne apply(Row row, String prefix) {
        Personne entity = new Personne();
        entity.setId(converter.fromRow(row, prefix + "_id", Long.class));
        entity.setNir(converter.fromRow(row, prefix + "_nir", String.class));
        entity.setCleNir(converter.fromRow(row, prefix + "_cle_nir", String.class));
        entity.setNumAllocCristal(converter.fromRow(row, prefix + "_num_alloc_cristal", Integer.class));
        entity.setNumPersCristal(converter.fromRow(row, prefix + "_num_pers_cristal", Integer.class));
        entity.setCdOrganisme(converter.fromRow(row, prefix + "_cd_organisme", String.class));
        entity.setTypeOrganisme(converter.fromRow(row, prefix + "_type_organisme", OrganismeRattachement.class));
        entity.setNumInterneTiers(converter.fromRow(row, prefix + "_num_interne_tiers", Integer.class));
        entity.setNumTiers(converter.fromRow(row, prefix + "_num_tiers", Integer.class));
        entity.setRangFonctionTiers(converter.fromRow(row, prefix + "_rang_fonction_tiers", Integer.class));
        entity.setDtdSitfam(converter.fromRow(row, prefix + "_dtd_sitfam", LocalDate.class));
        entity.setCdSitfam(converter.fromRow(row, prefix + "_cd_sitfam", String.class));
        entity.setCdNationalite(converter.fromRow(row, prefix + "_cd_nationalite", String.class));
        entity.setUserMaj(converter.fromRow(row, prefix + "_user_maj", String.class));
        entity.setTimeMaj(converter.fromRow(row, prefix + "_time_maj", LocalTime.class));
        entity.setNumMaj(converter.fromRow(row, prefix + "_num_maj", Integer.class));
        return entity;
    }
}
