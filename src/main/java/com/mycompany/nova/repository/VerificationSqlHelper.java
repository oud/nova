package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class VerificationSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("motif", table, columnPrefix + "_motif"));
        columns.add(Column.aliased("date_verif", table, columnPrefix + "_date_verif"));
        columns.add(Column.aliased("date_eligible", table, columnPrefix + "_date_eligible"));
        columns.add(Column.aliased("score_verif", table, columnPrefix + "_score_verif"));
        columns.add(Column.aliased("code_agent_verif", table, columnPrefix + "_code_agent_verif"));
        columns.add(Column.aliased("cd_agent", table, columnPrefix + "_cd_agent"));
        columns.add(Column.aliased("user_creation", table, columnPrefix + "_user_creation"));
        columns.add(Column.aliased("time_creation", table, columnPrefix + "_time_creation"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        return columns;
    }
}
