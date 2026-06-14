package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestUserReferralTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestUserReferral.class);
        AgentTestUserReferral agentTestUserReferral1 = new AgentTestUserReferral();
        agentTestUserReferral1.setReferrerId(1L);
        AgentTestUserReferral agentTestUserReferral2 = new AgentTestUserReferral();
        agentTestUserReferral2.setReferrerId(agentTestUserReferral1.getReferrerId());
        assertThat(agentTestUserReferral1).isEqualTo(agentTestUserReferral2);
        agentTestUserReferral2.setReferrerId(2L);
        assertThat(agentTestUserReferral1).isNotEqualTo(agentTestUserReferral2);
        agentTestUserReferral1.setReferrerId(null);
        assertThat(agentTestUserReferral1).isNotEqualTo(agentTestUserReferral2);
    }
}
