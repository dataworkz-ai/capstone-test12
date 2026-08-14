package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TestUserReferralDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TestUserReferralDTO.class);
        TestUserReferralDTO testUserReferralDTO1 = new TestUserReferralDTO();
        testUserReferralDTO1.setReferrerId(1L);
        TestUserReferralDTO testUserReferralDTO2 = new TestUserReferralDTO();
        assertThat(testUserReferralDTO1).isNotEqualTo(testUserReferralDTO2);
        testUserReferralDTO2.setReferrerId(testUserReferralDTO1.getReferrerId());
        assertThat(testUserReferralDTO1).isEqualTo(testUserReferralDTO2);
        TestUserReferralDTO testUserReferralDTO3 = new TestUserReferralDTO();
        testUserReferralDTO3.setReferrerId(3L);
        assertThat(testUserReferralDTO1).isNotEqualTo(testUserReferralDTO3);
        TestUserReferralDTO testUserReferralDTO4 = new TestUserReferralDTO();
        testUserReferralDTO4.setReferrerId(null);
        assertThat(testUserReferralDTO1).isNotEqualTo(testUserReferralDTO4);
    }
}
