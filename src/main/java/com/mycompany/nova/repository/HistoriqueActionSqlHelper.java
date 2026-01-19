package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class HistoriqueActionSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("code_orga", table, columnPrefix + "_code_orga"));
        columns.add(Column.aliased("libelle", table, columnPrefix + "_libelle"));
        columns.add(Column.aliased("detail", table, columnPrefix + "_detail"));
        columns.add(Column.aliased("valeur_av", table, columnPrefix + "_valeur_av"));
        columns.add(Column.aliased("valeur_ap", table, columnPrefix + "_valeur_ap"));
        columns.add(Column.aliased("date", table, columnPrefix + "_date"));
        columns.add(Column.aliased("origine", table, columnPrefix + "_origine"));
        columns.add(Column.aliased("cd_agent", table, columnPrefix + "_cd_agent"));
        columns.add(Column.aliased("user_creation", table, columnPrefix + "_user_creation"));
        columns.add(Column.aliased("time_creation", table, columnPrefix + "_time_creation"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        columns.add(Column.aliased("dossier_id", table, columnPrefix + "_dossier_id"));
        columns.add(Column.aliased("demarche_id", table, columnPrefix + "_demarche_id"));
        return columns;
    }
}
