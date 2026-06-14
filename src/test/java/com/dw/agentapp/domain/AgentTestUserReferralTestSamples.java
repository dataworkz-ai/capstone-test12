package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AgentTestUserReferralTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AgentTestUserReferral getAgentTestUserReferralSample1() {
        return new AgentTestUserReferral().referrerId(1L).createdBy("createdBy1").referralCode("referralCode1");
    }

    public static AgentTestUserReferral getAgentTestUserReferralSample2() {
        return new AgentTestUserReferral().referrerId(2L).createdBy("createdBy2").referralCode("referralCode2");
    }

    public static AgentTestUserReferral getAgentTestUserReferralRandomSampleGenerator() {
        return new AgentTestUserReferral()
            .referrerId(longCount.incrementAndGet())
            .createdBy(UUID.randomUUID().toString())
            .referralCode(UUID.randomUUID().toString());
    }
}
