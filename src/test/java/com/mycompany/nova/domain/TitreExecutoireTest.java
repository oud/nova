package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.DossierTestSamples.*;
import static com.mycompany.nova.domain.TitreExecutoireTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TitreExecutoireTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TitreExecutoire.class);
        TitreExecutoire titreExecutoire1 = getTitreExecutoireSample1();
        TitreExecutoire titreExecutoire2 = new TitreExecutoire();
        assertThat(titreExecutoire1).isNotEqualTo(titreExecutoire2);

        titreExecutoire2.setId(titreExecutoire1.getId());
        assertThat(titreExecutoire1).isEqualTo(titreExecutoire2);

        titreExecutoire2 = getTitreExecutoireSample2();
        assertThat(titreExecutoire1).isNotEqualTo(titreExecutoire2);
    }

    @Test
    void dossierTest() {
        TitreExecutoire titreExecutoire = getTitreExecutoireRandomSampleGenerator();
        Dossier dossierBack = getDossierRandomSampleGenerator();

        titreExecutoire.setDossier(dossierBack);
        assertThat(titreExecutoire.getDossier()).isEqualTo(dossierBack);

        titreExecutoire.dossier(null);
        assertThat(titreExecutoire.getDossier()).isNull();
    }
}
