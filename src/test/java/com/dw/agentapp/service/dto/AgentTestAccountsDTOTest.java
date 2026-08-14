package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestAccountsDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestAccountsDTO.class);
        AgentTestAccountsDTO agentTestAccountsDTO1 = new AgentTestAccountsDTO();
        agentTestAccountsDTO1.setId(1L);
        AgentTestAccountsDTO agentTestAccountsDTO2 = new AgentTestAccountsDTO();
        assertThat(agentTestAccountsDTO1).isNotEqualTo(agentTestAccountsDTO2);
        agentTestAccountsDTO2.setId(agentTestAccountsDTO1.getId());
        assertThat(agentTestAccountsDTO1).isEqualTo(agentTestAccountsDTO2);
        AgentTestAccountsDTO agentTestAccountsDTO3 = new AgentTestAccountsDTO();
        agentTestAccountsDTO3.setId(3L);
        assertThat(agentTestAccountsDTO1).isNotEqualTo(agentTestAccountsDTO3);
        AgentTestAccountsDTO agentTestAccountsDTO4 = new AgentTestAccountsDTO();
        agentTestAccountsDTO4.setId(null);
        assertThat(agentTestAccountsDTO1).isNotEqualTo(agentTestAccountsDTO4);
    }
}
