package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EtudeSolvabiliteDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EtudeSolvabiliteDTO.class);
        EtudeSolvabiliteDTO etudeSolvabiliteDTO1 = new EtudeSolvabiliteDTO();
        etudeSolvabiliteDTO1.setId(1L);
        EtudeSolvabiliteDTO etudeSolvabiliteDTO2 = new EtudeSolvabiliteDTO();
        assertThat(etudeSolvabiliteDTO1).isNotEqualTo(etudeSolvabiliteDTO2);
        etudeSolvabiliteDTO2.setId(etudeSolvabiliteDTO1.getId());
        assertThat(etudeSolvabiliteDTO1).isEqualTo(etudeSolvabiliteDTO2);
        etudeSolvabiliteDTO2.setId(2L);
        assertThat(etudeSolvabiliteDTO1).isNotEqualTo(etudeSolvabiliteDTO2);
        etudeSolvabiliteDTO1.setId(null);
        assertThat(etudeSolvabiliteDTO1).isNotEqualTo(etudeSolvabiliteDTO2);
    }
}
