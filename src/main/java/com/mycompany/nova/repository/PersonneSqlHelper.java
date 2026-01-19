package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class PersonneSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("nir", table, columnPrefix + "_nir"));
        columns.add(Column.aliased("cle_nir", table, columnPrefix + "_cle_nir"));
        columns.add(Column.aliased("num_alloc_cristal", table, columnPrefix + "_num_alloc_cristal"));
        columns.add(Column.aliased("num_pers_cristal", table, columnPrefix + "_num_pers_cristal"));
        columns.add(Column.aliased("cd_organisme", table, columnPrefix + "_cd_organisme"));
        columns.add(Column.aliased("type_organisme", table, columnPrefix + "_type_organisme"));
        columns.add(Column.aliased("num_interne_tiers", table, columnPrefix + "_num_interne_tiers"));
        columns.add(Column.aliased("num_tiers", table, columnPrefix + "_num_tiers"));
        columns.add(Column.aliased("rang_fonction_tiers", table, columnPrefix + "_rang_fonction_tiers"));
        columns.add(Column.aliased("dtd_sitfam", table, columnPrefix + "_dtd_sitfam"));
        columns.add(Column.aliased("cd_sitfam", table, columnPrefix + "_cd_sitfam"));
        columns.add(Column.aliased("cd_nationalite", table, columnPrefix + "_cd_nationalite"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        return columns;
    }
}
