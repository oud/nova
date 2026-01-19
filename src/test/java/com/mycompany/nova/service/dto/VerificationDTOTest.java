package com.mycompany.nova.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class VerificationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(VerificationDTO.class);
        VerificationDTO verificationDTO1 = new VerificationDTO();
        verificationDTO1.setId(1L);
        VerificationDTO verificationDTO2 = new VerificationDTO();
        assertThat(verificationDTO1).isNotEqualTo(verificationDTO2);
        verificationDTO2.setId(verificationDTO1.getId());
        assertThat(verificationDTO1).isEqualTo(verificationDTO2);
        verificationDTO2.setId(2L);
        assertThat(verificationDTO1).isNotEqualTo(verificationDTO2);
        verificationDTO1.setId(null);
        assertThat(verificationDTO1).isNotEqualTo(verificationDTO2);
    }
}
