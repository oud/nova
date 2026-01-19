package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class PenaliteSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("mt_implante", table, columnPrefix + "_mt_implante"));
        columns.add(Column.aliased("mt_remise", table, columnPrefix + "_mt_remise"));
        columns.add(Column.aliased("solde", table, columnPrefix + "_solde"));
        columns.add(Column.aliased("dt_penalite", table, columnPrefix + "_dt_penalite"));
        columns.add(Column.aliased("dt_limite", table, columnPrefix + "_dt_limite"));
        columns.add(Column.aliased("dt_recours", table, columnPrefix + "_dt_recours"));
        columns.add(Column.aliased("motif_remise", table, columnPrefix + "_motif_remise"));
        columns.add(Column.aliased("commentaire_remise", table, columnPrefix + "_commentaire_remise"));
        columns.add(Column.aliased("dt_decision_remise", table, columnPrefix + "_dt_decision_remise"));
        columns.add(Column.aliased("accord_remise", table, columnPrefix + "_accord_remise"));
        columns.add(Column.aliased("dt_annulation", table, columnPrefix + "_dt_annulation"));
        columns.add(Column.aliased("motif_annulation", table, columnPrefix + "_motif_annulation"));
        columns.add(Column.aliased("commentaire_annulation", table, columnPrefix + "_commentaire_annulation"));
        columns.add(Column.aliased("dt_annulation_remise", table, columnPrefix + "_dt_annulation_remise"));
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
