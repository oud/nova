package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EcheancierMoisStatutHistoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EcheancierMoisStatutHistoDTO.class);
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO1 = new EcheancierMoisStatutHistoDTO();
        echeancierMoisStatutHistoDTO1.setId(1L);
        EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO2 = new EcheancierMoisStatutHistoDTO();
        assertThat(echeancierMoisStatutHistoDTO1).isNotEqualTo(echeancierMoisStatutHistoDTO2);
        echeancierMoisStatutHistoDTO2.setId(echeancierMoisStatutHistoDTO1.getId());
        assertThat(echeancierMoisStatutHistoDTO1).isEqualTo(echeancierMoisStatutHistoDTO2);
        echeancierMoisStatutHistoDTO2.setId(2L);
        assertThat(echeancierMoisStatutHistoDTO1).isNotEqualTo(echeancierMoisStatutHistoDTO2);
        echeancierMoisStatutHistoDTO1.setId(null);
        assertThat(echeancierMoisStatutHistoDTO1).isNotEqualTo(echeancierMoisStatutHistoDTO2);
    }
}
