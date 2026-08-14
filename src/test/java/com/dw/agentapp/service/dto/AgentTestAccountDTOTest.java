package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestAccountDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestAccountDTO.class);
        AgentTestAccountDTO agentTestAccountDTO1 = new AgentTestAccountDTO();
        agentTestAccountDTO1.setId(1L);
        AgentTestAccountDTO agentTestAccountDTO2 = new AgentTestAccountDTO();
        assertThat(agentTestAccountDTO1).isNotEqualTo(agentTestAccountDTO2);
        agentTestAccountDTO2.setId(agentTestAccountDTO1.getId());
        assertThat(agentTestAccountDTO1).isEqualTo(agentTestAccountDTO2);
        AgentTestAccountDTO agentTestAccountDTO3 = new AgentTestAccountDTO();
        agentTestAccountDTO3.setId(3L);
        assertThat(agentTestAccountDTO1).isNotEqualTo(agentTestAccountDTO3);
        AgentTestAccountDTO agentTestAccountDTO4 = new AgentTestAccountDTO();
        agentTestAccountDTO4.setId(null);
        assertThat(agentTestAccountDTO1).isNotEqualTo(agentTestAccountDTO4);
    }
}
