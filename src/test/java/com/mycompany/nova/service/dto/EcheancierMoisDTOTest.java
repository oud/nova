package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EcheancierMoisDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EcheancierMoisDTO.class);
        EcheancierMoisDTO echeancierMoisDTO1 = new EcheancierMoisDTO();
        echeancierMoisDTO1.setId(1L);
        EcheancierMoisDTO echeancierMoisDTO2 = new EcheancierMoisDTO();
        assertThat(echeancierMoisDTO1).isNotEqualTo(echeancierMoisDTO2);
        echeancierMoisDTO2.setId(echeancierMoisDTO1.getId());
        assertThat(echeancierMoisDTO1).isEqualTo(echeancierMoisDTO2);
        echeancierMoisDTO2.setId(2L);
        assertThat(echeancierMoisDTO1).isNotEqualTo(echeancierMoisDTO2);
        echeancierMoisDTO1.setId(null);
        assertThat(echeancierMoisDTO1).isNotEqualTo(echeancierMoisDTO2);
    }
}
