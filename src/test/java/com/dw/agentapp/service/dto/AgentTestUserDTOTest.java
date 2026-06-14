package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestUserDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestUserDTO.class);
        AgentTestUserDTO agentTestUserDTO1 = new AgentTestUserDTO();
        agentTestUserDTO1.setId(1L);
        AgentTestUserDTO agentTestUserDTO2 = new AgentTestUserDTO();
        assertThat(agentTestUserDTO1).isNotEqualTo(agentTestUserDTO2);
        agentTestUserDTO2.setId(agentTestUserDTO1.getId());
        assertThat(agentTestUserDTO1).isEqualTo(agentTestUserDTO2);
        AgentTestUserDTO agentTestUserDTO3 = new AgentTestUserDTO();
        agentTestUserDTO3.setId(3L);
        assertThat(agentTestUserDTO1).isNotEqualTo(agentTestUserDTO3);
        AgentTestUserDTO agentTestUserDTO4 = new AgentTestUserDTO();
        agentTestUserDTO4.setId(null);
        assertThat(agentTestUserDTO1).isNotEqualTo(agentTestUserDTO4);
    }
}
