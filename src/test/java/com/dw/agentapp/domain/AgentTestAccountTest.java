package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestAccountTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestAccount.class);
        AgentTestAccount agentTestAccount1 = new AgentTestAccount();
        agentTestAccount1.setId(1L);
        AgentTestAccount agentTestAccount2 = new AgentTestAccount();
        agentTestAccount2.setId(agentTestAccount1.getId());
        assertThat(agentTestAccount1).isEqualTo(agentTestAccount2);
        agentTestAccount2.setId(2L);
        assertThat(agentTestAccount1).isNotEqualTo(agentTestAccount2);
        agentTestAccount1.setId(null);
        assertThat(agentTestAccount1).isNotEqualTo(agentTestAccount2);
    }
}
