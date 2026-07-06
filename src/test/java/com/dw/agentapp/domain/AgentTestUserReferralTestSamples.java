package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AgentTestUserReferralTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AgentTestUserReferral getAgentTestUserReferralSample1() {
        return new AgentTestUserReferral().referrerid(1L).createdby("createdby1").isactive("isactive1").referralcode("referralcode1");
    }

    public static AgentTestUserReferral getAgentTestUserReferralSample2() {
        return new AgentTestUserReferral().referrerid(2L).createdby("createdby2").isactive("isactive2").referralcode("referralcode2");
    }

    public static AgentTestUserReferral getAgentTestUserReferralRandomSampleGenerator() {
        return new AgentTestUserReferral()
            .referrerid(longCount.incrementAndGet())
            .createdby(UUID.randomUUID().toString())
            .isactive(UUID.randomUUID().toString())
            .referralcode(UUID.randomUUID().toString());
    }
}
