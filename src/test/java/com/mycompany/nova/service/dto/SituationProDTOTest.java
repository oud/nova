package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SituationProDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SituationProDTO.class);
        SituationProDTO situationProDTO1 = new SituationProDTO();
        situationProDTO1.setId(1L);
        SituationProDTO situationProDTO2 = new SituationProDTO();
        assertThat(situationProDTO1).isNotEqualTo(situationProDTO2);
        situationProDTO2.setId(situationProDTO1.getId());
        assertThat(situationProDTO1).isEqualTo(situationProDTO2);
        situationProDTO2.setId(2L);
        assertThat(situationProDTO1).isNotEqualTo(situationProDTO2);
        situationProDTO1.setId(null);
        assertThat(situationProDTO1).isNotEqualTo(situationProDTO2);
    }
}
