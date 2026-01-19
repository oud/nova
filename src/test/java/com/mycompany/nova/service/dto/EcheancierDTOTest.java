package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EcheancierDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EcheancierDTO.class);
        EcheancierDTO echeancierDTO1 = new EcheancierDTO();
        echeancierDTO1.setId(1L);
        EcheancierDTO echeancierDTO2 = new EcheancierDTO();
        assertThat(echeancierDTO1).isNotEqualTo(echeancierDTO2);
        echeancierDTO2.setId(echeancierDTO1.getId());
        assertThat(echeancierDTO1).isEqualTo(echeancierDTO2);
        echeancierDTO2.setId(2L);
        assertThat(echeancierDTO1).isNotEqualTo(echeancierDTO2);
        echeancierDTO1.setId(null);
        assertThat(echeancierDTO1).isNotEqualTo(echeancierDTO2);
    }
}
