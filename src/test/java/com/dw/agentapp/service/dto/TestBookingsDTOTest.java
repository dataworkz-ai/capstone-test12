package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TestBookingsDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestBookingsDTO.class);
        TestBookingsDTO testBookingsDTO1 = new TestBookingsDTO();
        testBookingsDTO1.setBookingId(1L);
        TestBookingsDTO testBookingsDTO2 = new TestBookingsDTO();
        assertThat(testBookingsDTO1).isNotEqualTo(testBookingsDTO2);
        testBookingsDTO2.setBookingId(testBookingsDTO1.getBookingId());
        assertThat(testBookingsDTO1).isEqualTo(testBookingsDTO2);
        TestBookingsDTO testBookingsDTO3 = new TestBookingsDTO();
        testBookingsDTO3.setBookingId(3L);
        assertThat(testBookingsDTO1).isNotEqualTo(testBookingsDTO3);
        TestBookingsDTO testBookingsDTO4 = new TestBookingsDTO();
        testBookingsDTO4.setBookingId(null);
        assertThat(testBookingsDTO1).isNotEqualTo(testBookingsDTO4);
    }
}
