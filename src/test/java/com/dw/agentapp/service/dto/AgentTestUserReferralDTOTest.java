package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestUserReferralDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestUserReferralDTO.class);
        AgentTestUserReferralDTO agentTestUserReferralDTO1 = new AgentTestUserReferralDTO();
        agentTestUserReferralDTO1.setReferrerId(1L);
        AgentTestUserReferralDTO agentTestUserReferralDTO2 = new AgentTestUserReferralDTO();
        assertThat(agentTestUserReferralDTO1).isNotEqualTo(agentTestUserReferralDTO2);
        agentTestUserReferralDTO2.setReferrerId(agentTestUserReferralDTO1.getReferrerId());
        assertThat(agentTestUserReferralDTO1).isEqualTo(agentTestUserReferralDTO2);
        AgentTestUserReferralDTO agentTestUserReferralDTO3 = new AgentTestUserReferralDTO();
        agentTestUserReferralDTO3.setReferrerId(3L);
        assertThat(agentTestUserReferralDTO1).isNotEqualTo(agentTestUserReferralDTO3);
        AgentTestUserReferralDTO agentTestUserReferralDTO4 = new AgentTestUserReferralDTO();
        agentTestUserReferralDTO4.setReferrerId(null);
        assertThat(agentTestUserReferralDTO1).isNotEqualTo(agentTestUserReferralDTO4);
    }
}
