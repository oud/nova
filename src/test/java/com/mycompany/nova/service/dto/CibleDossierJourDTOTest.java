package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CibleDossierJourDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CibleDossierJourDTO.class);
        CibleDossierJourDTO cibleDossierJourDTO1 = new CibleDossierJourDTO();
        cibleDossierJourDTO1.setId(1L);
        CibleDossierJourDTO cibleDossierJourDTO2 = new CibleDossierJourDTO();
        assertThat(cibleDossierJourDTO1).isNotEqualTo(cibleDossierJourDTO2);
        cibleDossierJourDTO2.setId(cibleDossierJourDTO1.getId());
        assertThat(cibleDossierJourDTO1).isEqualTo(cibleDossierJourDTO2);
        cibleDossierJourDTO2.setId(2L);
        assertThat(cibleDossierJourDTO1).isNotEqualTo(cibleDossierJourDTO2);
        cibleDossierJourDTO1.setId(null);
        assertThat(cibleDossierJourDTO1).isNotEqualTo(cibleDossierJourDTO2);
    }
}
