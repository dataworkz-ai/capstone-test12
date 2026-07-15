package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PoaSpeclInstrTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PoaSpeclInstr.class);
        PoaSpeclInstr poaSpeclInstr1 = new PoaSpeclInstr();
        poaSpeclInstr1.setId(new PoaSpeclInstrId(1L, 1L, 1L, "id1", 1L));
        PoaSpeclInstr poaSpeclInstr2 = new PoaSpeclInstr();
        poaSpeclInstr2.setId(poaSpeclInstr1.getId());
        assertThat(poaSpeclInstr1).isEqualTo(poaSpeclInstr2);
        poaSpeclInstr2.setId(new PoaSpeclInstrId(2L, 2L, 2L, "id2", 2L));
        assertThat(poaSpeclInstr1).isNotEqualTo(poaSpeclInstr2);
        poaSpeclInstr1.setId(null);
        assertThat(poaSpeclInstr1).isNotEqualTo(poaSpeclInstr2);
    }
}
