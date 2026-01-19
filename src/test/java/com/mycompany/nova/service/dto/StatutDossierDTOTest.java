package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class StatutDossierDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(StatutDossierDTO.class);
        StatutDossierDTO statutDossierDTO1 = new StatutDossierDTO();
        statutDossierDTO1.setId(1L);
        StatutDossierDTO statutDossierDTO2 = new StatutDossierDTO();
        assertThat(statutDossierDTO1).isNotEqualTo(statutDossierDTO2);
        statutDossierDTO2.setId(statutDossierDTO1.getId());
        assertThat(statutDossierDTO1).isEqualTo(statutDossierDTO2);
        statutDossierDTO2.setId(2L);
        assertThat(statutDossierDTO1).isNotEqualTo(statutDossierDTO2);
        statutDossierDTO1.setId(null);
        assertThat(statutDossierDTO1).isNotEqualTo(statutDossierDTO2);
    }
}
