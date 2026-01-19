package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class ProcedureSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("rang", table, columnPrefix + "_rang"));
        columns.add(Column.aliased("nature", table, columnPrefix + "_nature"));
        columns.add(Column.aliased("date_init", table, columnPrefix + "_date_init"));
        columns.add(Column.aliased("date_susp", table, columnPrefix + "_date_susp"));
        columns.add(Column.aliased("date_cloture", table, columnPrefix + "_date_cloture"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        columns.add(Column.aliased("dossier_id", table, columnPrefix + "_dossier_id"));
        return columns;
    }
}
