package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class EtatDetteCreanceSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("type_creance", table, columnPrefix + "_type_creance"));
        columns.add(Column.aliased("montant_recouvre_initial", table, columnPrefix + "_montant_recouvre_initial"));
        columns.add(Column.aliased("user_creation", table, columnPrefix + "_user_creation"));
        columns.add(Column.aliased("time_creation", table, columnPrefix + "_time_creation"));

        columns.add(Column.aliased("echeancier_id", table, columnPrefix + "_echeancier_id"));
        return columns;
    }
}
