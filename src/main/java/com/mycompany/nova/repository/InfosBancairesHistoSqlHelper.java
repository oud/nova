package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class InfosBancairesHistoSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("titulaire_compte_debite", table, columnPrefix + "_titulaire_compte_debite"));
        columns.add(Column.aliased("bic", table, columnPrefix + "_bic"));
        columns.add(Column.aliased("iban", table, columnPrefix + "_iban"));
        columns.add(Column.aliased("rum_sepa", table, columnPrefix + "_rum_sepa"));
        columns.add(Column.aliased("dt_signature_sepa", table, columnPrefix + "_dt_signature_sepa"));
        columns.add(Column.aliased("user_creation", table, columnPrefix + "_user_creation"));
        columns.add(Column.aliased("time_creation", table, columnPrefix + "_time_creation"));

        columns.add(Column.aliased("dossier_id", table, columnPrefix + "_dossier_id"));
        columns.add(Column.aliased("personne_id", table, columnPrefix + "_personne_id"));
        return columns;
    }
}
