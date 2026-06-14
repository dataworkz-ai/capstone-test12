package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestUserTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestUser.class);
        AgentTestUser agentTestUser1 = new AgentTestUser();
        agentTestUser1.setId(1L);
        AgentTestUser agentTestUser2 = new AgentTestUser();
        agentTestUser2.setId(agentTestUser1.getId());
        assertThat(agentTestUser1).isEqualTo(agentTestUser2);
        agentTestUser2.setId(2L);
        assertThat(agentTestUser1).isNotEqualTo(agentTestUser2);
        agentTestUser1.setId(null);
        assertThat(agentTestUser1).isNotEqualTo(agentTestUser2);
    }
}
