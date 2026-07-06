package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AgentTestBookingTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AgentTestBooking.class);
        AgentTestBooking agentTestBooking1 = new AgentTestBooking();
        agentTestBooking1.setId(1L);
        AgentTestBooking agentTestBooking2 = new AgentTestBooking();
        agentTestBooking2.setId(agentTestBooking1.getId());
        assertThat(agentTestBooking1).isEqualTo(agentTestBooking2);
        agentTestBooking2.setId(2L);
        assertThat(agentTestBooking1).isNotEqualTo(agentTestBooking2);
        agentTestBooking1.setId(null);
        assertThat(agentTestBooking1).isNotEqualTo(agentTestBooking2);
    }
}
