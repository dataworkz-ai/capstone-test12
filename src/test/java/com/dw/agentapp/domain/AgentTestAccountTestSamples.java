package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AgentTestAccountTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AgentTestAccount getAgentTestAccountSample1() {
        return new AgentTestAccount().id(1L).domain("domain1").organization("organization1");
    }

    public static AgentTestAccount getAgentTestAccountSample2() {
        return new AgentTestAccount().id(2L).domain("domain2").organization("organization2");
    }

    public static AgentTestAccount getAgentTestAccountRandomSampleGenerator() {
        return new AgentTestAccount()
            .id(longCount.incrementAndGet())
            .domain(UUID.randomUUID().toString())
            .organization(UUID.randomUUID().toString());
    }
}
