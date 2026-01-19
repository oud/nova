package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MoisSolvabiliteDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MoisSolvabiliteDTO.class);
        MoisSolvabiliteDTO moisSolvabiliteDTO1 = new MoisSolvabiliteDTO();
        moisSolvabiliteDTO1.setId(1L);
        MoisSolvabiliteDTO moisSolvabiliteDTO2 = new MoisSolvabiliteDTO();
        assertThat(moisSolvabiliteDTO1).isNotEqualTo(moisSolvabiliteDTO2);
        moisSolvabiliteDTO2.setId(moisSolvabiliteDTO1.getId());
        assertThat(moisSolvabiliteDTO1).isEqualTo(moisSolvabiliteDTO2);
        moisSolvabiliteDTO2.setId(2L);
        assertThat(moisSolvabiliteDTO1).isNotEqualTo(moisSolvabiliteDTO2);
        moisSolvabiliteDTO1.setId(null);
        assertThat(moisSolvabiliteDTO1).isNotEqualTo(moisSolvabiliteDTO2);
    }
}
