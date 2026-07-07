package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PoaSpeclInstrDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PoaSpeclInstrDTO.class);
        PoaSpeclInstrDTO poaSpeclInstrDTO1 = new PoaSpeclInstrDTO();
        poaSpeclInstrDTO1.setAcctId(1L);
        poaSpeclInstrDTO1.setOwnConId(1L);
        poaSpeclInstrDTO1.setPoaConId(1L);
        poaSpeclInstrDTO1.setRoleCd("id1");
        poaSpeclInstrDTO1.setSpeclInstrSerNo(1L);
        PoaSpeclInstrDTO poaSpeclInstrDTO2 = new PoaSpeclInstrDTO();
        assertThat(poaSpeclInstrDTO1).isNotEqualTo(poaSpeclInstrDTO2);
        poaSpeclInstrDTO2.setAcctId(poaSpeclInstrDTO1.getAcctId());
        poaSpeclInstrDTO2.setOwnConId(poaSpeclInstrDTO1.getOwnConId());
        poaSpeclInstrDTO2.setPoaConId(poaSpeclInstrDTO1.getPoaConId());
        poaSpeclInstrDTO2.setRoleCd(poaSpeclInstrDTO1.getRoleCd());
        poaSpeclInstrDTO2.setSpeclInstrSerNo(poaSpeclInstrDTO1.getSpeclInstrSerNo());
        assertThat(poaSpeclInstrDTO1).isEqualTo(poaSpeclInstrDTO2);
        PoaSpeclInstrDTO poaSpeclInstrDTO3 = new PoaSpeclInstrDTO();
        poaSpeclInstrDTO3.setAcctId(3L);
        poaSpeclInstrDTO3.setOwnConId(3L);
        poaSpeclInstrDTO3.setPoaConId(3L);
        poaSpeclInstrDTO3.setRoleCd("id3");
        poaSpeclInstrDTO3.setSpeclInstrSerNo(3L);
        assertThat(poaSpeclInstrDTO1).isNotEqualTo(poaSpeclInstrDTO3);
        PoaSpeclInstrDTO poaSpeclInstrDTO4 = new PoaSpeclInstrDTO();
        poaSpeclInstrDTO4.setAcctId(null);
        poaSpeclInstrDTO4.setOwnConId(null);
        poaSpeclInstrDTO4.setPoaConId(null);
        poaSpeclInstrDTO4.setRoleCd(null);
        poaSpeclInstrDTO4.setSpeclInstrSerNo(null);
        assertThat(poaSpeclInstrDTO1).isNotEqualTo(poaSpeclInstrDTO4);
    }
}
