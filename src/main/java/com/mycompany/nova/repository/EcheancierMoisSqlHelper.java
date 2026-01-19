package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class EcheancierMoisSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("mois", table, columnPrefix + "_mois"));
        columns.add(Column.aliased("creances_visibles_recouvrees", table, columnPrefix + "_creances_visibles_recouvrees"));
        columns.add(Column.aliased("cd_statut_actuel", table, columnPrefix + "_cd_statut_actuel"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        columns.add(Column.aliased("echeancier_id", table, columnPrefix + "_echeancier_id"));
        return columns;
    }
}
