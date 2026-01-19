package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class StatutProcedureDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(StatutProcedureDTO.class);
        StatutProcedureDTO statutProcedureDTO1 = new StatutProcedureDTO();
        statutProcedureDTO1.setId(1L);
        StatutProcedureDTO statutProcedureDTO2 = new StatutProcedureDTO();
        assertThat(statutProcedureDTO1).isNotEqualTo(statutProcedureDTO2);
        statutProcedureDTO2.setId(statutProcedureDTO1.getId());
        assertThat(statutProcedureDTO1).isEqualTo(statutProcedureDTO2);
        statutProcedureDTO2.setId(2L);
        assertThat(statutProcedureDTO1).isNotEqualTo(statutProcedureDTO2);
        statutProcedureDTO1.setId(null);
        assertThat(statutProcedureDTO1).isNotEqualTo(statutProcedureDTO2);
    }
}
