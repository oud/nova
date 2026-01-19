package com.mycompany.nova.domain;

import static com.mycompany.nova.domain.ProcedureTestSamples.*;
import static com.mycompany.nova.domain.StatutProcedureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.nova.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class StatutProcedureTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(StatutProcedure.class);
        StatutProcedure statutProcedure1 = getStatutProcedureSample1();
        StatutProcedure statutProcedure2 = new StatutProcedure();
        assertThat(statutProcedure1).isNotEqualTo(statutProcedure2);

        statutProcedure2.setId(statutProcedure1.getId());
        assertThat(statutProcedure1).isEqualTo(statutProcedure2);

        statutProcedure2 = getStatutProcedureSample2();
        assertThat(statutProcedure1).isNotEqualTo(statutProcedure2);
    }

    @Test
    void procedureTest() {
        StatutProcedure statutProcedure = getStatutProcedureRandomSampleGenerator();
        Procedure procedureBack = getProcedureRandomSampleGenerator();

        statutProcedure.setProcedure(procedureBack);
        assertThat(statutProcedure.getProcedure()).isEqualTo(procedureBack);

        statutProcedure.procedure(null);
        assertThat(statutProcedure.getProcedure()).isNull();
    }
}
