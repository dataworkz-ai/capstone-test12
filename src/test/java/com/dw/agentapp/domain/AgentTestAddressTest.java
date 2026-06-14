package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestAddressTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestAddress.class);
        AgentTestAddress agentTestAddress1 = new AgentTestAddress();
        agentTestAddress1.setId(1L);
        AgentTestAddress agentTestAddress2 = new AgentTestAddress();
        agentTestAddress2.setId(agentTestAddress1.getId());
        assertThat(agentTestAddress1).isEqualTo(agentTestAddress2);
        agentTestAddress2.setId(2L);
        assertThat(agentTestAddress1).isNotEqualTo(agentTestAddress2);
        agentTestAddress1.setId(null);
        assertThat(agentTestAddress1).isNotEqualTo(agentTestAddress2);
    }
}
