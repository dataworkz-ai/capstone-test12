package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestUsersDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestUsersDTO.class);
        AgentTestUsersDTO agentTestUsersDTO1 = new AgentTestUsersDTO();
        agentTestUsersDTO1.setId(1L);
        AgentTestUsersDTO agentTestUsersDTO2 = new AgentTestUsersDTO();
        assertThat(agentTestUsersDTO1).isNotEqualTo(agentTestUsersDTO2);
        agentTestUsersDTO2.setId(agentTestUsersDTO1.getId());
        assertThat(agentTestUsersDTO1).isEqualTo(agentTestUsersDTO2);
        AgentTestUsersDTO agentTestUsersDTO3 = new AgentTestUsersDTO();
        agentTestUsersDTO3.setId(3L);
        assertThat(agentTestUsersDTO1).isNotEqualTo(agentTestUsersDTO3);
        AgentTestUsersDTO agentTestUsersDTO4 = new AgentTestUsersDTO();
        agentTestUsersDTO4.setId(null);
        assertThat(agentTestUsersDTO1).isNotEqualTo(agentTestUsersDTO4);
    }
}
