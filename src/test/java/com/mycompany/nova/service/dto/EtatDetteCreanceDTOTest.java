package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EtatDetteCreanceDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EtatDetteCreanceDTO.class);
        EtatDetteCreanceDTO etatDetteCreanceDTO1 = new EtatDetteCreanceDTO();
        etatDetteCreanceDTO1.setId(1L);
        EtatDetteCreanceDTO etatDetteCreanceDTO2 = new EtatDetteCreanceDTO();
        assertThat(etatDetteCreanceDTO1).isNotEqualTo(etatDetteCreanceDTO2);
        etatDetteCreanceDTO2.setId(etatDetteCreanceDTO1.getId());
        assertThat(etatDetteCreanceDTO1).isEqualTo(etatDetteCreanceDTO2);
        etatDetteCreanceDTO2.setId(2L);
        assertThat(etatDetteCreanceDTO1).isNotEqualTo(etatDetteCreanceDTO2);
        etatDetteCreanceDTO1.setId(null);
        assertThat(etatDetteCreanceDTO1).isNotEqualTo(etatDetteCreanceDTO2);
    }
}
