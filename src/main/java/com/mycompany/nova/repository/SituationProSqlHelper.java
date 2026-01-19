package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class SituationProSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("date_debut", table, columnPrefix + "_date_debut"));
        columns.add(Column.aliased("date_fin", table, columnPrefix + "_date_fin"));
        columns.add(Column.aliased("code", table, columnPrefix + "_code"));
        columns.add(Column.aliased("commentaire", table, columnPrefix + "_commentaire"));
        columns.add(Column.aliased("id_debiteur", table, columnPrefix + "_id_debiteur"));
        columns.add(Column.aliased("cd_agent", table, columnPrefix + "_cd_agent"));
        columns.add(Column.aliased("user_creation", table, columnPrefix + "_user_creation"));
        columns.add(Column.aliased("time_creation", table, columnPrefix + "_time_creation"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        columns.add(Column.aliased("debiteur_id", table, columnPrefix + "_debiteur_id"));
        return columns;
    }
}
