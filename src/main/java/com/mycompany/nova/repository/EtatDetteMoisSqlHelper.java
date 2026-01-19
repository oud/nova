package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class EtatDetteMoisSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("mois", table, columnPrefix + "_mois"));
        columns.add(Column.aliased("montant_pa_du", table, columnPrefix + "_montant_pa_du"));
        columns.add(Column.aliased("montant_pa_verse", table, columnPrefix + "_montant_pa_verse"));
        columns.add(Column.aliased("montant_asfr", table, columnPrefix + "_montant_asfr"));
        columns.add(Column.aliased("asfr_saisie", table, columnPrefix + "_asfr_saisie"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        columns.add(Column.aliased("echeancier_id", table, columnPrefix + "_echeancier_id"));
        columns.add(Column.aliased("dossier_id", table, columnPrefix + "_dossier_id"));
        return columns;
    }
}
