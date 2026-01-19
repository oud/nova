package com.mycompany.nova.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Table;

public class DossierSqlHelper {

    public static List<Expression> getColumns(Table table, String columnPrefix) {
        List<Expression> columns = new ArrayList<>();
        columns.add(Column.aliased("id", table, columnPrefix + "_id"));
        columns.add(Column.aliased("num_dossier_nor", table, columnPrefix + "_num_dossier_nor"));
        columns.add(Column.aliased("numero_dossier_gaia", table, columnPrefix + "_numero_dossier_gaia"));
        columns.add(Column.aliased("identifiant_gaia", table, columnPrefix + "_identifiant_gaia"));
        columns.add(Column.aliased("date_reception_nor", table, columnPrefix + "_date_reception_nor"));
        columns.add(Column.aliased("date_creation", table, columnPrefix + "_date_creation"));
        columns.add(Column.aliased("date_traitement", table, columnPrefix + "_date_traitement"));
        columns.add(Column.aliased("validation_date_nor", table, columnPrefix + "_validation_date_nor"));
        columns.add(Column.aliased("code_orga", table, columnPrefix + "_code_orga"));
        columns.add(Column.aliased("dos_verrou", table, columnPrefix + "_dos_verrou"));
        columns.add(Column.aliased("date_verrou", table, columnPrefix + "_date_verrou"));
        columns.add(Column.aliased("dos_en_attente", table, columnPrefix + "_dos_en_attente"));
        columns.add(Column.aliased("attente_pa", table, columnPrefix + "_attente_pa"));
        columns.add(Column.aliased("te_retroactif", table, columnPrefix + "_te_retroactif"));
        columns.add(Column.aliased("cd_agent", table, columnPrefix + "_cd_agent"));
        columns.add(Column.aliased("user_creation", table, columnPrefix + "_user_creation"));
        columns.add(Column.aliased("time_creation", table, columnPrefix + "_time_creation"));
        columns.add(Column.aliased("user_maj", table, columnPrefix + "_user_maj"));
        columns.add(Column.aliased("time_maj", table, columnPrefix + "_time_maj"));
        columns.add(Column.aliased("num_maj", table, columnPrefix + "_num_maj"));

        columns.add(Column.aliased("verification_id", table, columnPrefix + "_verification_id"));
        columns.add(Column.aliased("debiteur_id", table, columnPrefix + "_debiteur_id"));
        columns.add(Column.aliased("creancier_id", table, columnPrefix + "_creancier_id"));
        return columns;
    }
}
