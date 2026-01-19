package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class EcheancierSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("montant_rav", table, columnPrefix + "_montant_rav"));
        columns.add(Column.aliased("montant_penalite", table, columnPrefix + "_montant_penalite"));
        columns.add(Column.aliased("montant_rfg", table, columnPrefix + "_montant_rfg"));
        columns.add(Column.aliased("code_motif", table, columnPrefix + "_code_motif"));
        columns.add(Column.aliased("type_remboursement", table, columnPrefix + "_type_remboursement"));
        columns.add(Column.aliased("code_motif_hors_decret", table, columnPrefix + "_code_motif_hors_decret"));
        columns.add(Column.aliased("premier_versement", table, columnPrefix + "_premier_versement"));
        columns.add(Column.aliased("dette_sup_bmaf", table, columnPrefix + "_dette_sup_bmaf"));
        columns.add(Column.aliased("time_creation_echeancier", table, columnPrefix + "_time_creation_echeancier"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        columns.add(Column.aliased("penalite_id", table, columnPrefix + "_penalite_id"));
        columns.add(Column.aliased("etude_id", table, columnPrefix + "_etude_id"));
        columns.add(Column.aliased("procedure_id", table, columnPrefix + "_procedure_id"));
        return columns;
    }
}
