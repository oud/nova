package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class DemarcheSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("date", table, columnPrefix + "_date"));
        columns.add(Column.aliased("numero", table, columnPrefix + "_numero"));
        columns.add(Column.aliased("origine", table, columnPrefix + "_origine"));
        columns.add(Column.aliased("statut", table, columnPrefix + "_statut"));
        columns.add(Column.aliased("cd_agent", table, columnPrefix + "_cd_agent"));
        columns.add(Column.aliased("user_creation", table, columnPrefix + "_user_creation"));
        columns.add(Column.aliased("time_creation", table, columnPrefix + "_time_creation"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        columns.add(Column.aliased("dossier_id", table, columnPrefix + "_dossier_id"));
        return columns;
    }
}
