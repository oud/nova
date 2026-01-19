package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PenaliteDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PenaliteDTO.class);
        PenaliteDTO penaliteDTO1 = new PenaliteDTO();
        penaliteDTO1.setId(1L);
        PenaliteDTO penaliteDTO2 = new PenaliteDTO();
        assertThat(penaliteDTO1).isNotEqualTo(penaliteDTO2);
        penaliteDTO2.setId(penaliteDTO1.getId());
        assertThat(penaliteDTO1).isEqualTo(penaliteDTO2);
        penaliteDTO2.setId(2L);
        assertThat(penaliteDTO1).isNotEqualTo(penaliteDTO2);
        penaliteDTO1.setId(null);
        assertThat(penaliteDTO1).isNotEqualTo(penaliteDTO2);
    }
}
