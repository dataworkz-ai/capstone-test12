package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestBookingDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestBookingDTO.class);
        AgentTestBookingDTO agentTestBookingDTO1 = new AgentTestBookingDTO();
        agentTestBookingDTO1.setBookingId(1L);
        AgentTestBookingDTO agentTestBookingDTO2 = new AgentTestBookingDTO();
        assertThat(agentTestBookingDTO1).isNotEqualTo(agentTestBookingDTO2);
        agentTestBookingDTO2.setBookingId(agentTestBookingDTO1.getBookingId());
        assertThat(agentTestBookingDTO1).isEqualTo(agentTestBookingDTO2);
        AgentTestBookingDTO agentTestBookingDTO3 = new AgentTestBookingDTO();
        agentTestBookingDTO3.setBookingId(3L);
        assertThat(agentTestBookingDTO1).isNotEqualTo(agentTestBookingDTO3);
        AgentTestBookingDTO agentTestBookingDTO4 = new AgentTestBookingDTO();
        agentTestBookingDTO4.setBookingId(null);
        assertThat(agentTestBookingDTO1).isNotEqualTo(agentTestBookingDTO4);
    }
}
