package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EtatDetteMoisDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EtatDetteMoisDTO.class);
        EtatDetteMoisDTO etatDetteMoisDTO1 = new EtatDetteMoisDTO();
        etatDetteMoisDTO1.setId(1L);
        EtatDetteMoisDTO etatDetteMoisDTO2 = new EtatDetteMoisDTO();
        assertThat(etatDetteMoisDTO1).isNotEqualTo(etatDetteMoisDTO2);
        etatDetteMoisDTO2.setId(etatDetteMoisDTO1.getId());
        assertThat(etatDetteMoisDTO1).isEqualTo(etatDetteMoisDTO2);
        etatDetteMoisDTO2.setId(2L);
        assertThat(etatDetteMoisDTO1).isNotEqualTo(etatDetteMoisDTO2);
        etatDetteMoisDTO1.setId(null);
        assertThat(etatDetteMoisDTO1).isNotEqualTo(etatDetteMoisDTO2);
    }
}
