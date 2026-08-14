package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestAddressDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestAddressDTO.class);
        AgentTestAddressDTO agentTestAddressDTO1 = new AgentTestAddressDTO();
        agentTestAddressDTO1.setId(1L);
        AgentTestAddressDTO agentTestAddressDTO2 = new AgentTestAddressDTO();
        assertThat(agentTestAddressDTO1).isNotEqualTo(agentTestAddressDTO2);
        agentTestAddressDTO2.setId(agentTestAddressDTO1.getId());
        assertThat(agentTestAddressDTO1).isEqualTo(agentTestAddressDTO2);
        AgentTestAddressDTO agentTestAddressDTO3 = new AgentTestAddressDTO();
        agentTestAddressDTO3.setId(3L);
        assertThat(agentTestAddressDTO1).isNotEqualTo(agentTestAddressDTO3);
        AgentTestAddressDTO agentTestAddressDTO4 = new AgentTestAddressDTO();
        agentTestAddressDTO4.setId(null);
        assertThat(agentTestAddressDTO1).isNotEqualTo(agentTestAddressDTO4);
    }
}
