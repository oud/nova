package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class InfosBancairesHistoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(InfosBancairesHistoDTO.class);
        InfosBancairesHistoDTO infosBancairesHistoDTO1 = new InfosBancairesHistoDTO();
        infosBancairesHistoDTO1.setId(1L);
        InfosBancairesHistoDTO infosBancairesHistoDTO2 = new InfosBancairesHistoDTO();
        assertThat(infosBancairesHistoDTO1).isNotEqualTo(infosBancairesHistoDTO2);
        infosBancairesHistoDTO2.setId(infosBancairesHistoDTO1.getId());
        assertThat(infosBancairesHistoDTO1).isEqualTo(infosBancairesHistoDTO2);
        infosBancairesHistoDTO2.setId(2L);
        assertThat(infosBancairesHistoDTO1).isNotEqualTo(infosBancairesHistoDTO2);
        infosBancairesHistoDTO1.setId(null);
        assertThat(infosBancairesHistoDTO1).isNotEqualTo(infosBancairesHistoDTO2);
    }
}
