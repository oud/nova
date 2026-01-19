package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TitreExecutoireDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TitreExecutoireDTO.class);
        TitreExecutoireDTO titreExecutoireDTO1 = new TitreExecutoireDTO();
        titreExecutoireDTO1.setId(1L);
        TitreExecutoireDTO titreExecutoireDTO2 = new TitreExecutoireDTO();
        assertThat(titreExecutoireDTO1).isNotEqualTo(titreExecutoireDTO2);
        titreExecutoireDTO2.setId(titreExecutoireDTO1.getId());
        assertThat(titreExecutoireDTO1).isEqualTo(titreExecutoireDTO2);
        titreExecutoireDTO2.setId(2L);
        assertThat(titreExecutoireDTO1).isNotEqualTo(titreExecutoireDTO2);
        titreExecutoireDTO1.setId(null);
        assertThat(titreExecutoireDTO1).isNotEqualTo(titreExecutoireDTO2);
    }
}
