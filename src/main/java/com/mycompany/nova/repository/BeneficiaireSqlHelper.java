package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class BeneficiaireSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("montant_base_pa", table, columnPrefix + "_montant_base_pa"));
        columns.add(Column.aliased("date_sortie", table, columnPrefix + "_date_sortie"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        columns.add(Column.aliased("titre_executoire_id", table, columnPrefix + "_titre_executoire_id"));
        columns.add(Column.aliased("personne_id", table, columnPrefix + "_personne_id"));
        return columns;
    }
}
