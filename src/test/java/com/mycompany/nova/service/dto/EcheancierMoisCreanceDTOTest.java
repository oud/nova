package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EcheancierMoisCreanceDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EcheancierMoisCreanceDTO.class);
        EcheancierMoisCreanceDTO echeancierMoisCreanceDTO1 = new EcheancierMoisCreanceDTO();
        echeancierMoisCreanceDTO1.setId(1L);
        EcheancierMoisCreanceDTO echeancierMoisCreanceDTO2 = new EcheancierMoisCreanceDTO();
        assertThat(echeancierMoisCreanceDTO1).isNotEqualTo(echeancierMoisCreanceDTO2);
        echeancierMoisCreanceDTO2.setId(echeancierMoisCreanceDTO1.getId());
        assertThat(echeancierMoisCreanceDTO1).isEqualTo(echeancierMoisCreanceDTO2);
        echeancierMoisCreanceDTO2.setId(2L);
        assertThat(echeancierMoisCreanceDTO1).isNotEqualTo(echeancierMoisCreanceDTO2);
        echeancierMoisCreanceDTO1.setId(null);
        assertThat(echeancierMoisCreanceDTO1).isNotEqualTo(echeancierMoisCreanceDTO2);
    }
}
